package com.harackit.bajojajo.entity.gaminggod;

import com.harackit.bajojajo.bajojajo;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GaminggodRenderer extends MobRenderer<GaminggodEntity, GaminggodModel<GaminggodEntity>> 
{
    public GaminggodRenderer(EntityRendererProvider.Context context) {
        super(context, new GaminggodModel<>(context.bakeLayer(GaminggodModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(GaminggodEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(bajojajo.MODID, "textures/entity/gaminggod-texture.png");
    } 

}
