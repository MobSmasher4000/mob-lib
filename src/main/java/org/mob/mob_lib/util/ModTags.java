package org.mob.mob_lib.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import static org.mob.mob_lib.Mob_lib.resourceLocation;

public class ModTags {
    public static class Blocks{

        public static TagKey<Block> createTag(String name){
            return BlockTags.create(resourceLocation(name));
        }
    }

    public static class Items{

        public static final TagKey<Item> MOB_UPGRADES = createTag("mob_upgrade");
        public static final TagKey<Item> MOB_UPGRADES_SPEED = createTag("mob_upgrade_speed");
        public static final TagKey<Item> MOB_UPGRADES_AMOUNT = createTag("mob_upgrade_amount");

        public static TagKey<Item> createTag(String name){
            return ItemTags.create(resourceLocation(name));
        }

    }

}
