package com.stalemated.sts.resize;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TooltipBoundsTest {
    @Test
    void halfTheUsableWindowAtFiftyPercent() {
        assertEquals(new TooltipBounds(196, 148), TooltipBounds.forWindow(400, 300, 50, 50));
    }

    @Test
    void theWholeUsableWindowAtOneHundredPercent() {
        assertEquals(new TooltipBounds(392, 296), TooltipBounds.forWindow(400, 300, 100, 100));
    }

    @Test
    void neverSmallerThanTheMinimumTooltipSize() {
        assertEquals(new TooltipBounds(TooltipBounds.MIN_WIDTH, TooltipBounds.MIN_HEIGHT), TooltipBounds.forWindow(400, 300, 1, 1));
    }

    @Test
    void aWindowSmallerThanTheMinimumTooltipStillGetsTheMinimumSize() {
        assertEquals(new TooltipBounds(TooltipBounds.MIN_WIDTH, TooltipBounds.MIN_HEIGHT), TooltipBounds.forWindow(60, 30, 50, 50));
    }

    @Test
    void widthAndHeightFollowTheirOwnPercentages() {
        assertEquals(new TooltipBounds(392, 148), TooltipBounds.forWindow(400, 300, 100, 50));
    }

    @Test
    void aTooltipTallerThanTheScreenGrowsUpwardAndKeepsItsBottomOnScreen() {
        int top = TooltipBounds.topKeepingBottomOnScreen(2, 300, 2, 240);

        assertEquals(-62, top);
        assertEquals(240 - 2, top + 300);
    }

    @Test
    void aTooltipThatFitsOnScreenKeepsItsTop() {
        assertEquals(50, TooltipBounds.topKeepingBottomOnScreen(50, 100, 2, 240));
    }

    @Test
    void aWidthOfZeroPercentIsRejected() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> TooltipBounds.forWindow(400, 300, 0, 50));

        assertEquals("max_width_percentage must be 1-100, got 0", error.getMessage());
    }

    @Test
    void aTooltipWidensToFitContentItCannotShorten() {
        assertEquals(new TooltipBounds(73, 148), new TooltipBounds(64, 148).fitting(73));
    }

    @Test
    void narrowerUnshortenableContentKeepsTheMaxWidth() {
        assertEquals(new TooltipBounds(196, 148), new TooltipBounds(196, 148).fitting(73));
    }
}
