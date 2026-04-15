package net.tier1234.elemental_weaponry.init;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.jarjar.nio.util.Lazy;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {

    public static final String CATEGORY = "key.categories.elementalweaponry";

    public static KeyMapping SPECIAL_ARMOR_ABILITY = new KeyMapping("key.elemental_weaponry.special_ability",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_X,
            "key.categories.elemental_weaponry");

    public static final Lazy<KeyMapping> PRESS_X = Lazy.of(() -> SPECIAL_ARMOR_ABILITY);


    public static void register() {

    }
}
