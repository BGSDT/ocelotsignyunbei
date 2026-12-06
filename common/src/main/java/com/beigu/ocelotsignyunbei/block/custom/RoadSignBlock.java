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

public class RoadSignBlock extends com.beigu.yunbeiuc.block.custom.sign.CustomTextDisplayBlock {

    public static final VoxelShape SHAPE_N = Block.createCuboidShape(0, 0, 0, 16, 16, 3);
    public static final VoxelShape SHAPE_S = Block.createCuboidShape(0, 0, 13, 16, 16, 16);
    public static final VoxelShape SHAPE_E = Block.createCuboidShape(13, 0, 0, 16, 16, 16);
    public static final VoxelShape SHAPE_W = Block.createCuboidShape(0, 0, 0, 3, 16, 16);

    public RoadSignBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(Properties.HORIZONTAL_FACING, Direction.NORTH));
    }

    @Override
    public void appendTooltip(net.minecraft.item.ItemStack stack, BlockView world,
                              java.util.List<Text> tooltip,
                              net.minecraft.client.item.TooltipContext options) {
        tooltip.add(Text.translatable("block.ocelotsignyunbei.roadsign.tooltip.1")
                .formatted(net.minecraft.util.Formatting.GRAY));
        tooltip.add(Text.translatable("block.ocelotsignyunbei.roadsign.tooltip.2")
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
