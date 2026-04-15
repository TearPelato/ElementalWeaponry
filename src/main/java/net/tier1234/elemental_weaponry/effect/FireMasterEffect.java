package net.tier1234.elemental_weaponry.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class FireMasterEffect extends MobEffect {

    private static final double ALLY_RADIUS = 24.0;

    public FireMasterEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide()) return true;
        if (!(entity instanceof Player player)) return true;

        Level level = player.level();
        AABB box = player.getBoundingBox().inflate(ALLY_RADIUS);

        List<Mob> nearbyFireMobs = level.getEntitiesOfClass(
                Mob.class, box, FireMasterEffect::isFireMob
        );

        for (Mob mob : nearbyFireMobs) {
            if (mob.getTarget() == player) {
                mob.setTarget(null);
            }
            if (mob.getLastHurtByMob() == player) {
                mob.setLastHurtByMob(null);
            }
        }

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    public static boolean isFireMob(LivingEntity entity) {
        return entity instanceof Blaze
                || entity instanceof Ghast
                || entity instanceof MagmaCube
                || entity instanceof WitherSkeleton
                || entity instanceof ZombifiedPiglin
                || entity instanceof Hoglin
                || entity instanceof Piglin
                || entity instanceof PiglinBrute
                || entity instanceof WitherBoss;
    }
}
