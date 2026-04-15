package net.tier1234.elemental_weaponry.powers.fire;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

public class FireRescuePower extends ElementalPower {

    private static final int   FIRE_RADIUS    = 16;
    private static final int   BRUTE_COUNT    = 5;
    private static final float SPAWN_RADIUS   = 3.0f;
    private static final int   BRUTE_LIFETIME = 20 * 60;

    @Override
    public ItemStack getIcon() {
        return null;
//        TODO fixd
//        return new ItemStack(Items.GOLDEN_AXE);
    }

    @Override
    public ResourceLocation getIconLocation() {
        return null;
    }

    @Override
    public String getName() {
        return "Fire Rescue"; }

    @Override
    public int  getCooldownTicks() {
        return 20 * 180;
    }


    @Override
    public void onActivate(Player player) {
        Level level = player.level();
        if (level.isClientSide()) return;
        ServerLevel serverLevel = (ServerLevel) level;

        spawnFireCircle(player, serverLevel);
        spawnAlliedBrutes(player, serverLevel);

        player.displayClientMessage(
                Component.literal("§c§lFire Rescue §r§7— Brutes summoned!"),
                true
        );
    }

    private static void spawnFireCircle(Player player, ServerLevel level) {
        BlockPos center = player.blockPosition();
        int radiusSq    = FIRE_RADIUS * FIRE_RADIUS;

        for (int x = -FIRE_RADIUS; x <= FIRE_RADIUS; x++) {
            for (int z = -FIRE_RADIUS; z <= FIRE_RADIUS; z++) {
                if (x * x + z * z > radiusSq) continue;

                BlockPos ground = center.offset(x, 0, z);
                BlockPos above  = ground.above();
                if (level.getBlockState(ground).isSolidRender(level, ground)
                        && level.isEmptyBlock(above)) {
                    level.setBlock(above, Blocks.FIRE.defaultBlockState(), 3);
                }
            }
        }
    }


    private static void spawnAlliedBrutes(Player player, ServerLevel level) {
        Vec3 origin = player.position();

        for (int i = 0; i < BRUTE_COUNT; i++) {
            double angle  = (2 * Math.PI / BRUTE_COUNT) * i;
            double spawnX = origin.x + SPAWN_RADIUS * Math.cos(angle);
            double spawnZ = origin.z + SPAWN_RADIUS * Math.sin(angle);
            double spawnY = origin.y;

            PiglinBrute brute = EntityType.PIGLIN_BRUTE.create(level);
            if (brute == null) continue;

            brute.moveTo(spawnX, spawnY, spawnZ, (float) Math.toDegrees(angle), 0f);

            brute.getPersistentData().putUUID("FireRescueSummoner", player.getUUID());

            brute.getPersistentData().putInt("FireRescueLifetime", BRUTE_LIFETIME);

            level.addFreshEntityWithPassengers(brute);
            brute.finalizeSpawn(level, level.getCurrentDifficultyAt(brute.blockPosition()),
                    MobSpawnType.MOB_SUMMONED, null);
        }
    }
}