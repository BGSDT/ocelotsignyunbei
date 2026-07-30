package com.beigu.ocelotsignyunbei.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public class SignBlockEntity extends com.beigu.yunbeiuc.entity.CustomSignBlockEntity {

    public SignBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public @NotNull BlockEntityType<?> getType() {
        return ModBlockEntities.SIGN_BLOCK_ENTITY.get();
    }
}