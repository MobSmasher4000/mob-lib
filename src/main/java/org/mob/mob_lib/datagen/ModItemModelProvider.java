package org.mob.mob_lib.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Mob_lib.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.UPGRADE_BASE);

        simpleItem(ModItems.UPGRADE_SPEED_TIER_1);
        simpleItem(ModItems.UPGRADE_SPEED_TIER_2);
        simpleItem(ModItems.UPGRADE_SPEED_TIER_3);
        simpleItem(ModItems.UPGRADE_SPEED_TIER_4);

        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_1);
        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_2);
        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_3);
        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_4);
        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_5);
        simpleItem(ModItems.UPGRADE_AMOUNT_TIER_6);

        simpleItem(ModItems.UPGRADE_TIER_1);
        simpleItem(ModItems.UPGRADE_TIER_2);
        simpleItem(ModItems.UPGRADE_TIER_3);
        simpleItem(ModItems.UPGRADE_TIER_4);
        simpleItem(ModItems.UPGRADE_TIER_5);
        simpleItem(ModItems.UPGRADE_TIER_6);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Mob_lib.MOD_ID,"item/" + item.getId().getPath()));
    }
}