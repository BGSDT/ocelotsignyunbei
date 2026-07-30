package com.beigu.ocelotsignyunbei.block;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;
import com.beigu.ocelotsignyunbei.block.custom.RoadSignBlock;
import com.beigu.ocelotsignyunbei.block.custom.WallRoadSignBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKeys;

import java.util.ArrayList;
import java.util.List;

public class RoadSignBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(OcelotSignYunbei.MOD_ID, RegistryKeys.BLOCK);

    public static final List<RegistrySupplier<Block>> ALL_ROAD_SIGNS = new ArrayList<>();

    private static RegistrySupplier<Block> registerRoadSign(String name, Block.Settings settings, List<RegistrySupplier<Block>> categoryList) {
        RegistrySupplier<Block> block = BLOCKS.register(name, () -> new RoadSignBlock(settings));
        categoryList.add(block);
        return block;
    }

    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/blue/left_top", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_TOP = registerRoadSign("roadsign/blue/top", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/blue/right_top", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_LEFT = registerRoadSign("roadsign/blue/left", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/blue/middle", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/blue/right", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/blue/left_bottom", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/blue/bottom", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/blue/right_bottom", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/blue/horizontal_left", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/blue/horizontal_middle", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/blue/horizontal_right", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/blue/vertical_top", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/blue/vertical_middle", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/blue/vertical_bottom", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/blue/small_a", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BLUE_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/blue/small_b", AbstractBlock.Settings.copy(Blocks.BLUE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);


    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/green/left_top", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_TOP = registerRoadSign("roadsign/green/top", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/green/right_top", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_LEFT = registerRoadSign("roadsign/green/left", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/green/middle", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/green/right", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/green/left_bottom", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/green/bottom", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/green/right_bottom", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/green/horizontal_left", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/green/horizontal_middle", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/green/horizontal_right", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/green/vertical_top", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/green/vertical_middle", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/green/vertical_bottom", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/green/small_a", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> GREEN_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/green/small_b", AbstractBlock.Settings.copy(Blocks.GREEN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);

    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/yellow/left_top", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_TOP = registerRoadSign("roadsign/yellow/top", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/yellow/right_top", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_LEFT = registerRoadSign("roadsign/yellow/left", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/yellow/middle", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/yellow/right", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/yellow/left_bottom", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/yellow/bottom", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/yellow/right_bottom", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/yellow/horizontal_left", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/yellow/horizontal_middle", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/yellow/horizontal_right", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/yellow/vertical_top", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/yellow/vertical_middle", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/yellow/vertical_bottom", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/yellow/small_a", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> YELLOW_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/yellow/small_b", AbstractBlock.Settings.copy(Blocks.YELLOW_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);

    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/white/left_top", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_TOP = registerRoadSign("roadsign/white/top", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/white/right_top", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_LEFT = registerRoadSign("roadsign/white/left", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/white/middle", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/white/right", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/white/left_bottom", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/white/bottom", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/white/right_bottom", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/white/horizontal_left", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/white/horizontal_middle", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/white/horizontal_right", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/white/vertical_top", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/white/vertical_middle", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/white/vertical_bottom", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/white/small_a", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> WHITE_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/white/small_b", AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);

    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/brown/left_top", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_TOP = registerRoadSign("roadsign/brown/top", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/brown/right_top", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_LEFT = registerRoadSign("roadsign/brown/left", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/brown/middle", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/brown/right", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/brown/left_bottom", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/brown/bottom", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/brown/right_bottom", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/brown/horizontal_left", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/brown/horizontal_middle", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/brown/horizontal_right", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/brown/vertical_top", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/brown/vertical_middle", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/brown/vertical_bottom", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/brown/small_a", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> BROWN_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/brown/small_b", AbstractBlock.Settings.copy(Blocks.BROWN_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);

    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_LEFT_TOP = registerRoadSign("roadsign/orange/left_top", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_TOP = registerRoadSign("roadsign/orange/top", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_RIGHT_TOP = registerRoadSign("roadsign/orange/right_top", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_LEFT = registerRoadSign("roadsign/orange/left", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_MIDDLE = registerRoadSign("roadsign/orange/middle", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_RIGHT = registerRoadSign("roadsign/orange/right", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_LEFT_BOTTOM = registerRoadSign("roadsign/orange/left_bottom", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_BOTTOM = registerRoadSign("roadsign/orange/bottom", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_RIGHT_BOTTOM = registerRoadSign("roadsign/orange/right_bottom", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_HORIZONTAL_LEFT = registerRoadSign("roadsign/orange/horizontal_left", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_HORIZONTAL_MIDDLE = registerRoadSign("roadsign/orange/horizontal_middle", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_HORIZONTAL_RIGHT = registerRoadSign("roadsign/orange/horizontal_right", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_VERTICAL_TOP = registerRoadSign("roadsign/orange/vertical_top", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_VERTICAL_MIDDLE = registerRoadSign("roadsign/orange/vertical_middle", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_VERTICAL_BOTTOM = registerRoadSign("roadsign/orange/vertical_bottom", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_SMALL_A = registerRoadSign("roadsign/orange/small_a", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);
    public static final RegistrySupplier<Block> ORANGE_ROAD_SIGN_SMALL_B = registerRoadSign("roadsign/orange/small_b", AbstractBlock.Settings.copy(Blocks.ORANGE_CONCRETE).strength(0.2f,0.2f).nonOpaque(), ALL_ROAD_SIGNS);

    public static void init() {
        BLOCKS.register();
    }
}