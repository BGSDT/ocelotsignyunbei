package com.beigu.ocelotsignyunbei.block.custom;

import com.beigu.ocelotsignyunbei.entity.SignBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

public class WallRoadSignBlock extends com.beigu.yunbeiuc.block.custom.sign.CustomTextDisplayBlock {

    public static final VoxelShape SHAPE_N = Block.createCuboidShape(0, 0, 15, 16, 16, 18);
    public static final VoxelShape SHAPE_S = Block.createCuboidShape(0, 0, -2, 16, 16, 1);
    public static final VoxelShape SHAPE_E = Block.createCuboidShape(-2, 0, 0, 1, 16, 16);
    public static final VoxelShape SHAPE_W = Block.createCuboidShape(15, 0, 0, 18, 16, 16);

    public WallRoadSignBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(Properties.HORIZONTAL_FACING, Direction.NORTH));
    }

    @Override
    public void appendTooltip(net.minecraft.item.ItemStack stack, net.minecraft.world.BlockView world,
                              java.util.List<net.minecraft.text.Text> tooltip,
                              net.minecraft.client.item.TooltipContext options) {
        tooltip.add(Text.translatable("block.ocelotsignyunbei.wallroadsign.tooltip.1")
                .formatted(net.minecraft.util.Formatting.GRAY));
        tooltip.add(Text.translatable("block.ocelotsignyunbei.wallroadsign.tooltip.2")
                .formatted(net.minecraft.util.Formatting.GRAY));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(Properties.HORIZONTAL_FACING);
    }

    @Override
    public BlockState getStateForNeighborUpdate(
            BlockState state,
            Direction direction,
            BlockState neighborState,
            WorldAccess world,
            BlockPos pos,
            BlockPos neighborPos) {
        super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
        return state;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState().with(Properties.HORIZONTAL_FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getShapeForFacing(state.get(Properties.HORIZONTAL_FACING));
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getShapeForFacing(state.get(Properties.HORIZONTAL_FACING));
    }

    private VoxelShape getShapeForFacing(Direction facing) {
        return switch (facing) {
            case SOUTH -> SHAPE_S;
            case EAST -> SHAPE_E;
            case WEST -> SHAPE_W;
            default -> SHAPE_N;
        };
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(Properties.HORIZONTAL_FACING, rotation.rotate(state.get(Properties.HORIZONTAL_FACING)));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new SignBlockEntity(pos, state);
    }
}
