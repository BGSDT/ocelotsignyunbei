package com.beigu.ocelotsignyunbei.block;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;
import com.beigu.ocelotsignyunbei.block.custom.PillarBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;

public class PillarBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(OcelotSignYunbei.MOD_ID, RegistryKeys.BLOCK);

    public static final RegistrySupplier<Block> ROAD_PILLAR_FOUR_SIDES_A = BLOCKS.register("pillar/four_sides_a", () -> new PillarBlock(PillarBlock.PillarType.FOUR_SIDES_A, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_FOUR_SIDES_A_TOP = BLOCKS.register("pillar/four_sides_a_top", () -> new PillarBlock(PillarBlock.PillarType.FOUR_SIDES_A_TOP, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_FOUR_SIDES_D = BLOCKS.register("pillar/four_sides_d", () -> new PillarBlock(PillarBlock.PillarType.FOUR_SIDES_D, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_FOUR_SIDES_D_LEFT = BLOCKS.register("pillar/four_sides_d_left", () -> new PillarBlock(PillarBlock.PillarType.FOUR_SIDES_D_LEFT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_FOUR_SIDES_D_RIGHT = BLOCKS.register("pillar/four_sides_d_right", () -> new PillarBlock(PillarBlock.PillarType.FOUR_SIDES_D_RIGHT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_THREE_SIDES_A_LEFT = BLOCKS.register("pillar/three_sides_a_left", () -> new PillarBlock(PillarBlock.PillarType.THREE_SIDES_A_LEFT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_THREE_SIDES_A_RIGHT = BLOCKS.register("pillar/three_sides_a_right", () -> new PillarBlock(PillarBlock.PillarType.THREE_SIDES_A_RIGHT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_THREE_SIDES_A_TOP_LEFT = BLOCKS.register("pillar/three_sides_a_top_left", () -> new PillarBlock(PillarBlock.PillarType.THREE_SIDES_A_TOP_LEFT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_THREE_SIDES_A_TOP_RIGHT = BLOCKS.register("pillar/three_sides_a_top_right", () -> new PillarBlock(PillarBlock.PillarType.THREE_SIDES_A_TOP_RIGHT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_HORIZONTAL_A = BLOCKS.register("pillar/horizontal_a", () -> new PillarBlock(PillarBlock.PillarType.HORIZONTAL_A, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_HORIZONTAL_D = BLOCKS.register("pillar/horizontal_d", () -> new PillarBlock(PillarBlock.PillarType.HORIZONTAL_D, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_HORIZONTAL_D_UP = BLOCKS.register("pillar/horizontal_d_up", () -> new PillarBlock(PillarBlock.PillarType.HORIZONTAL_D_UP, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_HORIZONTAL_D_DOWN = BLOCKS.register("pillar/horizontal_d_down", () -> new PillarBlock(PillarBlock.PillarType.HORIZONTAL_D_DOWN, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_A = BLOCKS.register("pillar/upright_a", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_A, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_B_LEFT = BLOCKS.register("pillar/upright_b_left", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_B_LEFT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_B_RIGHT = BLOCKS.register("pillar/upright_b_right", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_B_RIGHT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_B_DOUBLE = BLOCKS.register("pillar/upright_b_double", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_B_DOUBLE, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_C = BLOCKS.register("pillar/upright_c", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_C, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_C_HALF = BLOCKS.register("pillar/upright_c_half", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_C_HALF, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_C_INCLINED_LEFT = BLOCKS.register("pillar/upright_c_inclined_left", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_C_INCLINED_LEFT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));
    public static final RegistrySupplier<Block> ROAD_PILLAR_UPRIGHT_C_INCLINED_RIGHT = BLOCKS.register("pillar/upright_c_inclined_right", () -> new PillarBlock(PillarBlock.PillarType.UPRIGHT_C_INCLINED_RIGHT, AbstractBlock.Settings.create().strength(0.2f,0.2f).nonOpaque()));

    public static void init() {
        BLOCKS.register();
    }
}