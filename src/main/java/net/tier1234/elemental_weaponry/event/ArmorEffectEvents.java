package net.tier1234.elemental_weaponry.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.effect.data.FireMasterData;
import net.tier1234.elemental_weaponry.init.ModAttachments;
import net.tier1234.elemental_weaponry.init.ModEffects;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;

import java.util.List;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID)
public class ArmorEffectEvents {

    private static final int EFFECT_DURATION = 30;
    private static final int STRENGTH_AMP    = 1;
    private static final double PACIFY_RADIUS = 16.0;
    private static final int LAVA_RADIUS = 2;

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        Level  level  = player.level();
        if (level.isClientSide() || player.tickCount % 10 != 0) return;

        if (FireArmorItem.hasAnyPiece(player)) {
            applySinglePieceEffects(player);
        }

        if (FireArmorItem.isFullSetEquipped(player)) {
            applyFullSetEffects(player, level);
        }
    }


    private static void applySinglePieceEffects(Player player) {
        player.addEffect(new MobEffectInstance(
                MobEffects.FIRE_RESISTANCE, EFFECT_DURATION, 0, false, false, true));

        player.addEffect(new MobEffectInstance(
                MobEffects.DAMAGE_BOOST, EFFECT_DURATION, STRENGTH_AMP, false, false, true));
    }


    private static void applyFullSetEffects(Player player, Level level) {
        FireMasterData data = ModAttachments.getFireData(player);

        if (data.isLavaWalkEnabled()) {
            applyLavaWalk(player, level);
        }
        player.addEffect(new MobEffectInstance(
                ModEffects.FIRE_MASTER,
                30,
                0,
                false,
                false,
                true
        ));
    }

    private static void applyLavaWalk(Player player, Level level) {
        BlockPos origin = player.blockPosition();

        for (int x = -LAVA_RADIUS; x <= LAVA_RADIUS; x++) {
            for (int z = -LAVA_RADIUS; z <= LAVA_RADIUS; z++) {
                if (Math.sqrt(x * x + z * z) > LAVA_RADIUS) continue;

                BlockPos below = origin.offset(x, -1, z);
                BlockState state = level.getBlockState(below);

                if (state.is(Blocks.LAVA) && state.getFluidState().isSource()) {
                    level.setBlockAndUpdate(below, Blocks.MAGMA_BLOCK.defaultBlockState());
                }
            }
        }
    }

    private static void pacifyFireMobs(Player player, Level level) {
        AABB box = player.getBoundingBox().inflate(PACIFY_RADIUS);

        List<Mob> targets = level.getEntitiesOfClass(
                Mob.class, box,
                mob -> isNetherFireMob(mob) && mob.getTarget() == player
        );

        for (Mob mob : targets) {
            mob.setTarget(null);
            mob.setLastHurtByMob(null);
        }
    }

    private static boolean isNetherFireMob(LivingEntity e) {
        return e instanceof Blaze
                || e instanceof Ghast
                || e instanceof MagmaCube
                || e instanceof WitherSkeleton
                || e instanceof ZombifiedPiglin
                || e instanceof Hoglin
                || e instanceof Piglin;
    }
}