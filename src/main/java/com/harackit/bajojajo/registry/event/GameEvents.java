package com.harackit.bajojajo.registry.event;

import com.harackit.bajojajo.bajojajo;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;

@EventBusSubscriber(modid = bajojajo.MODID)
public class GameEvents 
{
    private static final ResourceKey<StructureProcessorList> EMPTY_PROCESSORS = 
        ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.withDefaultNamespace("empty"));
        
    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        RegistryAccess access = event.getServer().registryAccess();
        Registry<StructureTemplatePool> pools = access.registryOrThrow(Registries.TEMPLATE_POOL);
        net.minecraft.core.Holder<StructureProcessorList> emptyProcessors = 
            access.registryOrThrow(Registries.PROCESSOR_LIST).getHolderOrThrow(EMPTY_PROCESSORS);

        addHouse(pools, emptyProcessors, "minecraft:village/plains/houses", bajojajo.MODID + ":village/plains_gaminggod", 1);
        addHouse(pools, emptyProcessors, "minecraft:village/desert/houses", bajojajo.MODID + ":village/plains_gaminggod", 1);
        addHouse(pools, emptyProcessors, "minecraft:village/savanna/houses", bajojajo.MODID + ":village/plains_gaminggod",1);
        addHouse(pools, emptyProcessors, "minecraft:village/taiga/houses", bajojajo.MODID + ":village/plains_gaminggod", 1);
    }

    private static void addHouse(
        Registry<StructureTemplatePool> pools, Holder<StructureProcessorList> processors,
        String poolId, String templateId, int weight
    ) {
        StructureTemplatePool pool = pools.get(ResourceLocation.parse(poolId));
        if(pool == null) return;

        StructurePoolElement piece = StructurePoolElement.legacy(templateId, processors).apply(StructureTemplatePool.Projection.RIGID);

        for(int i=0; i<weight; i++) {
            pool.templates.add(piece);
        }

        bajojajo.LOGGER.info("added {} to {} (weight {})", templateId, poolId, weight);
    }

}
