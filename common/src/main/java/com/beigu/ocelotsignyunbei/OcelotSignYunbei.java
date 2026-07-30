package com.beigu.ocelotsignyunbei;

import com.beigu.ocelotsignyunbei.block.PillarBlocks;
import com.beigu.ocelotsignyunbei.block.RoadSignBlocks;
import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.ModBlockEntities;
import com.beigu.ocelotsignyunbei.item.ModItemGroups;
import com.beigu.ocelotsignyunbei.item.ModItems;

public final class OcelotSignYunbei {
    public static final String MOD_ID = "ocelotsignyunbei";

    public static void init() {
        // Write common init code here.
        WallRoadSignBlocks.init();
        RoadSignBlocks.init();
        PillarBlocks.init();
        ModItems.init();
        ModItemGroups.init();
        ModBlockEntities.init();
    }
}
