package com.stalemated.sts.resize.centering;

import com.stalemated.lib.util.style.TooltipStyleUtils;
import com.stalemated.sts.resize.TooltipStyles;
import com.stalemated.sts.resize.components.CenteredTextTooltipComponent;
import com.stalemated.sts.resize.components.ScrollingTitleTooltipComponent;
import com.stalemated.sts.resize.components.StsIndentedTextTooltipComponent;
import com.stalemated.sts.resize.components.TruncatedTitleTooltipComponent;
import com.stalemated.sts.resize.components.WrappedTitleTooltipComponent;
import com.stalemated.sts.util.ClientTooltipComponents;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.util.FormattedCharSequence;

import static com.stalemated.sts.scroll.ScrollState.PIXELS_PER_LINE;

public class TitleCenteringProcessor {

    public static List<ClientTooltipComponent> applyCentering(List<ClientTooltipComponent> pinned, Font font, int totalTooltipWidth, int modelOffset) {
        if (pinned == null || pinned.isEmpty() || font == null) {
            return pinned;
        }

        int availableWidth = Math.max(0, totalTooltipWidth - modelOffset);
        List<ClientTooltipComponent> centeredList = new ArrayList<>(pinned.size());

        for (ClientTooltipComponent comp : pinned) {
            if (comp instanceof ScrollingTitleTooltipComponent || comp instanceof TruncatedTitleTooltipComponent) {
                centeredList.add(comp);
            } else if (comp instanceof WrappedTitleTooltipComponent wrapped) {
                List<ClientTooltipComponent> lines = wrapped.getWrappedLines();
                List<ClientTooltipComponent> centeredLines = new ArrayList<>(lines.size());

                for (ClientTooltipComponent line : lines) {
                    centeredLines.add(centerSingleLine(line, font, availableWidth, modelOffset));
                }
                centeredList.add(new WrappedTitleTooltipComponent(centeredLines));
            } else {
                centeredList.add(centerSingleLine(comp, font, availableWidth, modelOffset));
            }
        }

        return centeredList;
    }

    public static int getCleanPinnedWidth(List<ClientTooltipComponent> pinned, Font font, int modelOffset) {
        if (pinned == null || pinned.isEmpty() || font == null) return 0;
        int maxWidth = 0;
        for (ClientTooltipComponent comp : pinned) {
            if (comp instanceof WrappedTitleTooltipComponent wrapped) {
                for (ClientTooltipComponent line : wrapped.getWrappedLines()) {
                    maxWidth = Math.max(maxWidth, getSingleLineWidth(line, font, modelOffset));
                }
            } else {
                maxWidth = Math.max(maxWidth, getSingleLineWidth(comp, font, modelOffset));
            }
        }
        
        maxWidth = Math.max(maxWidth, TooltipStyles.loaded().extraTitleWidth(font) + modelOffset);
        
        return maxWidth;
    }

    private static int getSingleLineWidth(ClientTooltipComponent comp, Font font, int modelOffset) {
        Optional<FormattedCharSequence> textOpt = TooltipStyleUtils.getExtractedTextValue(comp);
        if (textOpt.isEmpty()) return comp.getWidth(font);

        FormattedCharSequence text = stripCenteredTextSpaces(textOpt.get());
        return font.width(text) + modelOffset;
    }

    private static ClientTooltipComponent centerSingleLine(ClientTooltipComponent comp, Font font, int availableWidth, int itemModelOffset) {
        Optional<FormattedCharSequence> textOpt = TooltipStyleUtils.getExtractedTextValue(comp);
        if (textOpt.isEmpty()) return comp;

        FormattedCharSequence text = stripCenteredTextSpaces(textOpt.get());

        int textWidth = font.width(text);
        int centerOffset = Math.max(0, (availableWidth - textWidth) / 2);

        int bottomPadding = 0;

        if (comp instanceof StsIndentedTextTooltipComponent stsInd) {
            bottomPadding = Math.max(0, ClientTooltipComponents.height(stsInd, font) - PIXELS_PER_LINE);
        }
        
        if (TooltipStyles.drawsModelOffsetNatively()) {
            itemModelOffset = 0;
        }

        return new CenteredTextTooltipComponent(text, itemModelOffset, centerOffset, bottomPadding);
    }

    private static FormattedCharSequence stripCenteredTextSpaces(FormattedCharSequence text) {
        return TooltipStyles.loaded().centeredTitle(text);
    }
}
