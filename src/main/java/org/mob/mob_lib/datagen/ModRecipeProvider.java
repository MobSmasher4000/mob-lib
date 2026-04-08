package org.mob.mob_lib.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import org.mob.mob_lib.item.ModItems;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_BASE.get())
                .pattern(" S ")
                .pattern("SIS")
                .pattern(" S ")
                .define('S', Tags.Items.INGOTS_IRON)
                .define('I', Tags.Items.INGOTS_COPPER)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(pWriter);

//      Speed Upgrades
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_SPEED_TIER_1.get())
                .pattern("SCS")
                .pattern("CUC")
                .pattern("SCS")
                .define('S', Items.SUGAR)
                .define('U', ModItems.UPGRADE_BASE.get())
                .define('C', Items.CLOCK)
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_SPEED_TIER_2.get())
                .pattern("SDS")
                .pattern("CUC")
                .pattern("SDS")
                .define('S', Items.SUGAR)
                .define('U', ModItems.UPGRADE_SPEED_TIER_1.get())
                .define('C', Items.CLOCK)
                .define('D', Items.DIAMOND)
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_SPEED_TIER_3.get())
                .pattern("SDS")
                .pattern("CUC")
                .pattern("SDS")
                .define('S', Items.CLOCK)
                .define('U', ModItems.UPGRADE_SPEED_TIER_2.get())
                .define('C', Items.EMERALD)
                .define('D', Items.DIAMOND)
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_SPEED_TIER_4.get())
                .pattern("SDS")
                .pattern("CUC")
                .pattern("SDS")
                .define('S', Items.CLOCK)
                .define('U', ModItems.UPGRADE_SPEED_TIER_3.get())
                .define('D', Items.DIAMOND)
                .define('C', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

//      Speed-Amount Upgrade
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_1.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_1.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_2.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_2.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_3.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_3.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_4.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_4.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_5.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_5.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UPGRADE_TIER_6.get())
                .requires(ModItems.UPGRADE_AMOUNT_TIER_6.get())
                .requires(ModItems.UPGRADE_SPEED_TIER_4.get())
                .unlockedBy(getHasName(ModItems.UPGRADE_BASE.get()), has(ModItems.UPGRADE_BASE.get()))
                .save(pWriter);

//      Amount Upgrades
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_1.get(), ModItems.UPGRADE_BASE.get(), Items.IRON_BLOCK);
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_2.get(), ModItems.UPGRADE_AMOUNT_TIER_1.get(), Items.LAPIS_BLOCK);
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_3.get(), ModItems.UPGRADE_AMOUNT_TIER_2.get(), Items.GOLD_BLOCK);
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_4.get(), ModItems.UPGRADE_AMOUNT_TIER_3.get(), Items.EMERALD_BLOCK);
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_5.get(), ModItems.UPGRADE_AMOUNT_TIER_4.get(), Items.DIAMOND_BLOCK);
        amountUpgrade(pWriter, ModItems.UPGRADE_AMOUNT_TIER_6.get(), ModItems.UPGRADE_AMOUNT_TIER_5.get(), Items.NETHERITE_BLOCK);

    }

    private void amountUpgrade(Consumer<FinishedRecipe> pWriter, Item output, Item base, Item material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("MMM")
                .pattern("MBM")
                .pattern("MMM")
                .define('M', material)
                .define('B', base)
                .unlockedBy(getHasName(base), has(base))
                .save(pWriter);
    }
}