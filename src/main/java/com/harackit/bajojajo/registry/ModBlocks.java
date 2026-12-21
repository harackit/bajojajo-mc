package com.harackit.bajojajo.registry;

import java.util.function.Supplier;

import com.harackit.bajojajo.bajojajo;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks 
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(bajojajo.MODID);

    public static final DeferredBlock<Block> GREENIUM_BLOCK = registerBlock(
        "greenium_block", 
        () -> new Block(BlockBehaviour.Properties.of()
            .strength(3.67f)
            .sound(SoundType.MUDDY_MANGROVE_ROOTS)
            .instrument(NoteBlockInstrument.DRAGON)
            .jumpFactor(3.0f)
        )
    );

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
