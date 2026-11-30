package org.mob.mob_lib;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.mob_lib.block.ModBlocks;
import org.mob.mob_lib.item.ModItems;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Mob_lib.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LIB_TAB = CREATIVE_MODE_TABS.register("lib_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.UPGRADE_BASE.get()))
                    .title(Component.translatable("creativetab.mob_lib"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.UPGRADE_BASE.get());

                        pOutput.accept(ModItems.UPGRADE_SPEED_TIER_1.get());
                        pOutput.accept(ModItems.UPGRADE_SPEED_TIER_2.get());
                        pOutput.accept(ModItems.UPGRADE_SPEED_TIER_3.get());
                        pOutput.accept(ModItems.UPGRADE_SPEED_TIER_4.get());

                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_1.get());
                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_2.get());
                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_3.get());
                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_4.get());
                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_5.get());
                        pOutput.accept(ModItems.UPGRADE_AMOUNT_TIER_6.get());

                        pOutput.accept(ModItems.UPGRADE_TIER_1.get());
                        pOutput.accept(ModItems.UPGRADE_TIER_2.get());
                        pOutput.accept(ModItems.UPGRADE_TIER_3.get());
                        pOutput.accept(ModItems.UPGRADE_TIER_4.get());
                        pOutput.accept(ModItems.UPGRADE_TIER_5.get());
                        pOutput.accept(ModItems.UPGRADE_TIER_6.get());

                        pOutput.accept(ModBlocks.ITEM_INPUT_HATCH.get());
                        pOutput.accept(ModBlocks.ITEM_OUTPUT_HATCH.get());
                        pOutput.accept(ModBlocks.FLUID_INPUT_HATCH.get());
                        pOutput.accept(ModBlocks.FLUID_OUTPUT_HATCH.get());
                        pOutput.accept(ModBlocks.ENERGY_INPUT_HATCH.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
