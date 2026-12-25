package com.pasterdream.pasterdreammod.world.entity.aaroncos;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.event.BossDamageEvents;
import com.pasterdream.pasterdreammod.helper.BossDamageLimiter;
import com.pasterdream.pasterdreammod.helper.BossLimitProfile;
import com.pasterdream.pasterdreammod.helper.ShadowDifficultyHelper;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import com.pasterdream.pasterdreammod.init.ModSounds;
import com.pasterdream.pasterdreammod.tag.ModEntityTypeTags;
import com.pasterdream.pasterdreammod.world.entity.IBossDamageLimited;
import com.pasterdream.pasterdreammod.world.entity.IShadowMob;
import com.pasterdream.pasterdreammod.world.entity.ShadowHandEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.List;

public abstract class AbstractAaroncosEntity extends Monster implements GeoEntity, IShadowMob, IBossDamageLimited
{
    public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.defineId(AbstractAaroncosEntity.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(AbstractAaroncosEntity.class, EntityDataSerializers.STRING);

    public final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public boolean swinging;
    public long lastSwing;
    public String animationprocedure = "empty";
    public final ServerBossEvent bossInfo = new ServerBossEvent(this.getDisplayName(), ServerBossEvent.BossBarColor.PINK, ServerBossEvent.BossBarOverlay.PROGRESS);

    // Skill state machine (replaces Scoreboard)
    public int spawnTick = 0;
    public int switchState = 0;
    public int skillLock = 0;
    public int skillTick = 0;

    public static final double CHASE_SPEED = 3.0;           // 追敌速度
    public static final double ROAM_HEIGHT_ABOVE_GROUND = 6.0; // 闲逛时离地高度（格）
    public static final double SIBLING_TOO_FAR_DIST = 32.0;    // 与另一只手超过该距离时尝试靠近对方（格）
    public static final double SIBLING_PERCEPTION_DIST = 64.0; // 对另一只手的感知距离（格，靠近与属性加成共用）

    public boolean bloodLock = false;
    private static final EntityDataAccessor<Boolean> BLACK_RAIN =
            SynchedEntityData.defineId(AbstractAaroncosEntity.class, EntityDataSerializers.BOOLEAN);

    @Override
    protected void defineSynchedData()
    {
        super.defineSynchedData();
        entityData.define(BLACK_RAIN, false);
    }

    public boolean hasBlackRain()
    {
        return entityData.get(BLACK_RAIN);
    }

    public void enableBlackRain()
    {
        entityData.set(BLACK_RAIN, true);
    }
    private final BossDamageLimiter damageLimiter;
    public int sisterScanTick = 0;

    public AbstractAaroncosEntity(EntityType<? extends AbstractAaroncosEntity> type, Level world)
    {
        super(type, world);
        xpReward = 250;
        setNoAi(false);
        setPersistenceRequired();
        this.moveControl = new FlyingMoveControl(this, 10, true);
        this.bossInfo.setVisible(false);
        this.damageLimiter = new BossDamageLimiter(BossLimitProfile.AARONCOS);
    }

    @Override
    public BossDamageLimiter getBossDamageLimiter() {
        return damageLimiter;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.IN_FIRE)) return false;
        return BossDamageEvents.hurt(this, source, amount, super::hurt);
    }

    @Override
    public void onBossDamageTaken() {
        updateBossbarData();
        if (!canUseSkill()) return;
        if (skillLock == 0 && switchState == 1 && getHealth() > 1 && getTarget() != null) {
            tryHurtSkill();
        }
        checkBloodlock();
    }

    protected abstract void tryHurtSkill();

    protected abstract void updateBossbarData();

    public boolean isTargetValid(LivingEntity target)
    {
        return !target.getType().is(ModEntityTypeTags.SPECIAL_ENTITY) && !target.getType().is(ModEntityTypeTags.SHADOW_MOB) && !(target instanceof Player player && (player.isCreative() || player.isSpectator()));
    }

    public void safeExplode(double cx, double cy, double cz, double radius, float damage, int particleCount)
    {
        level().playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_EXPLODE, this.getSoundSource(), 1, 1);
        if (level() instanceof ServerLevel sl)
        {
            sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), cx, cy, cz, particleCount, radius / 2, radius / 2, radius / 2, 0.3);
            sl.sendParticles(ParticleTypes.EXPLOSION, cx, cy, cz, particleCount / 4, radius / 3, radius / 3, radius / 3, 0.3);
        }
        Vec3 center = new Vec3(cx, cy, cz);
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(radius), e -> true);
        for (LivingEntity target : entities)
        {
            if (isTargetValid(target))
            {
                target.hurt(new DamageSource(level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.EXPLOSION)), damage);
            }
        }
    }

    public void explodeSound()
    {
        playSound(SoundEvents.GENERIC_EXPLODE, 1, 1);
    }

    public void explodeSoundAtVolume(float volume)
    {
        playSound(SoundEvents.GENERIC_EXPLODE, volume, 1);
    }

    // ============ Spawn Sequence ============
    public void runSpawnSequence()
    {
        switch (spawnTick)
        {
            case 0 ->
            {
                setAnimation("spawn");
                addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 4, false, false));
                setDeltaMovement(new Vec3(0, -2, 0));
                setHealth(getMaxHealth());
                playSound(ModSounds.AARONCOS_SPAWN.get(), 1, 1);
                if (level() instanceof ServerLevel sl)
                    sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 64, 1, 1, 1, 0.2);
            }
            case 20 ->
            {
                if (level() instanceof ServerLevel sl)
                    sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 64, 1, 1, 1, 0.2);
            }
            case 47 -> safeExplode(getX(), getY() + 1, getZ(), 3, 10, 64);
            case 51 -> setDeltaMovement(new Vec3(0, -0.4, 0));
            case 80 ->
            {
                switchState = 1;
                setHealth(getMaxHealth());
            }
        }
        spawnTick++;
    }

    @Override
    public void baseTick()
    {
        super.baseTick();
        // 暗影沉默会跳过受击技能回调中的判定，双手都需要独立检查低血量阶段。
        if (!level().isClientSide() && switchState == 1 && isAlive())
            checkBloodlock();
    }

    // ============ Bloodlock ============
    public void checkBloodlock()
    {
        if (bloodLock)
            return;
        if (getHealth() <= 100)
        {
            bloodLock = true;
            addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 2, false, false));
            removeEffect(ModEffects.SHADOW_SILENCE.get());

            if (level() instanceof ServerLevel serverLevel)
            {
                for (int i = 0; i < 4; i++)
                {
                    ShadowHandEntity shadowHand = ModEntities.SHADOW_HAND.get().spawn(serverLevel,
                        BlockPos.containing(
                            getX() + (random.nextDouble() * 6 - 3),
                            getY() + (random.nextDouble() * 6 - 3),
                            getZ() + (random.nextDouble() * 6 - 3)),
                        MobSpawnType.MOB_SUMMONED);
                    if (shadowHand != null)
                    {
                        shadowHand.setYRot(random.nextFloat() * 360F);
                        shadowHand.setMasterBoss(this);
                    }
                }
            }

            Vec3 center = new Vec3(getX(), getY(), getZ());
            List<Entity> entities = level().getEntitiesOfClass(Entity.class, new AABB(center, center).inflate(40), e -> true);
            for (Entity target : entities)
            {
                if (target instanceof Player player && !player.isCreative() && !player.isSpectator())
                {
                    player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0));
                    player.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 60, 1));
                    player.addEffect(new MobEffectInstance(ModEffects.RESTRAINMOVE_BLOCK.get(), 60, 0));
                }
            }
            playSound(ModSounds.AARONCOS_SPAWN.get(), 1, 1);
        }
    }

    // ============ Helpers ============
    @Nullable
    public Player getNearestPlayer(double range)
    {
        Vec3 center = new Vec3(getX(), getY(), getZ());
        return level().getEntitiesOfClass(Player.class,
                new AABB(center, center).inflate(range), e -> true)
            .stream().min(Comparator.comparingDouble(e -> e.distanceToSqr(this)))
            .orElse(null);
    }

    /** 闲逛时的目标高度：所在 XZ 的地面高度 + 离地距离，避免越漂越高 */
    public double getRoamY()
    {
        return level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, blockPosition().getX(), blockPosition().getZ()) + ROAM_HEIGHT_ABOVE_GROUND;
    }

    // ============ Animation ============
    public PlayState movementPredicate(software.bernie.geckolib.core.animation.AnimationState event)
    {
        if (this.animationprocedure.equals("empty")) {
            if ((event.isMoving() || !(event.getLimbSwingAmount() > -0.15F && event.getLimbSwingAmount() < 0.15F)) && this.onGround())
            {
                return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));
            }
            if (this.isDeadOrDying())
            {
                return event.setAndContinue(RawAnimation.begin().thenPlay("death"));
            }
            if (!this.onGround())
            {
                return event.setAndContinue(RawAnimation.begin().thenLoop("fly"));
            }
            return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }
        return PlayState.STOP;
    }

    public PlayState attackingPredicate(software.bernie.geckolib.core.animation.AnimationState event)
    {
        if (getAttackAnim(event.getPartialTick()) > 0f && !this.swinging)
        {
            this.swinging = true;
            this.lastSwing = level().getGameTime();
        }
        if (this.swinging && this.lastSwing + 7L <= level().getGameTime())
        {
            this.swinging = false;
        }
        if (this.swinging && event.getController().getAnimationState() == AnimationController.State.STOPPED)
        {
            event.getController().forceAnimationReset();
            return event.setAndContinue(RawAnimation.begin().thenPlay("attack"));
        }
        return PlayState.CONTINUE;
    }

    public PlayState procedurePredicate(software.bernie.geckolib.core.animation.AnimationState event)
    {
        if (!animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED)
        {
            event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
            if (event.getController().getAnimationState() == AnimationController.State.STOPPED)
            {
                this.animationprocedure = "empty";
                event.getController().forceAnimationReset();
            }
        }
        else
            if (animationprocedure.equals("empty"))
            {
                return PlayState.STOP;
            }
        return PlayState.CONTINUE;
    }

    public abstract void setTexture(String texture);
    public abstract String getTexture();
    public abstract void setAnimation(String animation);
    public abstract String getSyncedAnimation();

    @Override
    public MobType getMobType()
    {
        return MobType.UNDEFINED;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer)
    {
        return false;
    }

    @Override
    public boolean causeFallDamage(float l, float d, DamageSource source)
    {
        return false;
    }

    @Override
    public boolean addEffect(MobEffectInstance effectInstance, @Nullable Entity entity)
    {
        if (Config.aaroncosTouchImmuneToNegativeEffects && effectInstance.getEffect().getCategory() == MobEffectCategory.HARMFUL)
        {
            return false;
        }
        return super.addEffect(effectInstance, entity);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, net.minecraft.world.DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata, @Nullable CompoundTag tag)
    {
        SpawnGroupData retval = super.finalizeSpawn(world, difficulty, reason, livingdata, tag);
        spawnTick = 0;
        return retval;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound)
    {
        super.addAdditionalSaveData(compound);
        compound.putString("Texture", this.getTexture());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound)
    {
        super.readAdditionalSaveData(compound);
        if (compound.contains("Texture"))
            this.setTexture(compound.getString("Texture"));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar data)
    {
        data.add(new AnimationController<>(this, "movement", 4, this::movementPredicate));
        data.add(new AnimationController<>(this, "attacking", 4, this::attackingPredicate));
        data.add(new AnimationController<>(this, "procedure", 4, this::procedurePredicate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache()
    {
        return this.cache;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket()
    {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    protected PathNavigation createNavigation(Level world)
    {
        return new FlyingPathNavigation(this, world);
    }

    @Override
    protected void tickDeath()
    {
        ++this.deathTime;
        if (this.deathTime == 40)
        {
            this.remove(RemovalReason.KILLED);
            this.dropExperience();
            safeExplode(getX(), getY(), getZ(), 4, 15, 64);
        }
    }

    @Override
    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos){}

    @Override
    public void setNoGravity(boolean ignored)
    {
        super.setNoGravity(true);
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        this.setNoGravity(true);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose)
    {
        return super.getDimensions(pose).scale(1);
    }

    @Override
    public boolean canChangeDimensions()
    {
        return false;
    }

    @Override
    public boolean isPushable()
    {
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player)
    {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player)
    {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

    @Override
    public void customServerAiStep()
    {
        super.customServerAiStep();
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key)
    {
        super.onSyncedDataUpdated(key);
        if (ANIMATION.equals(key))
        {
            this.animationprocedure = this.entityData.get(ANIMATION);
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source)
    {
        return switchState == 0 && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(source);
    }

    @Override
    public int getExperienceReward()
    {
        return (int) (xpReward * ShadowDifficultyHelper.getLootMultiplier(ShadowDifficultyHelper.getDifficultyContext(this)));
    }
}
