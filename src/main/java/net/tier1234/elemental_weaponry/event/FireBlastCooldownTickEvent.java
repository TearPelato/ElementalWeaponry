package net.tier1234.elemental_weaponry.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID)
public class FireBlastCooldownTickEvent {

    private static final String NBT_SHOT_CD = "FireBlastShotCooldown";

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;

        var data = event.getEntity().getPersistentData();
        int cd   = data.getInt(NBT_SHOT_CD);
        if (cd > 0) data.putInt(NBT_SHOT_CD, cd - 1);
    }
}