package net.tier1234.elemental_weaponry;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.tier1234.elemental_weaponry.init.*;
import net.tier1234.elemental_weaponry.item.ModArmorMaterial;
import net.tier1234.elemental_weaponry.powers.PowersRegistry;
import net.tier1234.elemental_weaponry.powers.fire.FireBlastPower;
import net.tier1234.elemental_weaponry.powers.fire.FireIgnitedPower;
import net.tier1234.elemental_weaponry.powers.fire.FireRescuePower;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ElementalWeaponry.MOD_ID)
public class ElementalWeaponry {
    public static final String MOD_ID = "elemental_weaponry";
    private static final Logger LOGGER = LogUtils.getLogger();


    public ElementalWeaponry(IEventBus modEventBus, ModContainer modContainer) {

        ModItems.register(modEventBus);
        ModCreativeTab.register(modEventBus);
        ModEffects.register(modEventBus);
        ModArmorMaterial.register(modEventBus);
        ModAttachments.register(modEventBus);
        ModKeybinds.register();

        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        if(!ModList.get().isLoaded("configured")) {
            modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }
    }

    private void clientSetup(FMLClientSetupEvent event) {
        PowersRegistry.register(
                new FireIgnitedPower(),
                new FireBlastPower(),
                new FireRescuePower()
        );
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }


    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }


}
