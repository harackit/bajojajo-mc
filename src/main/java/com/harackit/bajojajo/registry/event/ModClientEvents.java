package com.harackit.bajojajo.registry.event;

import com.harackit.bajojajo.bajojajo;
import com.harackit.bajojajo.entity.gaminggod.GaminggodModel;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = bajojajo.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents 
{
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GaminggodModel.LAYER_LOCATION, GaminggodModel::createBodyLayer);
    }
}
