package com.stalemated.sts.resize.components;

import com.stalemated.sts.config.SmartTooltipScrollConfigRegistry;
import com.stalemated.sts.resize.TooltipStyles;
import com.stalemated.sts.state.TooltipContexts;
import com.stalemated.sts.state.TooltipDraw;
import com.stalemated.sts.util.FormattedCharSequences;
import com.stalemated.sts.util.StsManagedTitle;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.util.FormattedCharSequence;
//? if <1.21.6 {
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;
//?}
import com.stalemated.lib.util.math.ScrollClock;
import com.stalemated.lib.util.math.ScrollMathUtil;

public class ScrollingTitleTooltipComponent extends ClientTextTooltip implements ClientTooltipComponent, StsManagedTitle {
    private static final ScrollClock TITLE_SCROLL_CLOCK = new ScrollClock();
    private static final int HEIGHT = 10;

    private final FormattedCharSequence text;
    private final int maxTitleWidth;

    public ScrollingTitleTooltipComponent(FormattedCharSequence text, int maxTitleWidth) {
        super(text);
        this.text = text;
        this.maxTitleWidth = maxTitleWidth;
    }

    @Override
    //? if >=1.21.2 {
    /*public int getHeight(Font textRenderer) {
    *///?} else {
    public int getHeight() {
    //?}
        return HEIGHT;
    }


    @Override
    public int getWidth(Font textRenderer) {
        int textWidth = textRenderer.width(this.text);
        return Math.min(textWidth, this.maxTitleWidth);
    }

    private int getOffset() {
        return TooltipStyles.loaded().modelOffset(
            TooltipContexts.currentStack(),
            TooltipDraw.titleComponents()
        );
    }

    @Override
    //? if >=26.1 {
    /*public void extractText(GuiGraphicsExtractor graphics, Font textRenderer, int x, int y) {
    *///?} elif >=1.21.6 {
    /*public void renderText(GuiGraphics graphics, Font textRenderer, int x, int y) {
    *///?} else {
    public void renderText(Font textRenderer, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource vertexConsumers) {
    //?}
        int textWidth = textRenderer.width(this.text);
        if (textWidth <= this.maxTitleWidth) {
            //? if >=26.1 {
            /*graphics.text(textRenderer, this.text, x, y, -1, true);
            *///?} elif >=1.21.6 {
            /*graphics.drawString(textRenderer, this.text, x, y, -1, true);
            *///?} else {
            textRenderer.drawInBatch(this.text, (float) x, (float) y, -1, true, matrix, vertexConsumers, Font.DisplayMode.NORMAL, 0, 15728880);
            //?}
            return;
        }

        int offset = getOffset();
        int overflowWidth = textWidth - this.maxTitleWidth;
        int identity = FormattedCharSequences.plainString(this.text).hashCode();
        long elapsedTime = TITLE_SCROLL_CLOCK.elapsedMillis(identity);
        int scrollOffset = ScrollMathUtil.calculateScrollOffset(overflowWidth, SmartTooltipScrollConfigRegistry.CONFIG.get().title_scroll_speed, SmartTooltipScrollConfigRegistry.CONFIG.get().title_scroll_pause_time_ms, elapsedTime);
        int startX = x;
        if (!TooltipStyles.drawsModelOffsetNatively()) startX += offset;
        int endX = x + this.maxTitleWidth;

        //? if >=26.1 {
        /*graphics.enableScissor(startX, y, endX, y + HEIGHT);
        graphics.text(textRenderer, this.text, x - scrollOffset, y, -1, true);
        graphics.disableScissor();
        *///?} elif >=1.21.6 {
        /*graphics.enableScissor(startX, y, endX, y + HEIGHT);
        graphics.drawString(textRenderer, this.text, x - scrollOffset, y, -1, true);
        graphics.disableScissor();
        *///?} else {
        vertexConsumers.endBatch();

        Matrix4f translatedMatrix = new Matrix4f(matrix);
        translatedMatrix.translate(0, 0, 400);

        GuiGraphics context = TooltipDraw.graphics();

        if (context != null) {
            context.enableScissor(startX, y, endX, y + HEIGHT);
        }

        textRenderer.drawInBatch(this.text, (float) (x - scrollOffset), (float) y, -1, true, translatedMatrix, vertexConsumers, Font.DisplayMode.NORMAL, 0, 15728880);
        vertexConsumers.endBatch();

        if (context != null) {
            context.disableScissor();
        }
        //?}
    }
}
