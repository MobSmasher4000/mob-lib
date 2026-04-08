package org.mob.mob_lib.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class UpgradeItem extends Item {

    private final int speed;
    private final int amount;

    public UpgradeItem(Properties properties, int speed, int amount) {
        super(properties.stacksTo(16));
        this.speed = speed;
        this.amount = amount;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

        if (amount!=1){
            tooltipComponents.add(Component.literal("Per Cycle Processed : " + amount + " items"));
        }
        tooltipComponents.add(Component.literal("Speed : " + speed + " ticks"));
        tooltipComponents.add(Component.literal("Speed : " + (speed / 20) + " sec"));

        super.appendHoverText(stack, level, tooltipComponents, tooltipFlag);
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getAmount() {
        return this.amount;
    }
}