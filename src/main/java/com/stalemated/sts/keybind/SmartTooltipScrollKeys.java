package com.stalemated.sts.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import com.stalemated.lib.client.ClientPlatformHelper;
import net.minecraft.client.KeyMapping;
//? if >=1.21.9 {
/*import com.stalemated.sts.SmartTooltipScroll;
import com.stalemated.lib.util.ResourceIds;
*///?}

public class SmartTooltipScrollKeys {
    //? if >=1.21.9 {
    /*private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(ResourceIds.of(SmartTooltipScroll.MOD_ID, "keys"));
    *///?} else {
    private static final String CATEGORY = "category.smart_tooltip_scroll.keys";
    //?}

    public static final KeyMapping SCROLL_BYPASS_KEY = new KeyMapping(
            "key.smart_tooltip_scroll.bypass_scroll",
            InputConstants.KEY_LCONTROL,
            CATEGORY
    );

    public static void register() {
        ClientPlatformHelper.registerKeyBinding(SCROLL_BYPASS_KEY);
    }
}
