package com.beigu.ocelotsignyunbei.forge;

import com.beigu.ocelotsignyunbei.forge.client.OcelotSignYunbeiForgeClient;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import com.beigu.ocelotsignyunbei.OcelotSignYunbei;

@Mod(OcelotSignYunbei.MOD_ID)
public final class OcelotSignYunbeiForge {
    @SuppressWarnings("removal")
    public OcelotSignYunbeiForge() {
        // Submit our event bus to let Architectury API register our content on the right time.
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        EventBuses.registerModEventBus(OcelotSignYunbei.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());

        // Run our common setup.
        OcelotSignYunbei.init();

        modEventBus.register(ModCreativeTabEntries.class);

        modEventBus.addListener(OcelotSignYunbeiForgeClient::onClientSetup);
    }
}
