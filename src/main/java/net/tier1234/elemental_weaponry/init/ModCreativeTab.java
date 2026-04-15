package net.tier1234.elemental_weaponry.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;

import java.util.function.Supplier;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementalWeaponry.MOD_ID);

    public static final Supplier<CreativeModeTab> ELEMENTAL_WEAPONRY_TAB = CREATIVE_MODE_TAB.register(
            "elemental_weaponry",
            ()-> CreativeModeTab.builder(CreativeModeTab.Row.TOP,1)
                    .title(Component.translatable("itemGroup.elemental_weaponry.main"))
                    .icon(()-> new ItemStack(ModItems.FIRE_CHESTPLATE.get()))
                    .displayItems((parameter, output)-> {
                        output.accept(ModItems.FIRE_HELMET);
                        output.accept(ModItems.FIRE_CHESTPLATE);
                        output.accept(ModItems.FIRE_LEGGINGS);
                        output.accept(ModItems.FIRE_BOOTS);

                    })
                    .build());




    public static void register(IEventBus bus) {
        CREATIVE_MODE_TAB.register(bus);
    }
}
