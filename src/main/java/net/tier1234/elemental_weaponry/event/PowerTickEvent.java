package net.tier1234.elemental_weaponry.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.powers.core.PowerCooldownData;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID)
public class PowerTickEvent {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;
        PowerCooldownData.get(event.getEntity()).tick();
    }
}