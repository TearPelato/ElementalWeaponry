package net.tier1234.elemental_weaponry.powers.fire;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.tier1234.elemental_weaponry.init.ModEffects;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

public class FireBlastPower extends ElementalPower {

    @Override public ItemStack getIcon()          { return new ItemStack(Items.FIRE_CHARGE); }
    @Override public String    getName()          { return "Fire Blast"; }
    @Override public int       getCooldownTicks() { return 20 * 60; } // 60s cooldown potere

    @Override
    public void onActivate(Player player) {
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                ModEffects.FIRE_BLAST,
                20 * 30,
                0,
                false, true, true
        ));

        player.displayClientMessage(
                Component.literal("§c§lFire Blast §r§7— Right-click to shoot! (30s)"),
                true
        );
    }

    public static void shootFireball(Player player) {
        Level level = player.level();
        if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)) return;

        Vec3 look   = player.getLookAngle();
        Vec3 origin = player.getEyePosition().add(look.scale(1.5));
        Vec3 base = player.getEyePosition();

        LargeFireball fireball = new LargeFireball(
                serverLevel,
                player,
                base,
                2
        );
        fireball.setPos(origin.x, origin.y, origin.z);
        serverLevel.addFreshEntity(fireball);
    }
}