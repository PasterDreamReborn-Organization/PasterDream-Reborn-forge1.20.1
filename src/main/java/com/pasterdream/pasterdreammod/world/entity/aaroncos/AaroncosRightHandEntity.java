package com.pasterdream.pasterdreammod.world.entity.aaroncos;

import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PlayMessages;
import com.pasterdream.pasterdreammod.init.ModSounds;
import software.bernie.geckolib.core.animation.*;

import java.util.EnumSet;
import java.util.List;

public class AaroncosRightHandEntity extends AbstractAaroncosEntity
{
    public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.defineId(AaroncosRightHandEntity.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(AaroncosRightHandEntity.class, EntityDataSerializers.STRING);

    private SkillType activeSkill = SkillType.NONE;

    // 可调参数
    private static final double MAGICBALL_TRIGGER_DIST = 256;    // 魔法球触发距离（平方，16格）

    // Cooldowns & counters
    private int magicballCount = 0;
    private int magicballCd = 0;
    private int vortexCd = 0;
    private int tunetotemCd = 0;
    private static final java.util.UUID SYNERGY_SPEED_ID = java.util.UUID.fromString("d9f4b3c2-5e6f-7081-9b0a-1d2e3f4a5b6c");

    private enum SkillType { NONE, MAGICBALL, VORTEX, TUNETOTEM }

    public AaroncosRightHandEntity(PlayMessages.SpawnEntity packet, Level world)
    {
        this(ModEntities.AARONCOS_RIGHT_HAND.get(), world);
    }

    public AaroncosRightHandEntity(EntityType<AaroncosRightHandEntity> type, Level world)
    {
        super(type, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIMATION, "undefined");
        this.entityData.define(TEXTURE, "aaroncos_right_hand");
    }

    public void setTexture(String texture) {
        this.entityData.set(TEXTURE, texture);
    }

    public String getTexture() {
        return this.entityData.get(TEXTURE);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1, true) {
            @Override
            protected double getAttackReachSqr(LivingEntity entity) {
                return this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth();
            }
        });
        this.goalSelector.addGoal(2, new Goal() {
            {
                this.setFlags(EnumSet.of(Goal.Flag.MOVE));
            }
            public boolean canUse() {
                return AaroncosRightHandEntity.this.getTarget() != null && !AaroncosRightHandEntity.this.getMoveControl().hasWanted();
            }
            @Override
            public boolean canContinueToUse() {
                return AaroncosRightHandEntity.this.getMoveControl().hasWanted() && AaroncosRightHandEntity.this.getTarget() != null && AaroncosRightHandEntity.this.getTarget().isAlive();
            }
            @Override
            public void start() {
                LivingEntity livingentity = AaroncosRightHandEntity.this.getTarget();
                Vec3 vec3d = livingentity.getEyePosition(1);
                AaroncosRightHandEntity.this.moveControl.setWantedPosition(vec3d.x, vec3d.y, vec3d.z, CHASE_SPEED);
            }
            @Override
            public void tick() {
                LivingEntity livingentity = AaroncosRightHandEntity.this.getTarget();
                if (AaroncosRightHandEntity.this.getBoundingBox().intersects(livingentity.getBoundingBox())) {
                    AaroncosRightHandEntity.this.doHurtTarget(livingentity);
                } else {
                    double d0 = AaroncosRightHandEntity.this.distanceToSqr(livingentity);
                    if (d0 < 16) {
                        Vec3 vec3d = livingentity.getEyePosition(1);
                        AaroncosRightHandEntity.this.moveControl.setWantedPosition(vec3d.x, vec3d.y, vec3d.z, CHASE_SPEED);
                    }
                }
            }
        });
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, false, false, this::isTargetValid));
        this.goalSelector.addGoal(3, new SiblingSeekGoal());
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8, 20) {
            @Override
            protected Vec3 getPosition() {
                return new Vec3(
                    AaroncosRightHandEntity.this.getX() + ((random.nextFloat() * 2 - 1) * 16),
                    getRoamY(),
                    AaroncosRightHandEntity.this.getZ() + ((random.nextFloat() * 2 - 1) * 16));
            }
        });
    }

    /** 当两只手距离超过 SIBLING_TOO_FAR_DIST 时，无目标状态下尝试靠近对方 */
    private class SiblingSeekGoal extends Goal {
        public SiblingSeekGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (getTarget() != null)
                return false;
            AaroncosLeftHandEntity sibling = getSibling();
            return sibling != null && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST;
        }

        @Override
        public boolean canContinueToUse() {
            if (getTarget() != null)
                return false;
            AaroncosLeftHandEntity sibling = getSibling();
            return sibling != null && sibling.isAlive() && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST;
        }

        @Override
        public void start() {
            moveToSibling();
        }

        @Override
        public void tick() {
            AaroncosLeftHandEntity sibling = getSibling();
            if (sibling == null || !sibling.isAlive())
                return;
            if (!getMoveControl().hasWanted() && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST) {
                moveToSibling();
            }
        }

        private void moveToSibling() {
            AaroncosLeftHandEntity sibling = getSibling();
            if (sibling != null && sibling.isAlive()) {
                Vec3 target = sibling.position();
                moveControl.setWantedPosition(target.x, getRoamY(), target.z, CHASE_SPEED);
            }
        }
    }

    private AaroncosLeftHandEntity getSibling() {
        return level().getEntitiesOfClass(AaroncosLeftHandEntity.class,
                getBoundingBox().inflate(SIBLING_PERCEPTION_DIST), e -> e.isAlive())
                .stream().findFirst().orElse(null);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!level().isClientSide() && canUseSkill()) {
            // Tunetotem skill trigger (hurt-triggered, requires target)
            if (skillLock == 0 && switchState == 1 && tunetotemCd == 0 && getHealth() > 1 && getTarget() != null) {
                startTunetotemSkill();
            }
            // Bossbar update & bloodlock check on hurt
            updateBossbarData();
            checkBloodlock();
        }
        if (source.is(DamageTypes.IN_FIRE))
            return false;

        float prevBucket = damageLimiter.getDamageBucket();
        amount = damageLimiter.limit(this, source, amount);
        if (amount < 0) return false;
        boolean result = super.hurt(source, amount);
        if (!result) damageLimiter.rollback(prevBucket);
        return result;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        damageLimiter.tick();
        updateSisterSynergy();

        if (!level().isClientSide()) {
            // Spawn sequence
            runSpawnSequence();

            if (switchState == 1) {
                // Tick cooldowns
                if (magicballCd > 0) magicballCd--;
                if (vortexCd > 0) vortexCd--;
                if (tunetotemCd > 0) tunetotemCd--;

                // Execute active skill
                if (activeSkill != SkillType.NONE) {
                    skillTick++;
                    runActiveSkill();
                } else if (skillLock == 0 && canUseSkill() && getTarget() != null) {
                    // Try to start skills
                    if (magicballCount >= 3 && vortexCd == 0) {
                        startVortexSkill();
                    } else if (magicballCd == 0 && magicballCount < 3 && distanceToSqr(getTarget()) <= MAGICBALL_TRIGGER_DIST) {
                        startMagicballSkill();
                    }
                }
            }
        }

        this.refreshDimensions();
    }

    // ============ Skills ============

    private void startMagicballSkill() {
        skillLock = 1;
        activeSkill = SkillType.MAGICBALL;
        skillTick = 0;
        magicballCd = 90;
        setAnimation("skill_magicball");
    }

    private void startVortexSkill() {
        skillLock = 1;
        activeSkill = SkillType.VORTEX;
        skillTick = 0;
        vortexCd = 120;
        magicballCount = 0;
        setAnimation("skill_vortex");
        setDeltaMovement(new Vec3(0, -5, 0));
    }

    private void startTunetotemSkill() {
        skillLock = 1;
        activeSkill = SkillType.TUNETOTEM;
        skillTick = 0;
        tunetotemCd = 600;
        setAnimation("skill_tunetotem");
        addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1, false, false));
        setDeltaMovement(new Vec3(0, -2, 0));
        playSound(ModSounds.STONE_SHATTER.get(), 1, 1);

        // 15-block confusion to non-friendly targets
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(7.5), e -> true);
        for (LivingEntity target : entities) {
            if (isTargetValid(target)) {
                target.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 60, 1, false, false));
            }
        }
    }

    private void runActiveSkill() {
        switch (activeSkill) {
            case MAGICBALL -> runMagicballSkill();
            case VORTEX -> runVortexSkill();
            case TUNETOTEM -> runTunetotemSkill();
        }
    }

    private void runMagicballSkill()
    {
        switch (skillTick)
        {
            case 5 -> playSound(ModSounds.STONE_CRACK.get(), 1, 1);
            case 20 -> magicballCount++;
            case 35 ->
            {
                // Look at nearest player
                Player nearest = getNearestPlayer(64);
                if (nearest != null) {
                    lookAt(EntityAnchorArgument.Anchor.EYES, nearest.getEyePosition());
                }
                // Sound + particles
                explodeSound();
                if (level() instanceof ServerLevel sl) {
                    sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 64, 1, 1, 1, 0.2);
                    sl.sendParticles(ParticleTypes.EXPLOSION, getX(), getY(), getZ(), 16, 1, 1, 1, 0.2);
                }
                // Spawn ShadowMagicball from eye height, ahead of the hand's hitbox
                if (level() instanceof ServerLevel _level) {
                    Vec3 look = getLookAngle();
                    Vec3 eye = getEyePosition();
                    Entity magicball = ModEntities.SHADOW_MAGICBALL.get().spawn(_level,
                        BlockPos.containing(eye.x + look.x * 2.5, eye.y + look.y, eye.z + look.z * 2.5),
                        MobSpawnType.MOB_SUMMONED);
                    if (magicball != null) {
                        magicball.setYRot(getYRot());
                        magicball.setYBodyRot(getYRot());
                        magicball.setYHeadRot(getYRot());
                        magicball.setXRot(getXRot());
                        magicball.setDeltaMovement(look.x * 3, look.y * 2, look.z * 3);
                    }
                }
            }
            case 40 -> endSkill();
        }
    }

    private void runVortexSkill()
    {
        if (skillTick == 42)
        {
            if (level() instanceof ServerLevel sl) {
                sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 128, 2, 1, 2, 0.1);
                sl.sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 64, 2, 1, 2, 0.5);
            }
            Vec3 center = new Vec3(getX(), getY(), getZ());
            List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
                new AABB(center, center).inflate(32), e -> true);
            int vortexCount = 0;
            for (LivingEntity target : entities) {
                if (vortexCount >= 4) break;
                if (isTargetValid(target)) {
                    target.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 10, 1, false, false));
                    target.hurt(new DamageSource(level().registryAccess()
                        .registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(DamageTypes.GENERIC)), skillDamage(0.22f));
                    target.setDeltaMovement(new Vec3(0, 0.2, 0));
                    level().setBlock(BlockPos.containing(target.getX(), target.getY(), target.getZ()),
                        ModBlocks.SHADOW_VORTEX.get().defaultBlockState(), 3);
                    playSound(ModSounds.SHADOW_VORTEX.get(), 0.8f, 1);
                    vortexCount++;
                }
            }
            // Place vortex at own position too
            level().setBlock(BlockPos.containing(getX(), getY(), getZ()),
                ModBlocks.SHADOW_VORTEX.get().defaultBlockState(), 3);
            playSound(ModSounds.SHADOW_VORTEX.get(), 0.8f, 1);
        }
        else
            if (skillTick >= 120)
            {
                endSkill();
            }
    }

    private void runTunetotemSkill()
    {
        switch (skillTick)
        {
            case 10, 15 ->
            {
                if (level() instanceof ServerLevel serverLevel)
                {
                    serverLevel.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 32, 1, 0, 1, 0.5);
                }
            }
            case 21 ->
            {
                if (level() instanceof ServerLevel serverLevel)
                {
                    Entity totem = ModEntities.SHADOW_TUNE_TOTEM.get().spawn(serverLevel, BlockPos.containing(getX(), getY(), getZ()), MobSpawnType.MOB_SUMMONED);
                    if (totem != null)
                    {
                        totem.setYRot(level().getRandom().nextFloat() * 360F);
                    }
                }
                Vec3 look = getLookAngle();
                setDeltaMovement(new Vec3(-look.x, 0, -look.z));
            }
        }
        if (skillTick >= 120)
        {
            endSkill();
        }
    }

    private void endSkill() {
        activeSkill = SkillType.NONE;
        skillTick = 0;
        skillLock = 0;
    }

    private float skillDamage(float ratio) {
        return (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * ratio);
    }

    // ============ Bossbar data ============

    private void updateBossbarData() {
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<Player> players = level().getEntitiesOfClass(Player.class,
            new AABB(center, center).inflate(32), e -> true);
        for (Player player : players) {
            player.getPersistentData().putString("aaroncos_right_hand_name", getDisplayName().getString());
            player.getPersistentData().putDouble("aaroncos_right_hand_hp", getHealth());
            player.getPersistentData().putDouble("aaroncos_right_hand_max_hp", getMaxHealth());
            player.getPersistentData().putBoolean("aaroncos_right_hand_life", isAlive());
        }
    }

    // ============ Sister Synergy ============

    private void updateSisterSynergy() {
        if (sisterScanTick > 0) {
            sisterScanTick--;
            return;
        }
        sisterScanTick = 20;
        // 属性只在服务端修改，客户端由属性同步包获得结果
        if (level().isClientSide())
            return;
        var attr = getAttribute(Attributes.ATTACK_SPEED);
        if (attr == null)
            return;
        boolean found = !level().getEntitiesOfClass(AaroncosLeftHandEntity.class,
            this.getBoundingBox().inflate(SIBLING_PERCEPTION_DIST), e -> e.isAlive()).isEmpty();
        // 跟丢姐妹时给自己挂攻速加成；固定 UUID 的 modifier 可能已由同步/存档恢复存在，必须先判重，
        // 否则 addModifier 抛 IllegalArgumentException
        if (!found) {
            if (attr.getModifier(SYNERGY_SPEED_ID) == null) {
                attr.addTransientModifier(new AttributeModifier(SYNERGY_SPEED_ID,
                    "Sister synergy speed", 0.5, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        } else {
            attr.removeModifier(SYNERGY_SPEED_ID);
        }
    }

    public void setAnimation(String animation) {
        this.animationprocedure = animation;
        this.entityData.set(ANIMATION, animation);
    }

    public String getSyncedAnimation()
    {
        return this.entityData.get(ANIMATION);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.6)
            .add(Attributes.MAX_HEALTH, 250)
            .add(Attributes.ARMOR, 4)
            .add(Attributes.ATTACK_DAMAGE, 18)
            .add(Attributes.FOLLOW_RANGE, 64)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1)
            .add(Attributes.FLYING_SPEED, 1.0);
    }
}
