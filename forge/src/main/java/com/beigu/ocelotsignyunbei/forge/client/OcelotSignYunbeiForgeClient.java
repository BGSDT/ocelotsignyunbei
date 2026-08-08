package com.beigu.ocelotsignyunbei.forge.client;

import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.ModBlockEntities;
import com.beigu.ocelotsignyunbei.render.SignBlockEntityRenderer;
import com.beigu.ocelotsignyunbei.screen.PatternAndFontBlankScreen;
import com.beigu.ocelotsignyunbei.screen.PatternAndFontOverlay;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderLayer;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;

public final class OcelotSignYunbeiForgeClient {
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            RenderLayer cutout = RenderLayer.getCutoutMipped();

            WallRoadSignBlocks.BLOCKS.forEach(blockRegistrySupplier -> {
                RenderTypeRegistry.register(cutout, blockRegistrySupplier.get());
            });

            BlockEntityRendererRegistry.register(ModBlockEntities.SIGN_BLOCK_ENTITY.get(), SignBlockEntityRenderer::new);

            registerOverlayScreenEvents();
        });
    }

    private static void registerOverlayScreenEvents() {
        MinecraftForge.EVENT_BUS.register(OcelotSignYunbeiForgeClient.class);
    }

    @SubscribeEvent
    public static void onScreenRenderPost(ScreenEvent.Render.Post event) {
        if (PatternAndFontOverlay.isVisible) {
            Screen screen = event.getScreen();
            screen.setFocused(null);
            PatternAndFontOverlay.render(event.getGuiGraphics(), event.getMouseX(), event.getMouseY());
        }
    }

    @SubscribeEvent
    public static void onMouseButtonPressed(ScreenEvent.MouseButtonPressed.Pre event) {
        if (PatternAndFontOverlay.isVisible) {
            Screen screen = event.getScreen();
            if (PatternAndFontOverlay.mouseClicked(event.getMouseX(), event.getMouseY(), event.getButton())) {
                screen.setDragging(true);
            }

            if (!PatternAndFontOverlay.isVisible && screen instanceof PatternAndFontBlankScreen) {
                screen.close();
            }
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onMouseButtonReleased(ScreenEvent.MouseButtonReleased.Pre event) {
        if (PatternAndFontOverlay.isVisible) {
            Screen screen = event.getScreen();
            PatternAndFontOverlay.mouseReleased(event.getMouseX(), event.getMouseY(), event.getButton());
            screen.setDragging(false);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onMouseScrolled(ScreenEvent.MouseScrolled.Pre event) {
        if (PatternAndFontOverlay.isVisible) {
            PatternAndFontOverlay.mouseScrolled(event.getMouseX(), event.getMouseY(), event.getScrollDelta());
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onKeyPressed(ScreenEvent.KeyPressed.Pre event) {
        if (PatternAndFontOverlay.isVisible) {
            Screen screen = event.getScreen();
            if (event.getKeyCode() == GLFW.GLFW_KEY_ESCAPE) {
                PatternAndFontOverlay.isVisible = false;
                if (screen instanceof PatternAndFontBlankScreen) {
                    screen.close();
                }
            }
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onKeyReleased(ScreenEvent.KeyReleased.Pre event) {
        if (PatternAndFontOverlay.isVisible) {
            event.setCanceled(true);
        }
    }
}
