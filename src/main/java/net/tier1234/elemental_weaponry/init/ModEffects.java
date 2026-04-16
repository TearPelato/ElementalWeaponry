package net.tier1234.elemental_weaponry.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.effect.FireBlastEffect;
import net.tier1234.elemental_weaponry.effect.FireMasterEffect;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, ElementalWeaponry.MOD_ID);

    public static final Holder<MobEffect> FIRE_MASTER = MOB_EFFECTS.register("fire_master",
            () -> new FireMasterEffect(MobEffectCategory.NEUTRAL, 0xFF4500 ));

    public static final Holder<MobEffect> FIRE_BLAST = MOB_EFFECTS.register("fire_blast",
            ()-> new FireBlastEffect(MobEffectCategory.NEUTRAL, 0xFF4500));

    public static void register(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
