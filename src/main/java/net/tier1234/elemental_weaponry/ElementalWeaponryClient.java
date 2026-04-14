package net.tier1234.elemental_weaponry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class ElementalWeaponryClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {

    }
}
