package net.tier1234.elemental_weaponry.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.init.ModKeybinds;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;
import net.tier1234.elemental_weaponry.powers.FirePowerRegistry;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

import java.util.List;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class PowerSlotHud {

    private static final ResourceLocation SLOT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "textures/gui/power_slot.png");

    private static final int SLOT_SIZE      = 20;   // pixels per slot
    private static final int SLOT_GAP       = 2;    // gap between slots
    private static final int HOTBAR_MARGIN  = 4;    // gap between hotbar and first power slot
    private static final int LABEL_HEIGHT   = 8;    // height of the key label text area

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "power_slots"),
                PowerSlotHud::render
        );
    }

    public static void render(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        if (mc.screen != null) return;
        if (!FireArmorItem.isFullSetEquipped(mc.player)) return;

        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();

        int hotbarWidth  = 182;
        int hotbarX      = (screenW - hotbarWidth) / 2;
        int hotbarY      = screenH - 22;

        int groupWidth = 3 * SLOT_SIZE + 2 * SLOT_GAP;

        int startX = hotbarX + hotbarWidth + HOTBAR_MARGIN;
        int startY = hotbarY;

        List<ElementalPower> powers = FirePowerRegistry.getPowers();

        for (int i = 0; i < 3; i++) {
            int slotX = startX + i * (SLOT_SIZE + SLOT_GAP);
            int slotY = startY;

            ElementalPower power = (i < powers.size()) ? powers.get(i) : null;
            renderSlot(graphics, slotX, slotY, power, i);
        }
    }

    private static void renderSlot(GuiGraphics graphics, int x, int y,
                                   ElementalPower power, int index) {
        Minecraft mc = Minecraft.getInstance();

        graphics.fill(x, y, x + SLOT_SIZE, y + SLOT_SIZE, 0xCC1A0D00);
        graphics.renderOutline(x, y, SLOT_SIZE, SLOT_SIZE, 0xFFC84A00);

        if (power != null) {
            int iconSize = 16;
            int iconX = x + (SLOT_SIZE - iconSize) / 2;
            int iconY = y + 1;
            graphics.renderItem(power.getIcon(), iconX, iconY);

            float cooldownFraction = power.getCooldownFraction(mc.player);
            if (cooldownFraction > 0f) {
                int overlayHeight = (int) (SLOT_SIZE * cooldownFraction);
                graphics.fill(x + 1, y + 1, x + SLOT_SIZE - 1, y + 1 + overlayHeight, 0x88000000);
            }
        }

        String keyLabel = getKeyLabel(index);
        int labelW = mc.font.width(keyLabel) + 4;
        int labelX = x + SLOT_SIZE - labelW - 1;
        int labelY = y + SLOT_SIZE - LABEL_HEIGHT;

        graphics.fill(labelX, labelY, labelX + labelW, labelY + LABEL_HEIGHT, 0xBB111111);
        graphics.drawString(mc.font, keyLabel,
                labelX + 2, labelY + 1,
                0xFFCCCCCC, false);
    }

    private static String getKeyLabel(int index) {
        Minecraft mc = Minecraft.getInstance();
        return switch (index) {
            case 0 -> getKeyName(ModKeybinds.SPECIAL_POWER_1);
            case 1 -> getKeyName(ModKeybinds.SPECIAL_POWER_2);
            case 2 -> getKeyName(ModKeybinds.SPECIAL_POWER_3);
            default -> "?";
        };
    }

    private static String getKeyName(net.minecraft.client.KeyMapping mapping) {
        if (mapping == null) return "?";
        String name = mapping.getTranslatedKeyMessage().getString();
        if (name.contains(".")) name = name.substring(name.lastIndexOf('.') + 1).toUpperCase();
        return name;
    }
}