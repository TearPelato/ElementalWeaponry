package net.tier1234.elemental_weaponry.powers.core;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.tier1234.elemental_weaponry.init.ModAttachments;

import java.util.HashMap;
import java.util.Map;

public class PowerCooldownData implements INBTSerializable<CompoundTag> {

    private final Map<String, Integer> cooldowns = new HashMap<>();

    public int getRemaining(String powerId) {
        return cooldowns.getOrDefault(powerId, 0);
    }

    public void set(String powerId, int ticks) {
        if (ticks <= 0) cooldowns.remove(powerId);
        else cooldowns.put(powerId, ticks);
    }

    public void tick() {
        cooldowns.replaceAll((id, remaining) -> Math.max(0, remaining - 1));
        cooldowns.entrySet().removeIf(e -> e.getValue() <= 0);
    }

    public static PowerCooldownData get(Player player) {
        return player.getData(ModAttachments.POWER_COOLDOWN_DATA.get());
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        cooldowns.forEach(tag::putInt);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        cooldowns.clear();
        for (String key : tag.getAllKeys()) {
            cooldowns.put(key, tag.getInt(key));
        }
    }
}