package com.korku.kecikafa;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

public class GoatStalker extends Monster {
    private static final net.minecraft.resources.Identifier WATCHED = KeciKafa.id("watched_slow");

    public GoatStalker(EntityType<? extends GoatStalker> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 100.0)          // 50 kalp
                .add(Attributes.ATTACK_DAMAGE, 14.0)        // zırhsız 7 kalp (Normal)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 40.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
    }

    public static boolean canSpawn(EntityType<GoatStalker> type, ServerLevelAccessor level,
                                   EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        return level.getLevel().isDarkOutside()
                && Monster.checkMonsterSpawnRules(type, level, reason, pos, random);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        AttributeInstance speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null) return;
        boolean watched = level.players().stream().anyMatch(this::isLookedAtBy);
        if (watched && !speed.hasModifier(WATCHED)) {
            // Bakılırken hız %75 azalır
            speed.addTransientModifier(new AttributeModifier(WATCHED, -0.75,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        } else if (!watched && speed.hasModifier(WATCHED)) {
            speed.removeModifier(WATCHED);
        }
    }

    private boolean isLookedAtBy(Player player) {
        if (player.isSpectator() || distanceToSqr(player) > 48 * 48 || !player.hasLineOfSight(this)) return false;
        Vec3 toMob = getBoundingBox().getCenter().subtract(player.getEyePosition()).normalize();
        return player.getViewVector(1.0F).dot(toMob) > 0.85; // yaklaşık 32 derecelik koni
    }
}
