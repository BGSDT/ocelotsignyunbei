package com.beigu.ocelotsignyunbei.forge.client;

import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.ModBlockEntities;
import com.beigu.ocelotsignyunbei.render.SignBlockEntityRenderer;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class OcelotSignYunbeiForgeClient {
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            RenderLayer cutout = RenderLayer.getCutoutMipped();

            WallRoadSignBlocks.BLOCKS.forEach(blockRegistrySupplier -> {
                RenderTypeRegistry.register(cutout, blockRegistrySupplier.get());
            });

            BlockEntityRendererRegistry.register(ModBlockEntities.SIGN_BLOCK_ENTITY.get(), SignBlockEntityRenderer::new);        });
    }
}
