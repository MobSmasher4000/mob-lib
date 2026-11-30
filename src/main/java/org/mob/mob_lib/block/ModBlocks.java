package org.mob.mob_lib.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.block.custom.hatch.*;
import org.mob.mob_lib.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Mob_lib.MOD_ID);

    // Hatches
    public static final DeferredBlock<ItemInputHatchBlock> ITEM_INPUT_HATCH = registerBlock("item_input_hatch",
            () -> new ItemInputHatchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<ItemOutputHatchBlock> ITEM_OUTPUT_HATCH = registerBlock("item_output_hatch",
            () -> new ItemOutputHatchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<FluidInputHatchBlock> FLUID_INPUT_HATCH = registerBlock("fluid_input_hatch",
            () -> new FluidInputHatchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<FluidOutputHatchBlock> FLUID_OUTPUT_HATCH = registerBlock("fluid_output_hatch",
            () -> new FluidOutputHatchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<EnergyInputHatchBlock> ENERGY_INPUT_HATCH = registerBlock("energy_input_hatch",
            () -> new EnergyInputHatchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops()));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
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