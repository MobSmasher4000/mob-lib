package org.mob.mob_lib.screen.menu;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import org.mob.mob_lib.block.ModBlocks;
import org.mob.mob_lib.block.entity.hatch.FluidOutputHatchBlockEntity;
import org.mob.mob_lib.screen.ModMenuTypes;

public class FluidOutputHatchMenu extends AbstractContainerMenu {
    public final FluidOutputHatchBlockEntity blockEntity;
    private final Level level;

    public FluidOutputHatchMenu(int containerId, Inventory inv, RegistryFriendlyByteBuf extraData) {
        this(containerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    public FluidOutputHatchMenu(int containerId, Inventory inv, BlockEntity entity) {
        super(ModMenuTypes.FLUID_OUTPUT_HATCH_MENU.get(), containerId);

        this.blockEntity = (FluidOutputHatchBlockEntity) entity;
        this.level = inv.player.level();

        addPlayerInventory(inv);
        addPlayerHotbar(inv);
    }

    public FluidStack getFluid() {
        return this.blockEntity.getInternalTank().getFluid();
    }

    public int getCapacity() {
        return this.blockEntity.getInternalTank().getCapacity();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                player, ModBlocks.FLUID_OUTPUT_HATCH.get());
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }
}