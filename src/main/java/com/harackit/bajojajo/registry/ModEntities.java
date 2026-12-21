package com.harackit.bajojajo.registry;

import java.util.function.Supplier;

import com.harackit.bajojajo.bajojajo;
import com.harackit.bajojajo.entity.gaminggod.GaminggodEntity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(
        BuiltInRegistries.ENTITY_TYPE, bajojajo.MODID
    );

    public static final Supplier<EntityType<GaminggodEntity>> GAMINGGOD = ENTITY_TYPES.register(
        "gaminggod", 
        () -> EntityType.Builder.<GaminggodEntity>of(GaminggodEntity::new, MobCategory.CREATURE).sized(1f, 1.25f).build("gaminggod")
    );

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }  
}
