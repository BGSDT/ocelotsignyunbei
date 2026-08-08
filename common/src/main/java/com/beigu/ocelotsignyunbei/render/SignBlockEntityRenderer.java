package com.beigu.ocelotsignyunbei.render;

import com.beigu.ocelotsignyunbei.block.RoadSignBlocks;
import com.beigu.ocelotsignyunbei.block.WallRoadSignBlocks;
import com.beigu.ocelotsignyunbei.entity.SignBlockEntity;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.block.Block;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Text.Serializer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

import java.util.Objects;

public class SignBlockEntityRenderer implements BlockEntityRenderer<SignBlockEntity> {
    private final TextRenderer textRenderer;

    public SignBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
        this.textRenderer = ctx.getTextRenderer();
    }

    @Override
    public void render(SignBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        Direction facing = entity.getCachedState().get(net.minecraft.state.property.Properties.HORIZONTAL_FACING);

        matrices.push();
        matrices.translate(0.5F, 0.5F, 0.5F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing.asRotation()));

        Block currentBlock = entity.getCachedState().getBlock();

        if (RoadSignBlocks.ALL_ROAD_SIGNS.stream().anyMatch(supplier -> supplier.get() == currentBlock)) {
            matrices.translate(0, 0, 8.5F / 16F);
        } else if (WallRoadSignBlocks.ALL_WALL_ROAD_SIGNS.stream().anyMatch(supplier -> supplier.get() == currentBlock)) {
            matrices.translate(0, 0, -6.9F / 16F);
        }

        for (SignBlockEntity.TextLineData lineData : entity.getTextLines()) {
            renderTextLine(matrices, vertexConsumers, light, overlay, lineData);
        }

        matrices.pop();
    }

    private void renderTextLine(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, SignBlockEntity.TextLineData lineData) {
        if (lineData.getText().isEmpty()) return;
        String text = lineData.getText().trim();

        if (text.startsWith("-rect")) {
            String[] parts = text.split("\\s+");
            if (parts.length >= 3) {
                try {
                    float w = Float.parseFloat(parts[1]);
                    float h = Float.parseFloat(parts[2]);
                    renderRect(matrices, lineData, w, h);
                    return;
                } catch (NumberFormatException ignored) {}
            }
        }

        if (text.startsWith("-texture")) {
            String[] parts = text.split("\\s+", 2);
            if (parts.length >= 2) {
                Identifier textureId = Identifier.tryParse(parts[1]);
                if (textureId != null) {
                    renderTexture(matrices, vertexConsumers, light, overlay, lineData, textureId);
                    return;
                }
            }
        }

        if (text.startsWith("-json")) {
            String[] parts = text.split("\\s+", 2);
            if (parts.length >= 2) {
                try {
                    Text jsonText = Serializer.fromLenientJson(parts[1]);
                    if (jsonText != null) {
                        renderJsonText(matrices, vertexConsumers, light, lineData, jsonText);
                        return;
                    }
                } catch (Exception ignored) {}
            }
        }

        renderText(matrices, vertexConsumers, light, lineData);
    }

    private void renderJsonText(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, SignBlockEntity.TextLineData lineData, Text jsonText) {
        matrices.push();

        float baseScale = 0.05F * lineData.getFontSize();
        float xPos = lineData.getXOffset() / 16.0F;
        float yPos = lineData.getYOffset() / 16.0F;
        float zPos = lineData.getZOffset() / 16.0F;

        matrices.translate(xPos, yPos, zPos);
        matrices.scale(baseScale, -baseScale, baseScale);

        Text renderText = jsonText.copy();
        if (renderText.getStyle().getFont() == null) {
            renderText = renderText.copy().styled((s) -> s.withFont(new Identifier("minecraft", "uniform")));
        }

        if (lineData.isBold()) {
            renderText = renderText.copy().styled((s) -> s.withBold(true));
        }
        if (lineData.isItalic()) {
            renderText = renderText.copy().styled((s) -> s.withItalic(true));
        }
        if (lineData.isUnderline()) {
            renderText = renderText.copy().styled((s) -> s.withUnderline(true));
        }

        int textWidth = this.textRenderer.getWidth(renderText);
        int textHeight = 9;

        float renderX = switch (lineData.getAlignment().hAlign) {
            case 0 -> 0.0F;
            case 2 -> (float)(-textWidth);
            default -> (float)(-textWidth) / 2.0F;
        };
        float renderY = switch (lineData.getAlignment().vAlign) {
            case 0 -> 0.0F;
            case 2 -> (float)(-textHeight);
            default -> (float)(-textHeight) / 2.0F;
        };

        this.textRenderer.draw(renderText, renderX, renderY, lineData.getColor(), lineData.isShadow(),
                matrices.peek().getPositionMatrix(), vertexConsumers, TextRenderer.TextLayerType.NORMAL, 0, light);

        matrices.pop();
    }

    private void renderText(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, SignBlockEntity.TextLineData lineData) {
        matrices.push();

        float baseScale = 0.05F * lineData.getFontSize();
        float xPos = lineData.getXOffset() / 16.0F;
        float yPos = lineData.getYOffset() / 16.0F;
        float zPos = lineData.getZOffset() / 16.0F;

        matrices.translate(xPos, yPos, zPos);
        matrices.scale(baseScale, -baseScale, baseScale);

        Style style = Style.EMPTY
                .withBold(lineData.isBold())
                .withItalic(lineData.isItalic())
                .withUnderline(lineData.isUnderline())
                .withFont(new Identifier("minecraft", "uniform"));

        Text renderText = Text.literal(lineData.getText()).setStyle(style);
        int textWidth = this.textRenderer.getWidth(renderText);
        int textHeight = 9;

        float renderX = switch (lineData.getAlignment().hAlign) {
            case 0 -> 0.0F;
            case 2 -> (float)(-textWidth);
            default -> (float)(-textWidth) / 2.0F;
        };
        float renderY = switch (lineData.getAlignment().vAlign) {
            case 0 -> 0.0F;
            case 2 -> (float)(-textHeight);
            default -> (float)(-textHeight) / 2.0F;
        };

        this.textRenderer.draw(renderText, renderX, renderY, lineData.getColor(), lineData.isShadow(),
                matrices.peek().getPositionMatrix(), vertexConsumers, TextRenderer.TextLayerType.NORMAL, 0, light);

        matrices.pop();
    }

    private void renderRect(MatrixStack matrices, SignBlockEntity.TextLineData lineData, float width, float height) {
        matrices.push();
        float centerX = lineData.getXOffset() / 16.0F;
        float centerY = lineData.getYOffset() / 16.0F;
        float zPos = lineData.getZOffset() / 16.0F;
        float scale = lineData.getFontSize();
        float halfW = width / 16.0F / 2.0F * scale;
        float halfH = height / 16.0F / 2.0F * scale;

        float offsetX = switch (lineData.getAlignment().hAlign) {
            case 0 -> halfW;
            case 2 -> -halfW;
            default -> 0.0F;
        };
        float offsetY = switch (lineData.getAlignment().vAlign) {
            case 0 -> -halfH;
            case 2 -> halfH;
            default -> 0.0F;
        };

        matrices.translate(centerX + offsetX, centerY + offsetY, zPos);

        int color = lineData.getColor();
        int r = color >> 16 & 255;
        int g = color >> 8 & 255;
        int b = color & 255;
        int a = color >> 24 == 0 ? 255 : color >> 24 & 255;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(VertexFormat.DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
        buffer.vertex(matrix, -halfW, -halfH, 0.0F).color(r, g, b, a).next();
        buffer.vertex(matrix, halfW, -halfH, 0.0F).color(r, g, b, a).next();
        buffer.vertex(matrix, halfW, halfH, 0.0F).color(r, g, b, a).next();
        buffer.vertex(matrix, -halfW, -halfH, 0.0F).color(r, g, b, a).next();
        buffer.vertex(matrix, halfW, halfH, 0.0F).color(r, g, b, a).next();
        buffer.vertex(matrix, -halfW, halfH, 0.0F).color(r, g, b, a).next();
        BufferRenderer.drawWithGlobalProgram(buffer.end());

        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();

        matrices.pop();
    }

    private void renderTexture(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, SignBlockEntity.TextLineData lineData, Identifier textureId) {
        matrices.push();

        float xPos = lineData.getXOffset() / 16.0F;
        float yPos = lineData.getYOffset() / 16.0F;
        float zPos = lineData.getZOffset() / 16.0F;

        matrices.translate(xPos, yPos, zPos);

        float imageSize = 0.4F * lineData.getFontSize();
        float halfSize = imageSize / 2.0F;

        float offsetX = switch (lineData.getAlignment().hAlign) {
            case 0 -> halfSize;
            case 2 -> -halfSize;
            default -> 0.0F;
        };
        float offsetY = switch (lineData.getAlignment().vAlign) {
            case 0 -> -halfSize;
            case 2 -> halfSize;
            default -> 0.0F;
        };

        matrices.translate(offsetX, offsetY, 0.0F);

        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(textureId));
        Matrix4f matrix = matrices.peek().getPositionMatrix();

        consumer.vertex(matrix, -halfSize, -halfSize, 0.0F).color(255, 255, 255, 255).texture(0.0F, 1.0F).overlay(overlay).light(light).normal(0.0F, 0.0F, 1.0F).next();
        consumer.vertex(matrix, halfSize, -halfSize, 0.0F).color(255, 255, 255, 255).texture(1.0F, 1.0F).overlay(overlay).light(light).normal(0.0F, 0.0F, 1.0F).next();
        consumer.vertex(matrix, halfSize, halfSize, 0.0F).color(255, 255, 255, 255).texture(1.0F, 0.0F).overlay(overlay).light(light).normal(0.0F, 0.0F, 1.0F).next();
        consumer.vertex(matrix, -halfSize, halfSize, 0.0F).color(255, 255, 255, 255).texture(0.0F, 0.0F).overlay(overlay).light(light).normal(0.0F, 0.0F, 1.0F).next();

        matrices.pop();
    }

    @Override
    public boolean rendersOutsideBoundingBox(SignBlockEntity blockEntity) {
        return true;
    }

    @Override
    public int getRenderDistance() {
        return 256;
    }
}