package net.tier1234.elemental_weaponry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.tier1234.elemental_weaponry.init.ModKeybinds;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class ElementalWeaponryClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {

    }

    @SubscribeEvent
    public static void registerKeybind(RegisterKeyMappingsEvent event) {
        event.register(ModKeybinds.PRESS_X.get());
        event.register(ModKeybinds.PRESS_G.get());
        event.register(ModKeybinds.PRESS_H.get());
        event.register(ModKeybinds.PRESS_J.get());
    }
}
