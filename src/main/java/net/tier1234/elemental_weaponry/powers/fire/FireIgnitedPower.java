package net.tier1234.elemental_weaponry.powers.fire;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

public class FireIgnitedPower extends ElementalPower {
    @Override
    public ItemStack getIcon() {
        return null;
    }

    @Override
    public ResourceLocation getIconLocation() {
        return null;
    }

    @Override
    public String getName() {
        return "Fire Ignited";
    }

    @Override
    public int getCooldownTicks() {
        return 2000;
    }

    @Override
    public void onActivate(Player player) {
        player.isOnFire();
        player.addEffect(new MobEffectInstance(
                MobEffects.DAMAGE_BOOST, 45, 4, false, false, true));

        player.addEffect(new MobEffectInstance(
                MobEffects.ABSORPTION, 45, 3, false, false, true));

        player.addEffect(new MobEffectInstance(
                MobEffects.REGENERATION, 45, 4, false, false, true));

        player.displayClientMessage(
                Component.literal("§c§lFire Ignited §r§7— 15s"),
                true
        );

    }
}
