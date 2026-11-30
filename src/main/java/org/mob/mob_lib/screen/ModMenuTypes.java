package org.mob.mob_lib.screen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.screen.menu.*;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, Mob_lib.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<ItemInputHatchMenu>> ITEM_INPUT_HATCH_MENU =
            registerMenuType("item_input_hatch_menu", ItemInputHatchMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<FluidInputHatchMenu>> FLUID_INPUT_HATCH_MENU =
            registerMenuType("fluid_input_hatch_menu", FluidInputHatchMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<ItemOutputHatchMenu>> ITEM_OUTPUT_HATCH_MENU =
            registerMenuType("item_output_hatch_menu", ItemOutputHatchMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<FluidOutputHatchMenu>> FLUID_OUTPUT_HATCH_MENU =
            registerMenuType("fluid_output_hatch_menu", FluidOutputHatchMenu::new);

    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(
            String name, IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}