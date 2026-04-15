package net.tier1234.elemental_weaponry.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.effect.data.FireMasterData;
import net.tier1234.elemental_weaponry.init.ModAttachments;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;

public record ToggleLavaWalkPacket() implements CustomPacketPayload {

    public static final Type<ToggleLavaWalkPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "toggle_lava_walk")
    );

    public static final StreamCodec<FriendlyByteBuf, ToggleLavaWalkPacket> STREAM_CODEC =
            StreamCodec.unit(new ToggleLavaWalkPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void handle(ToggleLavaWalkPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer serverPlayer)) return;
            if (!FireArmorItem.isFullSetEquipped(serverPlayer)) return;

            FireMasterData data = ModAttachments.getFireData(serverPlayer);
            data.toggleLavaWalk();

            String msgKey = data.isLavaWalkEnabled()
                    ? "message.elementalweaponry.special_ability_on"
                    : "message.elementalweaponry.special_ability_off";

            serverPlayer.displayClientMessage(Component.translatable(msgKey), true);
        });
    }
}