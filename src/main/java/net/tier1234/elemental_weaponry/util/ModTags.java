package net.tier1234.elemental_weaponry.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.tier1234.elemental_weaponry.ElementalWeaponry;

public class ModTags {
    public static class Items {

        public static final TagKey<Item> FIRE_ARMOR = createTag("fire_armor");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(ElementalWeaponry.MOD_ID, name));
        }
    }
}
