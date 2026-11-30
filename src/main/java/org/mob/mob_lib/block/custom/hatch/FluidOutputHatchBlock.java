package org.mob.mob_lib.block.custom.hatch;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.fluids.FluidUtil;
import org.jetbrains.annotations.Nullable;
import org.mob.mob_lib.block.entity.hatch.FluidOutputHatchBlockEntity;

public class FluidOutputHatchBlock extends BaseEntityBlock {
    public static final MapCodec<FluidOutputHatchBlock> CODEC = simpleCodec(FluidOutputHatchBlock::new);

    public FluidOutputHatchBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            BlockEntity entity = level.getBlockEntity(pos);
            if (entity instanceof FluidOutputHatchBlockEntity hatch) {
                boolean didFluidInteraction = FluidUtil.interactWithFluidHandler(
                        player, player.getUsedItemHand(), hatch.getInternalTank()
                );

                if (didFluidInteraction) {
                    return InteractionResult.SUCCESS;
                }

                if (player instanceof ServerPlayer serverPlayer) {
                    serverPlayer.openMenu(hatch, pos);
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FluidOutputHatchBlockEntity(pos, state);
    }
}