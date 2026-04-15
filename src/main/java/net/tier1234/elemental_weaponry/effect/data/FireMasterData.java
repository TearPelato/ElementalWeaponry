package net.tier1234.elemental_weaponry.effect.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.common.util.INBTSerializable;

public class FireMasterData implements INBTSerializable<CompoundTag> {

    private boolean lavaWalkEnabled = true;

    public boolean isLavaWalkEnabled()            { return lavaWalkEnabled; }
    public void    setLavaWalkEnabled(boolean v)  { lavaWalkEnabled = v;    }
    public void    toggleLavaWalk()               { lavaWalkEnabled = !lavaWalkEnabled; }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("lavaWalkEnabled", lavaWalkEnabled);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        lavaWalkEnabled = tag.getBoolean("lavaWalkEnabled");
    }
}