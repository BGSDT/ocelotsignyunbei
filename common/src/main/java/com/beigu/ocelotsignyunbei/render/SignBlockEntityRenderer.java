package com.beigu.ocelotsignyunbei.render;

import com.beigu.ocelotsignyunbei.block.RoadSignBlocks;
import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.SignBlockEntity;
import com.beigu.yunbeiuc.block.custom.sign.CustomSignTypeBlock;
import com.beigu.yunbeiuc.render.AbstractTextDisplayEntityRenderer;
import net.minecraft.block.Block;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

public class SignBlockEntityRenderer extends AbstractTextDisplayEntityRenderer<SignBlockEntity> {

    public SignBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Override
    protected void applyTransforms(MatrixStack matrices, SignBlockEntity entity) {
        Direction facing = entity.getCachedState().get(net.minecraft.state.property.Properties.HORIZONTAL_FACING);
        matrices.translate(0.5, 0.5, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing.asRotation()));
    }

    @Override
    protected float getZOffset(SignBlockEntity entity) {
        Block currentBlock = entity.getCachedState().getBlock();

        if (RoadSignBlocks.ALL_ROAD_SIGNS.stream().anyMatch(supplier -> supplier.get() == currentBlock)) {
            return 8.5F / 16F;
        }
        if (WallRoadSignBlocks.ALL_WALL_ROAD_SIGNS.stream().anyMatch(supplier -> supplier.get() == currentBlock)) {
            return -6.9F / 16F;
        }
        return 0;
    }
}