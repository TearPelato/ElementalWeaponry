package net.tier1234.elemental_weaponry.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, ElementalWeaponry.MOD_ID);

    /*public static final Holder<MobEffect> FIRE_MASTER = MOB_EFFECTS.register("fire_master",
            () -> new FireMasterEffect(MobEffectCategory.NEUTRAL, 0x36ebab)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED,
                            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "fire_master"), -0.25f,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
*/


    public static void register(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
