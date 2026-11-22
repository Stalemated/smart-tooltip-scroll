package com.stalemated.sts.resize.components;

import com.stalemated.lib.component.IndentedTextTooltipComponent;
import com.stalemated.sts.util.StsManagedTitle;
//? if >=1.21.2
/*import net.minecraft.client.gui.Font;*/
import net.minecraft.util.FormattedCharSequence;

public class StsIndentedTextTooltipComponent extends IndentedTextTooltipComponent implements StsManagedTitle {
    private final int bottomPadding;

    public StsIndentedTextTooltipComponent(FormattedCharSequence text, int xOffset, int bottomPadding) {
        super(text, xOffset);
        this.bottomPadding = bottomPadding;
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
}
