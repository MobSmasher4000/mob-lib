package org.mob.mob_lib.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.item.ModItems;
import org.mob.mob_lib.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Mob_lib.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(ModTags.Items.MOB_UPGRADES)
                .add(ModItems.UPGRADE_SPEED_TIER_1.get())
                .add(ModItems.UPGRADE_SPEED_TIER_2.get())
                .add(ModItems.UPGRADE_SPEED_TIER_3.get())
                .add(ModItems.UPGRADE_SPEED_TIER_4.get())

                .add(ModItems.UPGRADE_AMOUNT_TIER_1.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_2.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_3.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_4.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_5.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_6.get())

                .add(ModItems.UPGRADE_TIER_1.get())
                .add(ModItems.UPGRADE_TIER_2.get())
                .add(ModItems.UPGRADE_TIER_3.get())
                .add(ModItems.UPGRADE_TIER_4.get())
                .add(ModItems.UPGRADE_TIER_5.get())
                .add(ModItems.UPGRADE_TIER_6.get())
        ;

        tag(ModTags.Items.MOB_UPGRADES_AMOUNT)
                .add(ModItems.UPGRADE_AMOUNT_TIER_1.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_2.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_3.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_4.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_5.get())
                .add(ModItems.UPGRADE_AMOUNT_TIER_6.get())
        ;

        tag(ModTags.Items.MOB_UPGRADES_SPEED)
                .add(ModItems.UPGRADE_SPEED_TIER_1.get())
                .add(ModItems.UPGRADE_SPEED_TIER_2.get())
                .add(ModItems.UPGRADE_SPEED_TIER_3.get())
                .add(ModItems.UPGRADE_SPEED_TIER_4.get())
        ;

    }
}
