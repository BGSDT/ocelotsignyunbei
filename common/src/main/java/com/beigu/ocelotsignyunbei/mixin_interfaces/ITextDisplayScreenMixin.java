package com.beigu.ocelotsignyunbei.mixin_interfaces;

public interface ITextDisplayScreenMixin {
    void ocelotsign$addTextLine(String text);
    void ocelotsign$clearCurrentLine();
    void ocelotsign$removeCurrentLine();
    void ocelotsign$appendTextToCurrentLine(String text);
    void ocelotsign$setTextToCurrentLine(String text);
    void ocelotsign$addTextLines(String... lines);
    void ocelotsign$addTextLineAdvanced(String text, float xOffset, float yOffset, float zOffset, float fontSize, int color);
}