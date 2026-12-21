package com.harackit.bajojajo.registry;

import java.util.ArrayList;
import java.util.function.Supplier;

import com.harackit.bajojajo.bajojajo;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds 
{
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(
        BuiltInRegistries.SOUND_EVENT, bajojajo.MODID
    );

    public static final Supplier<SoundEvent> GREENIUM_HORN_DOOR  = registerSoundEvent("greenium_horn_door");
    public static final Supplier<SoundEvent> GREENIUM_HORN_JIGGLEBALLS = registerSoundEvent("greenium_horn_jiggleballs");
    public static final Supplier<SoundEvent> GREENIUM_HORN_STEEL = registerSoundEvent("greenium_horn_steel");
    public static final Supplier<SoundEvent> GREENIUM_HORN_TISSUE = registerSoundEvent("greenium_horn_tissue");

    public static final Supplier<SoundEvent> GAMINGGOD_ATTACKED = registerSoundEvent("gaminggod_attacked");
    public static final Supplier<SoundEvent> GAMINGGOD_KILLED = registerSoundEvent("gaminggod_killed");

    public static Supplier<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(bajojajo.MODID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
