package com.harackit.bajojajo;

import org.slf4j.Logger;

import com.harackit.bajojajo.registry.ModBlocks;
import com.harackit.bajojajo.registry.ModEntities;
import com.harackit.bajojajo.registry.ModItems;
import com.harackit.bajojajo.registry.ModSounds;
import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

//value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(bajojajo.MODID)
public class bajojajo 
{
    public static final String MODID = "bajojajo";
    //slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
   
    //constructor is the first code that is run when mod is loaded
    //FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically
    public bajojajo(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // register for server and other game events
        //necessary if and only if THIS class (bajojajo) needs to respond directly to events; do not add line if there are no @SubscribeEvent functions in THIS class
        NeoForge.EVENT_BUS.register(this);
        
        // ######
        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModSounds.register(modEventBus);
        // ######

        // register item to creative tab
        modEventBus.addListener(this::addCreative);

        //register  mod's ModConfigSpec so FML can create and load the config file
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) { 
        
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.JAPKO);
            event.accept(ModBlocks.GREENIUM_BLOCK);
        }
        
        if(event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.GAMINGGOD_SPAWN_EGG);
        }
        if(event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModItems.GREENIUM_HORN_DOOR);
            event.accept(ModItems.GREENIUM_HORN_JIGGLEBALLS);
            event.accept(ModItems.GREENIUM_HORN_STEEL);
            event.accept(ModItems.GREENIUM_HORN_TISSUE);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("bajo. jajo.");
    }
}
