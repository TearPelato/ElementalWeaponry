package net.tier1234.elemental_weaponry.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tier1234.elemental_weaponry.ElementalWeaponry;
import net.tier1234.elemental_weaponry.util.ModTags;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ModArmorMaterial {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, ElementalWeaponry.MOD_ID);

    public static final Holder<ArmorMaterial> FIRE_ARMOR_MATERIAL = ARMOR_MATERIALS.register(
            "fire",
            () -> new ArmorMaterial(
                    buildDefenseMap(3, 6, 8, 3, 3),
                    15,
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(ModTags.Items.FIRE_ARMOR),
                    List.of(new ArmorMaterial.Layer(
                            ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, "fire")
                    )),
                    2.0f,
                    0.1f
            )
    );

    private static Map<ArmorItem.Type, Integer> buildDefenseMap(
            int boots, int leggings, int chestplate, int helmet, int body) {
        Map<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
        map.put(ArmorItem.Type.BOOTS,      boots);
        map.put(ArmorItem.Type.LEGGINGS,   leggings);
        map.put(ArmorItem.Type.CHESTPLATE, chestplate);
        map.put(ArmorItem.Type.HELMET,     helmet);
        map.put(ArmorItem.Type.BODY,       body);
        return map;
    }
    public static void register(IEventBus bus) {
        ARMOR_MATERIALS.register(bus);
    }
}