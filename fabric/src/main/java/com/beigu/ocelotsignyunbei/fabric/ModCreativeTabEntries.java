package com.beigu.ocelotsignyunbei.fabric;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;
import com.beigu.ocelotsignyunbei.item.ModItems;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModCreativeTabEntries {

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(
                RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(OcelotSignYunbei.MOD_ID, "wall_road_signs"))
        ).register(entries -> {
            for (var supplier : ModItems.ALL_WALL_ROAD_SIGNS) {
                entries.add(new ItemStack(supplier.get()));
            }
        });

        ItemGroupEvents.modifyEntriesEvent(
                RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(OcelotSignYunbei.MOD_ID, "road_signs"))
        ).register(entries -> {
            for (var supplier : ModItems.ALL_ROAD_SIGNS) {
                entries.add(new ItemStack(supplier.get()));
            }
        });

        ItemGroupEvents.modifyEntriesEvent(
                RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(OcelotSignYunbei.MOD_ID, "pillars"))
        ).register(entries -> {
            for (var supplier : ModItems.ALL_PILLARS) {
                entries.add(new ItemStack(supplier.get()));
            }
            entries.add(com.beigu.yunbeiuc.item.ModItems.TEXT_COPY_WAND.get());
        });
    }
}
