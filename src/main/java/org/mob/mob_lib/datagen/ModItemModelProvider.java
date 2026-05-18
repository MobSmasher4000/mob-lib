package org.mob.mob_lib.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Mob_lib.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.UPGRADE_BASE.get());

        basicItem(ModItems.UPGRADE_SPEED_TIER_1.get());
        basicItem(ModItems.UPGRADE_SPEED_TIER_2.get());
        basicItem(ModItems.UPGRADE_SPEED_TIER_3.get());
        basicItem(ModItems.UPGRADE_SPEED_TIER_4.get());

        basicItem(ModItems.UPGRADE_AMOUNT_TIER_1.get());
        basicItem(ModItems.UPGRADE_AMOUNT_TIER_2.get());
        basicItem(ModItems.UPGRADE_AMOUNT_TIER_3.get());
        basicItem(ModItems.UPGRADE_AMOUNT_TIER_4.get());
        basicItem(ModItems.UPGRADE_AMOUNT_TIER_5.get());
        basicItem(ModItems.UPGRADE_AMOUNT_TIER_6.get());

        basicItem(ModItems.UPGRADE_TIER_1.get());
        basicItem(ModItems.UPGRADE_TIER_2.get());
        basicItem(ModItems.UPGRADE_TIER_3.get());
        basicItem(ModItems.UPGRADE_TIER_4.get());
        basicItem(ModItems.UPGRADE_TIER_5.get());
        basicItem(ModItems.UPGRADE_TIER_6.get());

    }
}
