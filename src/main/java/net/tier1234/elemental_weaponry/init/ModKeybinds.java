package net.tier1234.elemental_weaponry.init;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.jarjar.nio.util.Lazy;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {

    public static KeyMapping SPECIAL_ARMOR_ABILITY = new KeyMapping("key.elemental_weaponry.special_ability",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_X,
            "key.categories.elemental_weaponry");

    public static KeyMapping SPECIAL_POWER_1 = new KeyMapping("key.elemental_weaponry.special_power_1",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.elemental_weaponry");

    public static KeyMapping SPECIAL_POWER_2 = new KeyMapping("key.elemental_weaponry.special_power_2",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "key.categories.elemental_weaponry");

    public static KeyMapping SPECIAL_POWER_3 = new KeyMapping("key.elemental_weaponry.special_power_3",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_J,
            "key.categories.elemental_weaponry");

    public static final Lazy<KeyMapping> PRESS_X = Lazy.of(() -> SPECIAL_ARMOR_ABILITY);

    public static final Lazy<KeyMapping> PRESS_G = Lazy.of(() -> SPECIAL_POWER_1);
    public static final Lazy<KeyMapping> PRESS_H = Lazy.of(() -> SPECIAL_POWER_2);
    public static final Lazy<KeyMapping> PRESS_J = Lazy.of(() -> SPECIAL_POWER_3);


    public static void register() {

    }
}
