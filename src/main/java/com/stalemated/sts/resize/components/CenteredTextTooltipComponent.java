package com.stalemated.sts.resize.components;

import com.stalemated.sts.util.StsManagedTitle;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.util.FormattedCharSequence;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} elif >=1.21.6 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?} else {
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;
//?}

public class CenteredTextTooltipComponent extends ClientTextTooltip implements ClientTooltipComponent, StsManagedTitle {
    private final FormattedCharSequence text;
    private final int xOffset;
    private final int centerOffset;
    private final int bottomPadding;

    public CenteredTextTooltipComponent(FormattedCharSequence text, int xOffset, int centerOffset, int bottomPadding) {
        super(text);
        this.text = text;
        this.xOffset = xOffset;
        this.centerOffset = centerOffset;
        this.bottomPadding = bottomPadding;
    }

    public FormattedCharSequence getText() {
        return this.text;
    }

    @Override
    public int getWidth(Font textRenderer) {
        return textRenderer.width(this.text) + this.xOffset;
    }

    //? if >=1.21.2 {
    /*@Override
    public int getHeight(Font textRenderer) {
        return super.getHeight(textRenderer) + this.bottomPadding;
    }
    *///?} else {
    @Override
    public int getHeight() {
        return super.getHeight() + this.bottomPadding;
    }
    //?}

    @Override
    //? if >=26.1 {
    /*public void extractText(GuiGraphicsExtractor graphics, Font textRenderer, int x, int y) {
        super.extractText(graphics, textRenderer, x + this.xOffset + this.centerOffset, y);
    *///?} elif >=1.21.6 {
    /*public void renderText(GuiGraphics graphics, Font textRenderer, int x, int y) {
        super.renderText(graphics, textRenderer, x + this.xOffset + this.centerOffset, y);
    *///?} else {
    public void renderText(Font textRenderer, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource vertexConsumers) {
        super.renderText(textRenderer, x + this.xOffset + this.centerOffset, y, matrix, vertexConsumers);
    //?}
    }
}
