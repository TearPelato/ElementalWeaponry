package net.tier1234.elemental_weaponry.event;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.init.ModKeybinds;
import net.tier1234.elemental_weaponry.init.ModNetwork;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;
import net.tier1234.elemental_weaponry.network.packet.ActivatePowerPacket;
import net.tier1234.elemental_weaponry.network.packet.ToggleLavaWalkPacket;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class KeybindHandler {

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        while (ModKeybinds.SPECIAL_ARMOR_ABILITY.consumeClick()) {
            if (FireArmorItem.isFullSetEquipped(mc.player)) {
                ModNetwork.sendToServer(new ToggleLavaWalkPacket());
            } else {
                mc.player.displayClientMessage(
                        Component.translatable("message.elementalweaponry.no_elemental_fullset"), true);
            }
        }
        while (ModKeybinds.SPECIAL_POWER_1.consumeClick()) {
            if (FireArmorItem.isFullSetEquipped(mc.player)) {
                ModNetwork.sendToServer(new ActivatePowerPacket(0));
            }
        }
        while (ModKeybinds.SPECIAL_POWER_2.consumeClick()) {
            if (FireArmorItem.isFullSetEquipped(mc.player)) {
                ModNetwork.sendToServer(new ActivatePowerPacket(1));
            }
        }
        while (ModKeybinds.SPECIAL_POWER_3.consumeClick()) {
            if (FireArmorItem.isFullSetEquipped(mc.player)) {
                ModNetwork.sendToServer(new ActivatePowerPacket(2));
            }
        }


    }
}