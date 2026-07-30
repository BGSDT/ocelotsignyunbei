package com.beigu.ocelotsignyunbei.fabric.client;

import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.ModBlockEntities;
import com.beigu.ocelotsignyunbei.render.SignBlockEntityRenderer;
import com.beigu.ocelotsignyunbei.screen.PatternAndFontBlankScreen;
import com.beigu.ocelotsignyunbei.screen.PatternAndFontOverlay;
import com.beigu.ocelotsignyunbei.screen.PatternRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import org.lwjgl.glfw.GLFW;

public final class OcelotSignYunbeiFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
        WallRoadSignBlocks.BLOCKS.forEach(blockRegistrySupplier -> {
            BlockRenderLayerMap.INSTANCE.putBlock(blockRegistrySupplier.get(), RenderLayer.getCutout());
        });

        BlockEntityRendererFactories.register(ModBlockEntities.SIGN_BLOCK_ENTITY.get(), SignBlockEntityRenderer::new);
        PatternRegistry.registerReloadListener();

        registerOverlayScreenEvents();
    }

    private void registerOverlayScreenEvents() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            ScreenEvents.afterRender(screen).register((screen1, context, mouseX, mouseY, tickDelta) -> {
                if (PatternAndFontOverlay.isVisible) {
                    screen1.setFocused(null);
                    PatternAndFontOverlay.render(context, mouseX, mouseY);
                }
            });

            ScreenMouseEvents.allowMouseClick(screen).register((screen1, mouseX, mouseY, button) -> {
                if (PatternAndFontOverlay.isVisible) {
                    if (PatternAndFontOverlay.mouseClicked(mouseX, mouseY, button)) {
                        screen1.setDragging(true);
                    }

                    if (!PatternAndFontOverlay.isVisible && screen1 instanceof PatternAndFontBlankScreen) {
                        screen1.close();
                    }
                    return false;
                }
                return true;
            });

            ScreenMouseEvents.allowMouseRelease(screen).register((screen1, mouseX, mouseY, button) -> {
                if (PatternAndFontOverlay.isVisible) {
                    PatternAndFontOverlay.mouseReleased(mouseX, mouseY, button);
                    screen1.setDragging(false);
                    return false;
                }
                return true;
            });

            ScreenMouseEvents.allowMouseScroll(screen).register((screen1, mouseX, mouseY, horizontalAmount, verticalAmount) -> {
                if (PatternAndFontOverlay.isVisible) {
                    PatternAndFontOverlay.mouseScrolled(mouseX, mouseY, verticalAmount);
                    return false;
                }
                return true;
            });

            ScreenKeyboardEvents.allowKeyPress(screen).register((screen1, key, scancode, modifiers) -> {
                if (PatternAndFontOverlay.isVisible) {
                    if (key == GLFW.GLFW_KEY_ESCAPE) {
                        PatternAndFontOverlay.isVisible = false;
                        if (screen1 instanceof PatternAndFontBlankScreen) {
                            screen1.close();
                        }
                    }
                    return false;
                }
                return true;
            });

            ScreenKeyboardEvents.allowKeyRelease(screen).register((screen1, key, scancode, modifiers) -> {
                return !PatternAndFontOverlay.isVisible;
            });
        });
    }
}
