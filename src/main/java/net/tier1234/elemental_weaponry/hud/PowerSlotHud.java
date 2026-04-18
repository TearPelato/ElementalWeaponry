package net.tier1234.elemental_weaponry.hud;

import com.mojang.blaze3d.systems.RenderSystem;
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
import net.tier1234.elemental_weaponry.powers.PowersRegistry;
import net.tier1234.elemental_weaponry.powers.core.ElementalPower;

import java.util.List;

@EventBusSubscriber(modid = ElementalWeaponry.MOD_ID, value = Dist.CLIENT)
public class PowerSlotHud {

    private static final ResourceLocation SLOT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "textures/gui/hud/powers_hud.png");

    private static final int SLOT_W = 20;
    private static final int SLOT_H = 22;
    private static final int TEX_W  = 66;
    private static final int TEX_H  = 34;
    private static final int SLOT_SIZE  = 22;
    private static final int SLOT_GAP   = 0;
    private static final int HOTBAR_MARGIN = 4;
    private static final int LABEL_HEIGHT  = 8;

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

        int hotbarWidth = 182;
        int hotbarX     = (screenW - hotbarWidth) / 2;
        int hotbarY     = screenH - 22;

        int startX = hotbarX + hotbarWidth + HOTBAR_MARGIN;
        int startY = hotbarY + (22 - SLOT_H) / 2;

        List<ElementalPower> powers = PowersRegistry.getPowers();

        for (int i = 0; i < 3; i++) {
            int slotX = startX + i * (SLOT_W + SLOT_GAP);
            ElementalPower power = (i < powers.size()) ? powers.get(i) : null;
            renderSlot(graphics, slotX, startY, power, i);
        }
    }

    private static void renderSlot(GuiGraphics graphics, int x, int y,
                                   ElementalPower power, int index) {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        graphics.blit(
                SLOT_TEXTURE,
                x, y,
                SLOT_W, SLOT_H,
                (float)(index * SLOT_W), 0f,
                SLOT_W, SLOT_H,
                TEX_W, TEX_H
        );

        if (power != null) {
            int iconX = x + 3;
            int iconY = y + 4;
            graphics.renderItem(power.getIcon(), iconX, iconY);

            float cooldownFraction = power.getCooldownFraction(mc.player);
            if (cooldownFraction > 0f) {
                int overlayH = (int) ((SLOT_H - 4) * cooldownFraction);
                graphics.fill(x + 3, y + 4,
                        x + SLOT_W - 3, y + 4 + overlayH,
                        0xAA000000);
            }
        }

        String keyLabel = getKeyLabel(index);
        int labelX = x + SLOT_W - mc.font.width(keyLabel) - 2;
        int labelY = y + SLOT_H - 7;

        graphics.drawString(mc.font, keyLabel, labelX, labelY, 0xFFCCCCCC, true);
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