package net.tier1234.elemental_weaponry.init;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.item.ModArmorMaterial;
import net.tier1234.elemental_weaponry.item.custom.FireArmorItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementalWeaponry.MOD_ID);

    public static final DeferredItem<FireArmorItem> FIRE_HELMET = ITEMS.register(
            "fire_helmet",
            () -> new FireArmorItem(
                    ModArmorMaterial.FIRE_ARMOR_MATERIAL,
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                            .durability(ArmorItem.Type.HELMET.getDurability(37))
            )
    );

    public static final DeferredItem<FireArmorItem> FIRE_CHESTPLATE = ITEMS.register(
            "fire_chestplate",
            () -> new FireArmorItem(
                    ModArmorMaterial.FIRE_ARMOR_MATERIAL,
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                            .durability(ArmorItem.Type.CHESTPLATE.getDurability(37))
            )
    );

    public static final DeferredItem<FireArmorItem> FIRE_LEGGINGS = ITEMS.register(
            "fire_leggings",
            () -> new FireArmorItem(
                    ModArmorMaterial.FIRE_ARMOR_MATERIAL,
                    ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.LEGGINGS.getDurability(37))
            )
    );

    public static final DeferredItem<FireArmorItem> FIRE_BOOTS = ITEMS.register(
            "fire_boots",
            () -> new FireArmorItem(
                    ModArmorMaterial.FIRE_ARMOR_MATERIAL,
                    ArmorItem.Type.BOOTS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.BOOTS.getDurability(37))
            )
    );


    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

}
