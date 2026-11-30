package org.mob.mob_lib.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Mob_lib.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.ENERGY_INPUT_HATCH);
        blockWithItem(ModBlocks.FLUID_INPUT_HATCH);
        blockWithItem(ModBlocks.FLUID_OUTPUT_HATCH);
        blockWithItem(ModBlocks.ITEM_INPUT_HATCH);
        blockWithItem(ModBlocks.ITEM_OUTPUT_HATCH);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
