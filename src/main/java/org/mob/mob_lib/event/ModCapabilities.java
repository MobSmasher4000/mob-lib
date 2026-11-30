package org.mob.mob_lib.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.block.entity.ModBlockEntities;

@EventBusSubscriber(modid = Mob_lib.MOD_ID)
public class ModCapabilities {

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.ENERGY_INPUT_HATCH_BE.get(),
                (be, side) -> be.getEnergyCapability(side)
        );

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.FLUID_INPUT_HATCH_BE.get(),
                (be, side) -> be.getFluidCapability(side)
        );

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.FLUID_OUTPUT_HATCH_BE.get(),
                (be, side) -> be.getFluidCapability(side)
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.ITEM_INPUT_HATCH_BE.get(),
                (be, side) -> be.getItemCapability(side)
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.ITEM_OUTPUT_HATCH_BE.get(),
                (be, side) -> be.getItemCapability(side)
        );
    }
}