package net.tier1234.elemental_weaponry.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementalWeaponry.MOD_ID);




    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

}
