package org.mob.mob_lib.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.mob.mob_lib.Mob_lib;
import org.mob.mob_lib.item.custom.UpgradeItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Mob_lib.MOD_ID);

    // Upgrades
    public static final RegistryObject<Item> UPGRADE_BASE = ITEMS.register("upgrade_base",
            ()-> new Item(new Item.Properties().stacksTo(16)));

    //    Speed upgrades
    public static final RegistryObject<Item> UPGRADE_SPEED_TIER_1 = ITEMS.register("upgrade_speed_tier_1",
            ()-> new UpgradeItem(new Item.Properties(), 80,1));

    public static final RegistryObject<Item> UPGRADE_SPEED_TIER_2 = ITEMS.register("upgrade_speed_tier_2",
            ()-> new UpgradeItem(new Item.Properties(), 60,1));

    public static final RegistryObject<Item> UPGRADE_SPEED_TIER_3 = ITEMS.register("upgrade_speed_tier_3",
            ()-> new UpgradeItem(new Item.Properties(), 40,1));

    public static final RegistryObject<Item> UPGRADE_SPEED_TIER_4 = ITEMS.register("upgrade_speed_tier_4",
            ()-> new UpgradeItem(new Item.Properties(), 20,1));


    //    Amount upgrades
    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_1 = ITEMS.register("upgrade_amount_tier_1",
            ()-> new UpgradeItem(new Item.Properties(),100, 2));

    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_2 = ITEMS.register("upgrade_amount_tier_2",
            ()-> new UpgradeItem(new Item.Properties(), 100, 4));

    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_3 = ITEMS.register("upgrade_amount_tier_3",
            ()-> new UpgradeItem(new Item.Properties(), 100, 8));

    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_4 = ITEMS.register("upgrade_amount_tier_4",
            ()-> new UpgradeItem(new Item.Properties(), 100, 16));

    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_5 = ITEMS.register("upgrade_amount_tier_5",
            ()-> new UpgradeItem(new Item.Properties(), 100, 32));

    public static final RegistryObject<Item> UPGRADE_AMOUNT_TIER_6 = ITEMS.register("upgrade_amount_tier_6",
            ()-> new UpgradeItem(new Item.Properties(), 100, 64));

    //    speed-amount upgrades
    public static final RegistryObject<Item> UPGRADE_TIER_1 = ITEMS.register("upgrade_tier_1",
            ()->new UpgradeItem(new Item.Properties(), 20, 2));

    public static final RegistryObject<Item> UPGRADE_TIER_2 = ITEMS.register("upgrade_tier_2",
            ()->new UpgradeItem(new Item.Properties(), 20, 4));

    public static final RegistryObject<Item> UPGRADE_TIER_3 = ITEMS.register("upgrade_tier_3",
            ()->new UpgradeItem(new Item.Properties(), 20, 8));

    public static final RegistryObject<Item> UPGRADE_TIER_4 = ITEMS.register("upgrade_tier_4",
            ()->new UpgradeItem(new Item.Properties(), 20, 16));

    public static final RegistryObject<Item> UPGRADE_TIER_5 = ITEMS.register("upgrade_tier_5",
            ()->new UpgradeItem(new Item.Properties(), 20, 32));

    public static final RegistryObject<Item> UPGRADE_TIER_6 = ITEMS.register("upgrade_tier_6",
            ()->new UpgradeItem(new Item.Properties(), 20, 64));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
