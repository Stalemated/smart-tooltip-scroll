package com.stalemated.sts.resize;

import com.stalemated.sts.state.TooltipDraw;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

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
}
