package net.tier1234.elemental_weaponry.powers.core;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public abstract class ElementalPower {

    public abstract ItemStack getIcon();

    public ResourceLocation getIconLocation() {
        return null;
    }

    public abstract String getName();

    public abstract int getCooldownTicks();

    public abstract void onActivate(Player player);

    public float getCooldownFraction(Player player) {
        if (getCooldownTicks() <= 0) return 0f;
        PowerCooldownData data = PowerCooldownData.get(player);
        int remaining = data.getRemaining(getPowerId());
        return Math.clamp((float) remaining / getCooldownTicks(), 0f, 1f);
    }

    public boolean isReady(Player player) {
        return PowerCooldownData.get(player).getRemaining(getPowerId()) <= 0;
    }

    public void startCooldown(Player player) {
        PowerCooldownData.get(player).set(getPowerId(), getCooldownTicks());
    }

    public String getPowerId() {
        return getClass().getSimpleName().toLowerCase();
    }
}