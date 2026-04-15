package net.tier1234.elemental_weaponry.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

import java.util.function.Supplier;

public class FireArmorItem extends ArmorItem {

    public FireArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
    }

    /** True only when all four Fire Armor pieces are worn simultaneously. */
    public static boolean isFullSetEquipped(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).getItem()  instanceof FireArmorItem
                && player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof FireArmorItem
                && player.getItemBySlot(EquipmentSlot.LEGS).getItem()  instanceof FireArmorItem
                && player.getItemBySlot(EquipmentSlot.FEET).getItem()  instanceof FireArmorItem;
    }

    /** True when at least one Fire Armor piece is worn. */
    public static boolean hasAnyPiece(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (player.getItemBySlot(slot).getItem() instanceof FireArmorItem) return true;
        }
        return false;
    }
}