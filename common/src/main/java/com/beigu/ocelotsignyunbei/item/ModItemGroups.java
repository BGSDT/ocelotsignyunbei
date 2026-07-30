package com.beigu.ocelotsignyunbei.item;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;

public class ModItemGroups {
    public static final DeferredRegister<ItemGroup> TABS =
            DeferredRegister.create(OcelotSignYunbei.MOD_ID, RegistryKeys.ITEM_GROUP);

    public static final RegistrySupplier<ItemGroup> OCELOTSIGNYUNBEI_WALL_ROAD_SIGNS = TABS.register("wall_road_signs",
            () -> CreativeTabRegistry.create(
                    Text.translatable("itemGroup.ocelotsignyunbei.wall_road_signs"),
                    () -> new ItemStack(ModItems.WALL_ROAD_SIGNS_ICON.get())
            ));

    public static final RegistrySupplier<ItemGroup> OCELOTSIGNYUNBEI_ROAD_SIGNS = TABS.register("road_signs",
            () -> CreativeTabRegistry.create(
                    Text.translatable("itemGroup.ocelotsignyunbei.road_signs"),
                    () -> new ItemStack(ModItems.ROAD_SIGNS_ICON.get())
            ));

    public static final RegistrySupplier<ItemGroup> OCELOTSIGNYUNBEI_PILLARS = TABS.register("pillars",
            () -> CreativeTabRegistry.create(
                    Text.translatable("itemGroup.ocelotsignyunbei.pillars"),
                    () -> new ItemStack(ModItems.PILLARS_ICON.get())
            ));

    public static void init() {
        TABS.register();
    }
}
