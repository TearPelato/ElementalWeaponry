package net.tier1234.elemental_weaponry.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;
import net.tier1234.elemental_weaponry.util.ModTags;

public class ModToolTiers {
    public static final Tier FIRE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ELEMENTAL_TOOLS,
            2031, 9.0F, 4.0F, 15,()-> Ingredient.of(Items.NETHERITE_INGOT));

    public static final Tier WATER = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ELEMENTAL_TOOLS,
            2031, 9.0F, 4.0F, 15,()-> Ingredient.of(Items.NETHERITE_INGOT));

    public static final Tier AIR = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ELEMENTAL_TOOLS,
            2031, 9.0F, 4.0F, 15,()-> Ingredient.of(Items.NETHERITE_INGOT));

    public static final Tier EARTH = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ELEMENTAL_TOOLS,
            2031, 9.0F, 4.0F, 15,()-> Ingredient.of(Items.NETHERITE_INGOT));

    public static final Tier ELEMENTAL_MASTER = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_ELEMENTAL_TOOLS,
            5032, 12.5F, 11.0F, 35,()-> Ingredient.of(Items.NETHERITE_INGOT));


}
