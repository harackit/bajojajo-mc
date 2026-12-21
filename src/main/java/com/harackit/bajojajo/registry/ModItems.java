package com.harackit.bajojajo.registry;

import java.util.List;

import com.harackit.bajojajo.bajojajo;
import com.harackit.bajojajo.item.AbstractGreeniumHorn;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(bajojajo.MODID);

    public static final DeferredItem<Item> JAPKO = ITEMS.register(
        "japko", () -> new Item(new Item.Properties().food(ModFoodProperties.JAPKO))
    );
    
    public static final DeferredItem<Item> GAMINGGOD_SPAWN_EGG = ITEMS.register(
        "gaminggod_spawn_egg", 
        () -> new DeferredSpawnEggItem(ModEntities.GAMINGGOD, 0xf9f9f9, 0xf81b32, new Item.Properties())
    );

    public static final DeferredItem<Item> GREENIUM_HORN_DOOR = ITEMS.register(
        "greenium_horn_door", 
        () -> new AbstractGreeniumHorn(new Item.Properties().stacksTo(1), ModSounds.GREENIUM_HORN_DOOR.get(), 55) {
            public void appendHoverText(ItemStack stack, TooltipContext context, List<net.minecraft.network.chat.Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.bajojajo.greenium_horn_door"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            };
        }
    );

    public static final DeferredItem<Item> GREENIUM_HORN_JIGGLEBALLS = ITEMS.register(
        "greenium_horn_jiggleballs", 
        () -> new AbstractGreeniumHorn(new Item.Properties().stacksTo(1), ModSounds.GREENIUM_HORN_JIGGLEBALLS.get(), 55) {
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.bajojajo.greenium_horn_jiggleballs"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            };
        }
    );

    public static final DeferredItem<Item> GREENIUM_HORN_STEEL = ITEMS.register(
        "greenium_horn_steel",
        () -> new AbstractGreeniumHorn(new Item.Properties().stacksTo(1), ModSounds.GREENIUM_HORN_STEEL.get(), 104) {
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.bajojajo.greenium_horn_steel"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            };
        }
    );

    public static final DeferredItem<Item> GREENIUM_HORN_TISSUE = ITEMS.register(
        "greenium_horn_tissue",
        () -> new AbstractGreeniumHorn(new Item.Properties().stacksTo(1), ModSounds.GREENIUM_HORN_TISSUE.get(), 60) {
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.bajojajo.greenium_horn_tissue"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            };
        }
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
