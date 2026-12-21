package com.harackit.bajojajo.registry.event;

import com.harackit.bajojajo.bajojajo;
import com.harackit.bajojajo.entity.gaminggod.GaminggodEntity;
import com.harackit.bajojajo.registry.ModEntities;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = bajojajo.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents 
{
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.GAMINGGOD.get(), GaminggodEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(
            ModEntities.GAMINGGOD.get(), 
            SpawnPlacementTypes.ON_GROUND, 
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Mob::checkMobSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE
        );
    }
}
