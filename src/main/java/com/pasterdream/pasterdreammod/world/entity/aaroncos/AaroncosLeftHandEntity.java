package com.pasterdream.pasterdreammod.world.entity.aaroncos;

import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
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

public class AaroncosLeftHandEntity extends AbstractAaroncosEntity
{
    public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.defineId(AaroncosLeftHandEntity.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(AaroncosLeftHandEntity.class, EntityDataSerializers.STRING);

    private SkillType activeSkill = SkillType.NONE;

    // 可调参数
    private static final double SPRINT_DASH_VELOCITY = 4.0;  // 冲刺速度
    private static final double SPRINT_TRIGGER_DIST = 100;   // 冲刺触发距离（平方，10格）
    private static final double HIT_TRIGGER_DIST = 36;       // 重击触发距离（平方，6格）
    private static final double SWORD_TRIGGER_DIST = 64;     // 剑气触发距离（平方，8格）

    // Cooldowns & counters
    private int sprintCount = 0;
    private int sprintCd = 0;
    private int hitCd = 0;
    private int swordCd = 0;
    private static final java.util.UUID SYNERGY_SPEED_ID = java.util.UUID.fromString("c8f3a2b1-4d5e-6f70-8a9b-0c1d2e3f4a5b");

    private enum SkillType { NONE, SPRINT, HIT, SWORD }

    public AaroncosLeftHandEntity(PlayMessages.SpawnEntity packet, Level world)
    {
        this(ModEntities.AARONCOS_LEFT_HAND.get(), world);
    }

    public AaroncosLeftHandEntity(EntityType<AaroncosLeftHandEntity> type, Level world)
    {
        super(type, world);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIMATION, "undefined");
        this.entityData.define(TEXTURE, "aaroncos_left_hand");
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
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true) {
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
                return AaroncosLeftHandEntity.this.getTarget() != null && !AaroncosLeftHandEntity.this.getMoveControl().hasWanted();
            }
            @Override
            public boolean canContinueToUse() {
                return AaroncosLeftHandEntity.this.getMoveControl().hasWanted() && AaroncosLeftHandEntity.this.getTarget() != null && AaroncosLeftHandEntity.this.getTarget().isAlive();
            }
            @Override
            public void start() {
                LivingEntity livingentity = AaroncosLeftHandEntity.this.getTarget();
                Vec3 vec3d = livingentity.getEyePosition(1);
                AaroncosLeftHandEntity.this.moveControl.setWantedPosition(vec3d.x, vec3d.y, vec3d.z, CHASE_SPEED);
            }
            @Override
            public void tick() {
                LivingEntity livingentity = AaroncosLeftHandEntity.this.getTarget();
                if (AaroncosLeftHandEntity.this.getBoundingBox().intersects(livingentity.getBoundingBox())) {
                    AaroncosLeftHandEntity.this.doHurtTarget(livingentity);
                } else {
                    double d0 = AaroncosLeftHandEntity.this.distanceToSqr(livingentity);
                    if (d0 < 16) {
                        Vec3 vec3d = livingentity.getEyePosition(1);
                        AaroncosLeftHandEntity.this.moveControl.setWantedPosition(vec3d.x, vec3d.y, vec3d.z, CHASE_SPEED);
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
                    AaroncosLeftHandEntity.this.getX() + ((random.nextFloat() * 2 - 1) * 16),
                    getRoamY(),
                    AaroncosLeftHandEntity.this.getZ() + ((random.nextFloat() * 2 - 1) * 16));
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
            AaroncosRightHandEntity sibling = getSibling();
            return sibling != null && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST;
        }

        @Override
        public boolean canContinueToUse() {
            if (getTarget() != null)
                return false;
            AaroncosRightHandEntity sibling = getSibling();
            return sibling != null && sibling.isAlive() && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST;
        }

        @Override
        public void start() {
            moveToSibling();
        }

        @Override
        public void tick() {
            AaroncosRightHandEntity sibling = getSibling();
            if (sibling == null || !sibling.isAlive())
                return;
            if (!getMoveControl().hasWanted() && distanceToSqr(sibling) > SIBLING_TOO_FAR_DIST * SIBLING_TOO_FAR_DIST) {
                moveToSibling();
            }
        }

        private void moveToSibling() {
            AaroncosRightHandEntity sibling = getSibling();
            if (sibling != null && sibling.isAlive()) {
                Vec3 target = sibling.position();
                moveControl.setWantedPosition(target.x, getRoamY(), target.z, CHASE_SPEED);
            }
        }
    }

    private AaroncosRightHandEntity getSibling() {
        return level().getEntitiesOfClass(AaroncosRightHandEntity.class,
                getBoundingBox().inflate(SIBLING_PERCEPTION_DIST), e -> e.isAlive())
                .stream().findFirst().orElse(null);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!level().isClientSide() && canUseSkill()) {
            // Sword skill trigger (hurt-triggered, requires target)
            if (skillLock == 0 && switchState == 1 && swordCd == 0 && getHealth() > 1 && getTarget() != null
                    && distanceToSqr(getTarget()) <= SWORD_TRIGGER_DIST) {
                startSwordSkill();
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
    public void die(DamageSource source) {
        super.die(source);
        // Death animation trigger
        if (!level().isClientSide()) {
            setAnimation("death");
            this.playSound(net.minecraft.sounds.SoundEvents.WITHER_DEATH, 1, 1);
            if (level() instanceof ServerLevel _level) {
                _level.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(),
                    getX(), getY(), getZ(), 64, 2, 2, 2, 0.5);
            }
        }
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
                if (sprintCd > 0) sprintCd--;
                if (hitCd > 0) hitCd--;
                if (swordCd > 0) swordCd--;

                // Execute active skill
                if (activeSkill != SkillType.NONE) {
                    skillTick++;
                    runActiveSkill();
                } else if (skillLock == 0 && canUseSkill() && getTarget() != null) {
                    LivingEntity target = getTarget();
                    double dist = distanceToSqr(target);
                    // HIT when close, SPRINT when far to close distance
                    if (dist <= HIT_TRIGGER_DIST && hitCd == 0) {
                        startHitSkill();
                    } else if (dist > SPRINT_TRIGGER_DIST && sprintCd == 0) {
                        startSprintSkill();
                    }
                }

                // Bossbar update (left hand updates from baseTick too)
                updateBossbarData();
                checkBloodlock();
            }
        }

        this.refreshDimensions();
    }

    // ============ Skills ============

    private void startSprintSkill() {
        skillLock = 1;
        activeSkill = SkillType.SPRINT;
        skillTick = 0;
        sprintCd = 120;
        setAnimation("skill_sprint");
    }

    private void startHitSkill() {
        skillLock = 1;
        activeSkill = SkillType.HIT;
        skillTick = 0;
        hitCd = 200;
        sprintCount = 0;
        setAnimation("skill_hit");
    }

    private void startSwordSkill() {
        skillLock = 1;
        activeSkill = SkillType.SWORD;
        skillTick = 0;
        swordCd = 200;
        setAnimation("skill_sword");
        addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 120, 1, false, false));
        setDeltaMovement(new Vec3(0, -2, 0));
        playSound(ModSounds.STONE_SHATTER.get(), 1, 1);

        // 30-block confusion to non-friendly targets
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(15), e -> true);
        for (LivingEntity target : entities) {
            if (isTargetValid(target)) {
                target.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 60, 1, false, false));
            }
        }
    }

    private void runActiveSkill() {
        switch (activeSkill) {
            case SPRINT -> runSprintSkill();
            case HIT -> runHitSkill();
            case SWORD -> runSwordSkill();
        }
    }

    private void runSprintSkill()
    {
        switch (skillTick)
        {
            case 5 -> playSound(ModSounds.STONE_CRACK.get(), 1, 1);
            case 16 ->
            {
                LivingEntity target = getTarget();
                if (target != null) {
                    lookAt(EntityAnchorArgument.Anchor.EYES, target.getEyePosition());
                }
                Vec3 look = getLookAngle();
                setDeltaMovement(new Vec3(look.x * SPRINT_DASH_VELOCITY, look.y - 0.2, look.z * SPRINT_DASH_VELOCITY));
            }
            case 17, 24 ->
            {
                explodeSound();
                if (level() instanceof ServerLevel sl) {
                    sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 64, 1, 1, 1, 0.2);
                    sl.sendParticles(ParticleTypes.EXPLOSION, getX(), getY(), getZ(), 16, 1, 1, 1, 0.2);
                }
                damageAOE(3, skillDamage(0.35f), DamageTypes.GENERIC);
            }
            case 20 -> sprintCount++;
            case 40 -> endSkill();
        }
    }

    private void runHitSkill()
    {
        switch (skillTick)
        {
            case 10 -> setDeltaMovement(new Vec3(0, 2, 0));
            case 15, 27, 48 -> setDeltaMovement(new Vec3(0, -10, 0));
            case 19 -> doHitSlam(128, 2, 1, 2, 64, ParticleTypes.SMOKE, 12, ParticleTypes.EXPLOSION, 7.5, skillDamage(0.3f), 0.5, DamageTypes.GENERIC, 1.0f);
            case 21 -> setDeltaMovement(new Vec3(0, 3, 0));
            case 30 -> doHitSlam(256, 3, 1, 3, 128, ParticleTypes.SMOKE, 16, ParticleTypes.EXPLOSION, 9.5, skillDamage(0.35f), 1.0, DamageTypes.GENERIC, 1.1f);
            case 42 -> setDeltaMovement(new Vec3(0, 4, 0));
            case 53 -> doHitSlam(512, 4, 1, 4, 192, ParticleTypes.SMOKE, 24, ParticleTypes.EXPLOSION, 11.5, skillDamage(0.4f), 1.5, DamageTypes.GENERIC, 1.2f);
            case 100 -> endSkill();
        }
    }

    private void doHitSlam(int stoneCount, double sx, double sy, double sz,
                           int smokeCount, net.minecraft.core.particles.ParticleOptions smokeType,
                           int explodeCount, net.minecraft.core.particles.ParticleOptions explodeType,
                           double radius, float damage, double knockup, net.minecraft.resources.ResourceKey<DamageType> damageType, float volume) {
        if (level() instanceof ServerLevel sl) {
            sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), stoneCount, sx, sy, sz, 0.1);
            sl.sendParticles(smokeType, getX(), getY(), getZ(), smokeCount, sx, sy, sz, 0.5);
            sl.sendParticles(explodeType, getX(), getY(), getZ(), explodeCount, sx / 2, sy, sz / 2, 0.5);
        }
        explodeSoundAtVolume(volume);
        Vec3 center = new Vec3(getX(), getY() - 5, getZ());
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(radius), e -> true);
        for (LivingEntity target : entities) {
            if (isTargetValid(target)) {
                target.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 10, 1, false, false));
                target.setDeltaMovement(new Vec3(0, knockup, 0));
                target.hurt(new DamageSource(level().registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(damageType)), damage);
            }
        }
    }

    private void runSwordSkill()
    {
        switch (skillTick)
        {
            case 15 ->
            {
                if (level() instanceof ServerLevel serverLevel)
                {
                    serverLevel.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 128, 1, 2, 1, 0.5);
                }
            }
            case 25 ->
            {
                if (level() instanceof ServerLevel serverLevel)
                {
                    serverLevel.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 128, 1, 2, 1, 0.5);
                }
            }
            case 57, 70, 83, 88, 95, 105, 112 -> executeSwordWave();
        }

        if (skillTick >= 140)
        {
            endSkill();
        }
    }

    private void executeSwordWave() {
        setDeltaMovement(new Vec3(0, -0.1, 0));
        playSound(ModSounds.SWORD_WAVE.get(), 1.2f, 1);
        explodeSound();
        if (level() instanceof ServerLevel sl) {
            sl.sendParticles(ModParticleTypes.SHADOW_STONE_PARTICLE.get(), getX(), getY(), getZ(), 128, 5, 3, 5, 1);
            sl.sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 128, 5, 3, 5, 1);
        }
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(8), e -> true);
        for (LivingEntity target : entities) {
            if (isTargetValid(target)) {
                target.hurt(new DamageSource(level().registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(DamageTypes.GENERIC)), skillDamage(0.4f));
                if (target instanceof Player) {
                    target.addEffect(new MobEffectInstance(ModEffects.CONFUSION.get(), 20, 1, false, false));
                }
            }
        }
    }

    private void endSkill() {
        activeSkill = SkillType.NONE;
        skillTick = 0;
        skillLock = 0;
    }

    // ============ Bossbar data ============

    private void updateBossbarData() {
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<Player> players = level().getEntitiesOfClass(Player.class,
            new AABB(center, center).inflate(32), e -> true);
        for (Player player : players) {
            player.getPersistentData().putString("aaroncos_left_hand_name", getDisplayName().getString());
            player.getPersistentData().putDouble("aaroncos_left_hand_hp", getHealth());
            player.getPersistentData().putDouble("aaroncos_left_hand_max_hp", getMaxHealth());
            player.getPersistentData().putBoolean("aaroncos_left_hand_life", isAlive());
        }
    }

    private float skillDamage(float ratio) {
        return (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * ratio);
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
        boolean found = !level().getEntitiesOfClass(AaroncosRightHandEntity.class,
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

    // ============ Helpers ============

    private void damageAOE(double radius, float damage, net.minecraft.resources.ResourceKey<DamageType> damageType) {
        Vec3 center = new Vec3(getX(), getY(), getZ());
        List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(radius), e -> true);
        for (LivingEntity target : entities) {
            if (isTargetValid(target)) {
                target.hurt(new DamageSource(level().registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(damageType)), damage);
            }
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
            .add(Attributes.MOVEMENT_SPEED, 0.5)
            .add(Attributes.MAX_HEALTH, 250)
            .add(Attributes.ARMOR, 10)
            .add(Attributes.ATTACK_DAMAGE, 20)
            .add(Attributes.FOLLOW_RANGE, 64)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1)
            .add(Attributes.FLYING_SPEED, 1.0);
    }
}
