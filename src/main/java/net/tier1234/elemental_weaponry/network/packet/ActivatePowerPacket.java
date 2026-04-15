package net.tier1234.elemental_weaponry.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.powers.FirePowerRegistry;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

public record ActivatePowerPacket(int slotIndex) implements CustomPacketPayload {

    public static final Type<ActivatePowerPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "activate_power")
    );

    public static final StreamCodec<FriendlyByteBuf, ActivatePowerPacket> STREAM_CODEC =
            StreamCodec.of(
                    (buf, pkt) -> buf.writeByte(pkt.slotIndex),
                    buf -> new ActivatePowerPacket(buf.readByte())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void handle(ActivatePowerPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;

            ElementalPower power = FirePowerRegistry.get(packet.slotIndex());
            if (power == null) return;
            if (!power.isReady(player)) return;

            power.onActivate(player);
            power.startCooldown(player);
        });
    }
}