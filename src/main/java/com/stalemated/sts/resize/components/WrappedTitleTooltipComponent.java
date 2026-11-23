package com.stalemated.sts.resize.components;

import com.stalemated.sts.util.ClientTooltipComponents;
import com.stalemated.sts.util.StsManagedTitle;

import java.util.List;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
//? if <1.21.6 {
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;
//?}

public class WrappedTitleTooltipComponent extends ClientTextTooltip implements ClientTooltipComponent, StsManagedTitle {

    private final List<ClientTooltipComponent> wrappedLines;

    public WrappedTitleTooltipComponent(List<ClientTooltipComponent> wrappedLines) {
        super(Component.empty().getVisualOrderText());
        this.wrappedLines = wrappedLines;
    }

    public List<ClientTooltipComponent> getWrappedLines() {
        return this.wrappedLines;
    }

    @Override
    public int getWidth(Font textRenderer) {
        int maxWidth = 0;
        for (ClientTooltipComponent line : this.wrappedLines) {
            maxWidth = Math.max(maxWidth, line.getWidth(textRenderer));
        }
        return maxWidth;
    }

    public int getFirstLineHeight(Font textRenderer) {
        if (!this.wrappedLines.isEmpty()) {
            return ClientTooltipComponents.height(this.wrappedLines.get(0), textRenderer);
        }
        return 10;
    }

    //? if >=1.21.2 {
    /*@Override
    public int getHeight(Font textRenderer) {
        int totalHeight = 0;
        for (ClientTooltipComponent wrappedLine : this.wrappedLines) {
            totalHeight += wrappedLine.getHeight(textRenderer);
        }
        return totalHeight;
    }
    *///?} else {
    @Override
    public int getHeight() {
        int totalHeight = 0;
        for (ClientTooltipComponent wrappedLine : this.wrappedLines) {
            totalHeight += wrappedLine.getHeight();
        }
        return totalHeight;
    }
    //?}

    @Override
    //? if >=26.1 {
    /*public void extractText(GuiGraphicsExtractor graphics, Font textRenderer, int x, int y) {
    *///?} elif >=1.21.6 {
    /*public void renderText(GuiGraphics graphics, Font textRenderer, int x, int y) {
    *///?} else {
    public void renderText(Font textRenderer, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource vertexConsumers) {
    //?}
        int currentY = y;
        for (ClientTooltipComponent line : this.wrappedLines) {
            //? if >=26.1 {
            /*line.extractText(graphics, textRenderer, x, currentY);
            *///?} elif >=1.21.6 {
            /*line.renderText(graphics, textRenderer, x, currentY);
            *///?} else {
            line.renderText(textRenderer, x, currentY, matrix, vertexConsumers);
            //?}
            currentY += ClientTooltipComponents.height(line, textRenderer);
        }
    }

    //? if >=26.1 {
    /*@Override
    public void extractImage(Font textRenderer, int x, int y, int width, int height, GuiGraphicsExtractor context) {
        int currentY = y;
        for (ClientTooltipComponent line : this.wrappedLines) {
            line.extractImage(textRenderer, x, currentY, width, height, context);
            currentY += line.getHeight(textRenderer);
        }
    }
    *///?} elif >=1.21.2 {
    /*@Override
    public void renderImage(Font textRenderer, int x, int y, int width, int height, GuiGraphics context) {
        int currentY = y;
        for (ClientTooltipComponent line : this.wrappedLines) {
            line.renderImage(textRenderer, x, currentY, width, height, context);
            currentY += line.getHeight(textRenderer);
        }
    }
    *///?} else {
    @Override
    public void renderImage(Font textRenderer, int x, int y, GuiGraphics context) {
        int currentY = y;
        for (ClientTooltipComponent line : this.wrappedLines) {
            line.renderImage(textRenderer, x, currentY, context);
            currentY += line.getHeight();
        }
    }
    //?}
}
