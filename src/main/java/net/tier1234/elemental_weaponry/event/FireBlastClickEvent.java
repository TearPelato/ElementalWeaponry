package net.tier1234.elemental_weaponry.event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.init.ModEffects;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;
import net.tier1234.elemental_weaponry.powers.fire.FireBlastPower;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class FireBlastClickEvent {

    private static final int SHOT_COOLDOWN_TICKS = 10;
    private static final String NBT_SHOT_CD = "FireBlastShotCooldown";

    @SubscribeEvent
    public static void onRightClickEmpty(PlayerInteractEvent.RightClickEmpty event) {
        handleShot(event);
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        handleShot(event);
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        handleShot(event);
    }

    private static void handleShot(PlayerInteractEvent event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!FireArmorItem.isFullSetEquipped(player)) return;
        if (!player.hasEffect(ModEffects.FIRE_BLAST)) return;

        int shotCd = player.getPersistentData().getInt(NBT_SHOT_CD);
        if (shotCd > 0) return;

        FireBlastPower.shootFireball(player);

        player.getPersistentData().putInt(NBT_SHOT_CD, SHOT_COOLDOWN_TICKS);

    }
}