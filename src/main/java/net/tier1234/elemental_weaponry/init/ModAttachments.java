package net.tier1234.elemental_weaponry.init;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.effect.data.FireMasterData;
import net.tier1234.elemental_weaponry.powers.core.PowerCooldownData;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, ElementalWeaponry.MOD_ID);

    public static final Supplier<AttachmentType<FireMasterData>> FIRE_MASTER_DATA =
            ATTACHMENT_TYPES.register("fire_master_data", () ->
                    AttachmentType.serializable(FireMasterData::new).build()
            );

    public static final Supplier<AttachmentType<PowerCooldownData>> POWER_COOLDOWN_DATA =
            ATTACHMENT_TYPES.register("power_cooldown_data", () ->
                    AttachmentType.serializable(PowerCooldownData::new).build()
            );

    /** Convenience getter — never returns null (NeoForge creates it on first access). */
    public static FireMasterData getFireData(Player player) {
        return player.getData(FIRE_MASTER_DATA.get());
    }

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}