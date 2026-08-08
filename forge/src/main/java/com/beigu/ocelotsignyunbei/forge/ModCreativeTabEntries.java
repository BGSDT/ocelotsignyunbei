package com.beigu.ocelotsignyunbei.forge;

import com.beigu.ocelotsignyunbei.item.ModItemGroups;
import com.beigu.ocelotsignyunbei.item.ModItems;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ModCreativeTabEntries {

    @SubscribeEvent
    public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ItemGroup tab = event.getTab();

        if (tab == ModItemGroups.OCELOTSIGNYUNBEI_WALL_ROAD_SIGNS.get()) {
            for (var supplier : ModItems.ALL_WALL_ROAD_SIGNS) {
                event.accept(supplier);
            }
        }else if (tab == ModItemGroups.OCELOTSIGNYUNBEI_ROAD_SIGNS.get()) {
            for (var supplier : ModItems.ALL_ROAD_SIGNS) {
                event.accept(supplier);
            }
        } else if (tab == ModItemGroups.OCELOTSIGNYUNBEI_PILLARS.get()) {
            for (var supplier : ModItems.ALL_PILLARS) {
                event.accept(supplier);
            }
            event.accept(com.beigu.yunbeiuc.item.ModItems.TEXT_COPY_WAND);
        }
    }
}
