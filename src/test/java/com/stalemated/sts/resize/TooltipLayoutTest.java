package com.stalemated.sts.resize;

import com.stalemated.sts.state.TooltipDraw;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TooltipLayoutTest {
    @AfterEach
    void endDraw() {
        TooltipDraw.end();
    }

    @Test
    void theTitleKeepsItsGapByDefault() {
        assertEquals(TooltipLayout.TITLE_BODY_GAP, TooltipLayout.lineGap(0));
    }

    @Test
    void theTitleHasNoGapWhenTheDrawLeavesItOut() {
        TooltipDraw.setTitleGap(false);

        assertEquals(0, TooltipLayout.lineGap(0));
    }

    @Test
    void theTitleGapComesBackAfterTheDrawEnds() {
        TooltipDraw.setTitleGap(false);
        TooltipDraw.end();

        assertEquals(TooltipLayout.TITLE_BODY_GAP, TooltipLayout.lineGap(0));
    }

    @Test
    void aBodyAfterTheTitleDoesNotCountTheTitleGapAgain() {
        List<ClientTooltipComponent> body = List.of(lineOfHeight(10), lineOfHeight(10));

        assertEquals(20, TooltipLayout.height(body, null, 1));
    }

    private static ClientTooltipComponent lineOfHeight(int height) {
        return new ClientTooltipComponent() {
            @Override
            //? if >=1.21.2 {
            /*public int getHeight(Font font) {
            *///?} else {
            public int getHeight() {
            //?}
                return height;
            }

            @Override
            public int getWidth(Font font) {
                return 0;
            }
        };
    }
}
