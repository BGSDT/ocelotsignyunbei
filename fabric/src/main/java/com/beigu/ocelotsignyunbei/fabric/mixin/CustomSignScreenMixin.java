package com.beigu.ocelotsignyunbei.fabric.mixin;

import com.beigu.ocelotsignyunbei.screen.PatternAndFontOverlay;
import com.beigu.yunbeiuc.screen.CustomSignScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CustomSignScreen.class)
public abstract class CustomSignScreenMixin extends Screen {

    @Unique
    private ButtonWidget ocelotsign$advancedButton;

    @Unique
    private boolean ocelotsign$buttonAdded = false;

    protected CustomSignScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void onInit(CallbackInfo ci) {
        // 只在第一次初始化时创建按钮
        if (ocelotsign$advancedButton == null) {
            ocelotsign$advancedButton = ButtonWidget.builder(
                    Text.literal("🐱"),
                    button -> {
                        PatternAndFontOverlay.isVisible = true;
                        // 强制互斥：避免与上一次选中的颜色拾取器/调色板叠加高亮
                        PatternAndFontOverlay.selectSidebarTop(PatternAndFontOverlay.SIDEBAR_TOP_DOCS);
                    }
            ).dimensions(0, 0, 20, 20).build();
        }

        // 计算按钮位置
        // 根据 CustomSignScreen 的布局常量计算
        int screenWidth = this.width;
        int screenHeight = this.height;

        // PANEL_BOTTOM_HEIGHT_RATIO = 5
        int panelBottomHeight = screenHeight / 5;
        int panelBottomY = screenHeight - panelBottomHeight;

        // 计算按钮应该放置的位置（在清除格式按钮后面）
        // 根据 addBottomWidgets 的逻辑：
        // panelBottomX = 0, 从 panelBottomX + 5 开始
        // 11个按钮：x, y, z, fontSize, color, bold, italic, underline, shadow, hAlign(60宽), vAlign(60宽), clearFormat
        int cx = 5;
        cx += 20 + 5; // xButton
        cx += 20 + 5; // yButton
        cx += 20 + 5; // zButton
        cx += 20 + 5; // fontSizeButton
        cx += 20 + 5; // colorButton
        cx += 20 + 5; // boldButton
        cx += 20 + 5; // italicButton
        cx += 20 + 5; // underlineButton
        cx += 20 + 5; // shadowButton
        cx += 60 + 5; // hAlignButton (BTN_SIZE + 40)
        cx += 60 + 5; // vAlignButton (BTN_SIZE + 40)
        cx += 20 + 5; // clearFormatButton

        int lh = (panelBottomHeight - 10) / 2;
        int y2 = panelBottomY + 5 + lh;

        ocelotsign$advancedButton.setPosition(cx, y2);

        // 添加按钮（避免重复添加）
        if (!ocelotsign$buttonAdded) {
            this.addDrawableChild(ocelotsign$advancedButton);
            ocelotsign$buttonAdded = true;
        }
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        // 确保按钮位置在窗口大小改变时更新
        if (ocelotsign$advancedButton != null) {
            int screenHeight = this.height;
            int panelBottomHeight = screenHeight / 5;
            int panelBottomY = screenHeight - panelBottomHeight;

            int cx = 5;
            cx += 25; // xButton
            cx += 25; // yButton
            cx += 25; // zButton
            cx += 25; // fontSizeButton
            cx += 25; // colorButton
            cx += 25; // boldButton
            cx += 25; // italicButton
            cx += 25; // underlineButton
            cx += 25; // shadowButton
            cx += 65; // hAlignButton
            cx += 65; // vAlignButton
            cx += 25; // clearFormatButton

            int lh = (panelBottomHeight - 10) / 2;
            int y2 = panelBottomY + 5 + lh;

            ocelotsign$advancedButton.setPosition(cx, y2);
        }
    }
}