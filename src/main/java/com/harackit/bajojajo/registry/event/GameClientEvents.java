package com.harackit.bajojajo.registry.event;

import com.harackit.bajojajo.bajojajo;
import com.harackit.bajojajo.entity.gaminggod.GaminggodRenderer;
import com.harackit.bajojajo.registry.ModEntities;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = bajojajo.MODID)
public class GameClientEvents 
{
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.GAMINGGOD.get(), GaminggodRenderer::new);
    }
}
