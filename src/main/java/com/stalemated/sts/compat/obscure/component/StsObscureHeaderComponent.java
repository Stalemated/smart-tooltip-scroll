package com.stalemated.sts.compat.obscure.component;

import com.stalemated.sts.config.SmartTooltipScrollConfigRegistry;
import com.stalemated.sts.resize.components.WrappedTitleTooltipComponent;
import com.stalemated.sts.util.ClientTooltipComponents;
//? if obscure_4 {
/*import dev.obscuria.fragmentum.api.common.color.ARGB;
import dev.obscuria.fragmentum.api.common.color.ColorsKt;
*///?}
import dev.obscuria.tooltips.client.TooltipState;
import dev.obscuria.tooltips.client.component.BlankComponent;
import dev.obscuria.tooltips.client.component.HeaderComponent;
import dev.obscuria.tooltips.client.tooltip.particle.GraphicUtils;
import dev.obscuria.tooltips.config.ClientConfig;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
//? if <1.21.6 {
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;
//?}

import static com.stalemated.sts.compat.obscure.ObscureTooltipsCompat.*;

public class StsObscureHeaderComponent implements ClientTooltipComponent {

    public static final int VERTICAL_PADDING = 1;
    public static final int OT_EFFECT_OFFSET_X = 10;
    public static final int OT_EFFECT_OFFSET_Y = 11;
    //? if obscure_4 {
    /*private static final ARGB SEPARATOR_EDGE = ColorsKt.argbOf(0x00FFFFFF);
    private static final ARGB SEPARATOR_CENTER = ColorsKt.argbOf(0x60FFFFFF);
    *///?}

    private final HeaderComponent original;
    private final TooltipState state;
    private final ClientTooltipComponent title;
    private final ClientTooltipComponent label;
    private final boolean drawSeparator;
    private final int totalHeight;
    private int totalWidth = -1;

    public StsObscureHeaderComponent(HeaderComponent original, ClientTooltipComponent processedTitle, Font textRenderer) {
        this.original = original;
        this.state = original.state();
        this.title = processedTitle;
        this.label = original.label();
        //? if obscure_4 {
        /*this.drawSeparator = original.drawDelimiter();
        *///?} else {
        this.drawSeparator = original.drawSeparator();
        //?}

        int titleHeight = ClientTooltipComponents.height(processedTitle, textRenderer);
        boolean hasLabel = ClientConfig.LABELS_ENABLED.get() && !(this.label instanceof BlankComponent);
        int labelHeight = hasLabel ? ClientTooltipComponents.height(this.label, textRenderer) : 0;

        int contentHeight = Math.max(OT_ITEM_MODEL_OFFSET, VERTICAL_PADDING + titleHeight + labelHeight + (hasLabel ? VERTICAL_PADDING : 0));
        this.totalHeight = contentHeight + (drawSeparator ? SEPARATOR_HEIGHT : 0);
    }

    public void setTotalWidth(int totalWidth) {
        this.totalWidth = totalWidth;
    }

    private int getCenterOffset(int textBlockWidth, int lineWidth) {
        boolean centerTitle = SmartTooltipScrollConfigRegistry.CONFIG.get().title_centering;
        return centerTitle ? Math.max(0, (textBlockWidth - lineWidth) / 2) : 0;
    }

    @Override
    //? if >=1.21.2 {
    /*public int getHeight(Font textRenderer) {
    *///?} else {
    public int getHeight() {
    //?}
        return this.totalHeight;
    }

    @Override
    public int getWidth(Font textRenderer) {
        return OT_ITEM_MODEL_OFFSET + Math.max(title.getWidth(textRenderer), label.getWidth(textRenderer));
    }

    @Override
    //? if >=1.21.6 {
    /*public void renderText(GuiGraphics graphics, Font textRenderer, int x, int y) {
        renderLines((line, lineX, lineY) -> line.renderText(graphics, textRenderer, lineX, lineY), textRenderer, x, y);
    *///?} else {
    public void renderText(Font textRenderer, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource vertexConsumers) {
        renderLines((line, lineX, lineY) -> line.renderText(textRenderer, lineX, lineY, matrix, vertexConsumers), textRenderer, x, y);
    //?}
    }

    private void renderLines(LineRenderer lines, Font textRenderer, int x, int y) {
        boolean hasLabel = ClientConfig.LABELS_ENABLED.get() && !(this.label instanceof BlankComponent);
        int textBlockWidth = Math.max(0, (this.totalWidth > 0 ? this.totalWidth : getWidth(textRenderer)) - OT_ITEM_MODEL_OFFSET);

        int currentY = VERTICAL_PADDING + y;
        if (title instanceof WrappedTitleTooltipComponent wrapped) {
            for (ClientTooltipComponent line : wrapped.getWrappedLines()) {
                int lineWidth = line.getWidth(textRenderer);
                int centerOffset = getCenterOffset(textBlockWidth, lineWidth);

                lines.render(line, OT_ITEM_MODEL_OFFSET + x + centerOffset, currentY);
                currentY += ClientTooltipComponents.height(line, textRenderer);
            }
            if (hasLabel) {
                int labelWidth = label.getWidth(textRenderer);
                int labelCenterOffset = getCenterOffset(textBlockWidth, labelWidth);

                lines.render(label, OT_ITEM_MODEL_OFFSET + x + labelCenterOffset, currentY + VERTICAL_PADDING);
            }
        } else {
            int titleWidth = title.getWidth(textRenderer);
            int centerOffset = getCenterOffset(textBlockWidth, titleWidth);
            int titleHeight = ClientTooltipComponents.height(title, textRenderer);

            if (!hasLabel) {
                int titleY = y + (this.totalHeight - (drawSeparator ? SEPARATOR_HEIGHT : 0) - titleHeight) / 2;
                lines.render(title, OT_ITEM_MODEL_OFFSET + x + centerOffset, Math.max(currentY, titleY));
            } else {
                lines.render(title, OT_ITEM_MODEL_OFFSET + x + centerOffset, currentY);
                int labelWidth = label.getWidth(textRenderer);
                int labelCenterOffset = getCenterOffset(textBlockWidth, labelWidth);
                lines.render(label, OT_ITEM_MODEL_OFFSET + x + labelCenterOffset, currentY + titleHeight + VERTICAL_PADDING);
            }
        }
    }

    @Override
    //? if >=1.21.2 {
    /*public void renderImage(Font textRenderer, int x, int y, int width, int height, GuiGraphics context) {
    *///?} else {
    public void renderImage(Font textRenderer, int x, int y, GuiGraphics context) {
    //?}
        state.style.slot().ifPresent(it -> it.render(context, x, y + VERTICAL_PADDING, OT_ICON_SIZE, OT_ICON_SIZE));
        state.style.effects().forEach(it -> it.renderIcon(state, context, x + OT_EFFECT_OFFSET_X, y + OT_EFFECT_OFFSET_Y));
        state.style.icon().ifPresent(it -> it.render(state, context, x + OT_EFFECT_OFFSET_X, y + OT_EFFECT_OFFSET_Y));

        int labelY = VERTICAL_PADDING + y + ClientTooltipComponents.height(title, textRenderer);
        //? if >=1.21.2 {
        /*title.renderImage(textRenderer, OT_ITEM_MODEL_OFFSET + x, VERTICAL_PADDING + y, width, height, context);
        label.renderImage(textRenderer, OT_ITEM_MODEL_OFFSET + x, labelY, width, height, context);
        *///?} else {
        title.renderImage(textRenderer, OT_ITEM_MODEL_OFFSET + x, VERTICAL_PADDING + y, context);
        label.renderImage(textRenderer, OT_ITEM_MODEL_OFFSET + x, labelY, context);
        //?}

        if (!drawSeparator) return;
        int separatorY = y + totalHeight - SEPARATOR_HEIGHT;
        int currentWidth = (this.totalWidth > 0) ? this.totalWidth : getWidth(textRenderer);
        int length = currentWidth / 2;
        //? if obscure_4 {
        /*GraphicUtils.drawHLine(context, x, separatorY, length, SEPARATOR_EDGE, SEPARATOR_CENTER);
        GraphicUtils.drawHLine(context, x + length, separatorY, 1 + length, SEPARATOR_CENTER, SEPARATOR_EDGE);
        *///?} else {
        var separatorCenter = original.separatorColor();
        var separatorEdge = separatorCenter.withAlpha(0f);
        GraphicUtils.drawHLine(context, x, separatorY, length, separatorEdge, separatorCenter);
        GraphicUtils.drawHLine(context, x + length, separatorY, 1 + length, separatorCenter, separatorEdge);
        //?}
    }

    private interface LineRenderer {
        void render(ClientTooltipComponent line, int x, int y);
    }
}
