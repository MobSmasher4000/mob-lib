package org.mob.mob_lib.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.screen.ModMenuTypes;
import org.mob.mob_lib.screen.screen.*;

@EventBusSubscriber(modid = Mob_lib.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.FLUID_INPUT_HATCH_MENU.get(), FluidInputHatchScreen::new);
        event.register(ModMenuTypes.FLUID_OUTPUT_HATCH_MENU.get(), FluidOutputHatchScreen::new);
        event.register(ModMenuTypes.ITEM_INPUT_HATCH_MENU.get(), ItemInputHatchScreen::new);
        event.register(ModMenuTypes.ITEM_OUTPUT_HATCH_MENU.get(), ItemOutputHatchScreen::new);
    }
}