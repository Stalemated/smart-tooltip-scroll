package com.stalemated.sts.util;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

public final class ClientTooltipComponents {
    private ClientTooltipComponents() {
    }

    public static int height(ClientTooltipComponent component, Font font) {
        //? if >=1.21.2 {
        /*return component.getHeight(font);
        *///?} else {
        return component.getHeight();
        //?}
    }
}
