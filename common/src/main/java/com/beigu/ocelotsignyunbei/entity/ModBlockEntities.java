package com.beigu.ocelotsignyunbei.entity;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;
import com.beigu.ocelotsignyunbei.block.RoadSignBlocks;
import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.RegistryKeys;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BES =
            DeferredRegister.create(OcelotSignYunbei.MOD_ID, RegistryKeys.BLOCK_ENTITY_TYPE);

    public static final RegistrySupplier<BlockEntityType<SignBlockEntity>> SIGN_BLOCK_ENTITY =
            BES.register("sign_block_entity",
                    () -> {
                        Block[] wallSigns = WallRoadSignBlocks.ALL_WALL_ROAD_SIGNS.stream()
                                .map(RegistrySupplier::get)
                                .toArray(Block[]::new);
                        Block[] roadSigns = RoadSignBlocks.ALL_ROAD_SIGNS.stream()
                                .map(RegistrySupplier::get)
                                .toArray(Block[]::new);

                        Block[] allBlocks = new Block[wallSigns.length + roadSigns.length];
                        System.arraycopy(wallSigns, 0, allBlocks, 0, wallSigns.length);
                        System.arraycopy(roadSigns, 0, allBlocks, wallSigns.length, roadSigns.length);

                        return BlockEntityType.Builder.create(SignBlockEntity::new, allBlocks).build(null);
                    });

    public static void init() {
        BES.register();
    }
}
