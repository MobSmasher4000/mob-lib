package org.mob.mob_lib.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.item.ModItems;
import org.mob.mob_lib.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_,
                               CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, Mob_lib.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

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
        .add(ModItems.UPGRADE_TIER_6.get());

        tag(ModTags.Items.MOB_UPGRADES_SPEED)
        .add(ModItems.UPGRADE_SPEED_TIER_1.get())
        .add(ModItems.UPGRADE_SPEED_TIER_2.get())
        .add(ModItems.UPGRADE_SPEED_TIER_3.get())
        .add(ModItems.UPGRADE_SPEED_TIER_4.get());

        tag(ModTags.Items.MOB_UPGRADES_AMOUNT)
        .add(ModItems.UPGRADE_AMOUNT_TIER_1.get())
        .add(ModItems.UPGRADE_AMOUNT_TIER_2.get())
        .add(ModItems.UPGRADE_AMOUNT_TIER_3.get())
        .add(ModItems.UPGRADE_AMOUNT_TIER_4.get())
        .add(ModItems.UPGRADE_AMOUNT_TIER_5.get())
        .add(ModItems.UPGRADE_AMOUNT_TIER_6.get());

    }
}