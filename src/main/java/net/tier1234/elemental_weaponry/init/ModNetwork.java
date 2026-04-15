package net.tier1234.elemental_weaponry.init;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.network.packet.ActivatePowerPacket;
import net.tier1234.elemental_weaponry.network.packet.ToggleLavaWalkPacket;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ModNetwork {

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                ToggleLavaWalkPacket.TYPE,
                ToggleLavaWalkPacket.STREAM_CODEC,
                ToggleLavaWalkPacket::handle
        );
        registrar.playToServer(
                ActivatePowerPacket.TYPE,
                ActivatePowerPacket.STREAM_CODEC,
                ActivatePowerPacket::handle
        );
    }

    public static void register() { }

    public static <T extends CustomPacketPayload> void sendToServer(T packet) {
        PacketDistributor.sendToServer(packet);
    }
}