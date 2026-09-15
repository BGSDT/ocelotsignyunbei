package com.beigu.ocelotsignyunbei.mixin;

import com.beigu.ocelotsignyunbei.mixin_interfaces.ITextDisplayScreenMixin;
import com.beigu.ocelotsignyunbei.screen.PatternAndFontOverlay;
import com.beigu.yunbeiuc.entity.CustomSignBlockEntity.TextLineData;
import com.beigu.yunbeiuc.screen.TextDisplayScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

// 目标类改为新的 TextDisplayScreen
@Mixin(TextDisplayScreen.class)
public abstract class TextDisplayScreenMixin extends Screen implements ITextDisplayScreenMixin {

    @Unique
    private ButtonWidget ocelotsign$advancedButton;

    protected TextDisplayScreenMixin(Text title) {
        super(title);
    }

    // ==================== 小猫按钮管理 ====================

    @Inject(method = "render", at = @At("HEAD"))
    private void beforeRender(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        // 以对齐分类按钮作为锚点：分类按钮组仅在正常编辑模式下可见
        ButtonWidget alignCatButton = ocelotsign$getAlignCatButton();

        boolean isNormalEditMode = alignCatButton != null && alignCatButton.visible;

        if (isNormalEditMode) {
            if (ocelotsign$advancedButton == null) {
                ocelotsign$advancedButton = ButtonWidget.builder(
                        Text.literal("🐱"),
                        button -> {
                            PatternAndFontOverlay.isVisible = true;
                            PatternAndFontOverlay.selectSidebarTop(PatternAndFontOverlay.SIDEBAR_TOP_DOCS);
                        }
                ).dimensions(0, 0, 20, 20).build();
            }

            // 放到对齐分类按钮的右侧
            int cx = alignCatButton.getX() + alignCatButton.getWidth() + 5;
            int cy = alignCatButton.getY();
            ocelotsign$advancedButton.setPosition(cx, cy);

            boolean buttonExists = false;
            for (var child : this.children()) {
                if (child == ocelotsign$advancedButton) {
                    buttonExists = true;
                    break;
                }
            }
            if (!buttonExists) {
                this.addDrawableChild(ocelotsign$advancedButton);
            }
        } else {
            if (ocelotsign$advancedButton != null) {
                this.remove(ocelotsign$advancedButton);
            }
        }
    }

    // ==================== 反射辅助方法 ====================

    @Unique
    private ButtonWidget ocelotsign$getAlignCatButton() {
        try {
            Field field = TextDisplayScreen.class.getDeclaredField("alignCatButton");
            field.setAccessible(true);
            return (ButtonWidget) field.get(this);
        } catch (Exception e) {
            return null;
        }
    }

    @Unique
    private int ocelotsign$getSelectedIndex() {
        try {
            Field field = TextDisplayScreen.class.getDeclaredField("selectedIndex");
            field.setAccessible(true);
            return (int) field.get(this);
        } catch (Exception e) {
            return -1;
        }
    }

    @Unique
    @SuppressWarnings("unchecked")
    private List<Object> ocelotsign$getTextLineWidgets() {
        try {
            Field field = TextDisplayScreen.class.getDeclaredField("textLineWidgets");
            field.setAccessible(true);
            return (List<Object>) field.get(this);
        } catch (Exception e) {
            return null;
        }
    }

    @Unique
    private List<TextLineData> ocelotsign$getBlockEntityTextLines() {
        try {
            Field blockEntityField = TextDisplayScreen.class.getDeclaredField("blockEntity");
            blockEntityField.setAccessible(true);
            Object blockEntity = blockEntityField.get(this);
            Method getTextLinesMethod = blockEntity.getClass().getMethod("getTextLines");
            @SuppressWarnings("unchecked")
            List<TextLineData> lines = (List<TextLineData>) getTextLinesMethod.invoke(blockEntity);
            return lines;
        } catch (Exception e) {
            return null;
        }
    }

    @Unique
    private TextFieldWidget ocelotsign$getTextField() {
        try {
            Field field = TextDisplayScreen.class.getDeclaredField("textField");
            field.setAccessible(true);
            return (TextFieldWidget) field.get(this);
        } catch (Exception e) {
            return null;
        }
    }

    @Unique
    private List<ButtonWidget> ocelotsign$getTextButtons() {
        try {
            Field field = TextDisplayScreen.class.getDeclaredField("textButtons");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            List<ButtonWidget> buttons = (List<ButtonWidget>) field.get(this);
            return buttons;
        } catch (Exception e) {
            return null;
        }
    }

    @Unique
    private void ocelotsign$refreshPanels() {
        try {
            Method refreshTopPanel = TextDisplayScreen.class.getDeclaredMethod("refreshTopPanel");
            refreshTopPanel.setAccessible(true);
            refreshTopPanel.invoke(this);

            Method refreshBottomPanel = TextDisplayScreen.class.getDeclaredMethod("refreshBottomPanel");
            refreshBottomPanel.setAccessible(true);
            refreshBottomPanel.invoke(this);
        } catch (Exception ignored) {}
    }

    @Unique
    private void ocelotsign$syncAndSend() {
        try {
            Method syncAndUpdateClient = TextDisplayScreen.class.getDeclaredMethod("syncAndUpdateClient");
            syncAndUpdateClient.setAccessible(true);
            syncAndUpdateClient.invoke(this);

            Method sendUpdateToServer = TextDisplayScreen.class.getDeclaredMethod("sendUpdateToServer");
            sendUpdateToServer.setAccessible(true);
            sendUpdateToServer.invoke(this);
        } catch (Exception ignored) {}
    }

    @Unique
    private void ocelotsign$updateTopScrollOffset() {
        try {
            List<Object> widgets = ocelotsign$getTextLineWidgets();
            if (widgets == null) return;
            Field maxVisibleField = TextDisplayScreen.class.getDeclaredField("MAX_VISIBLE_TABS");
            maxVisibleField.setAccessible(true);
            int maxVisible = maxVisibleField.getInt(null);

            Field topScrollField = TextDisplayScreen.class.getDeclaredField("topScrollOffset");
            topScrollField.setAccessible(true);
            topScrollField.set(this, Math.max(0, widgets.size() - maxVisible));
        } catch (Exception ignored) {}
    }

    @Unique
    private TextLineData ocelotsign$getSelectedData() {
        int idx = ocelotsign$getSelectedIndex();
        List<Object> widgets = ocelotsign$getTextLineWidgets();
        if (idx < 0 || widgets == null || idx >= widgets.size()) return null;
        try {
            Object widget = widgets.get(idx);
            Field dataField = widget.getClass().getDeclaredField("data");
            dataField.setAccessible(true);
            return (TextLineData) dataField.get(widget);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 同步 UI：更新 textField 输入框和顶部 textButtons 按钮文本
     */
    @Unique
    private void ocelotsign$syncUI() {
        try {
            TextLineData data = ocelotsign$getSelectedData();
            if (data == null) return;

            String newText = data.getText();
            String displayText = newText.isEmpty() ? "(empty)" : newText;

            // 1. 同步 textField 输入框
            TextFieldWidget textField = ocelotsign$getTextField();
            if (textField != null) {
                textField.setText(newText);
            }

            // 2. 同步 textButtons 顶部面板按钮文本
            List<ButtonWidget> textButtons = ocelotsign$getTextButtons();
            int idx = ocelotsign$getSelectedIndex();
            if (textButtons != null && idx >= 0) {
                Field topScrollField = TextDisplayScreen.class.getDeclaredField("topScrollOffset");
                topScrollField.setAccessible(true);
                int topScrollOffset = (int) topScrollField.get(this);

                int buttonIndex = idx - topScrollOffset;
                if (buttonIndex >= 0 && buttonIndex < textButtons.size()) {
                    ButtonWidget btn = textButtons.get(buttonIndex);
                    btn.setMessage(Text.literal(displayText));
                }
            }

            // 3. 调用 refreshTopPanel 重建按钮（确保完全同步）
            Method refreshTopPanel = TextDisplayScreen.class.getDeclaredMethod("refreshTopPanel");
            refreshTopPanel.setAccessible(true);
            refreshTopPanel.invoke(this);

        } catch (Exception ignored) {}
    }

    // ==================== 公共接口方法 ====================

    @Override
    @Unique
    public void ocelotsign$addTextLine(String text) {
        try {
            List<Object> widgets = ocelotsign$getTextLineWidgets();
            List<TextLineData> blockLines = ocelotsign$getBlockEntityTextLines();
            if (widgets == null || blockLines == null) return;

            TextLineData newData = new TextLineData(text);
            blockLines.add(newData);

            Class<?> widgetClass = Class.forName("com.beigu.yunbeiuc.screen.TextDisplayScreen$TextLineWidget");
            Object newWidget = widgetClass.getDeclaredConstructor(TextLineData.class).newInstance(newData);
            widgets.add(newWidget);

            Field selectedField = TextDisplayScreen.class.getDeclaredField("selectedIndex");
            selectedField.setAccessible(true);
            selectedField.set(this, widgets.size() - 1);

            ocelotsign$updateTopScrollOffset();
            ocelotsign$refreshPanels();
            ocelotsign$syncAndSend();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    @Unique
    public void ocelotsign$clearCurrentLine() {
        List<Object> widgets = ocelotsign$getTextLineWidgets();
        int idx = ocelotsign$getSelectedIndex();

        if (widgets == null || widgets.isEmpty() || idx < 0) {
            ocelotsign$addTextLine("");
            return;
        }

        TextLineData data = ocelotsign$getSelectedData();
        if (data == null) {
            ocelotsign$addTextLine("");
            return;
        }

        data.setText("");
        ocelotsign$syncUI();
        ocelotsign$syncAndSend();
    }

    @Override
    @Unique
    public void ocelotsign$removeCurrentLine() {
        try {
            int idx = ocelotsign$getSelectedIndex();
            List<Object> widgets = ocelotsign$getTextLineWidgets();
            List<TextLineData> blockLines = ocelotsign$getBlockEntityTextLines();
            if (idx < 0 || widgets == null || blockLines == null || idx >= widgets.size()) return;

            widgets.remove(idx);
            blockLines.remove(idx);

            Field selectedField = TextDisplayScreen.class.getDeclaredField("selectedIndex");
            selectedField.setAccessible(true);
            if (widgets.isEmpty()) {
                selectedField.set(this, -1);
            } else if (idx >= widgets.size()) {
                selectedField.set(this, widgets.size() - 1);
            }

            Field topScrollField = TextDisplayScreen.class.getDeclaredField("topScrollOffset");
            topScrollField.setAccessible(true);
            if (widgets.isEmpty()) {
                topScrollField.set(this, 0);
            }

            ocelotsign$refreshPanels();
            ocelotsign$syncAndSend();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    @Unique
    public void ocelotsign$appendTextToCurrentLine(String text) {
        TextLineData data = ocelotsign$getSelectedData();
        if (data == null) return;

        String currentText = data.getText();
        data.setText(currentText + text);

        ocelotsign$syncUI();
        ocelotsign$syncAndSend();
    }

    @Override
    @Unique
    public void ocelotsign$setTextToCurrentLine(String text) {
        TextLineData data = ocelotsign$getSelectedData();
        if (data == null) return;

        data.setText(text);

        ocelotsign$syncUI();
        ocelotsign$syncAndSend();
    }

    @Override
    @Unique
    public void ocelotsign$addTextLines(String... lines) {
        for (String line : lines) {
            ocelotsign$addTextLine(line);
        }
    }

    @Override
    @Unique
    public void ocelotsign$addTextLineAdvanced(String text, float xOffset, float yOffset, float zOffset,
                                               float fontSize, int color) {
        ocelotsign$addTextLine(text);
        TextLineData data = ocelotsign$getSelectedData();
        if (data == null) return;

        data.setXOffset(xOffset);
        data.setYOffset(yOffset);
        data.setZOffset(zOffset);
        data.setFontSize(fontSize);
        data.setColor(color);
    }
}