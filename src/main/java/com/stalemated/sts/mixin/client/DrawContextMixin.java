package com.stalemated.sts.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.stalemated.sts.resize.VanillaTooltip;
import com.stalemated.sts.state.TooltipDraw;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

//? if >=26.1 {
/*@Mixin(GuiGraphicsExtractor.class)
*///?} else
@Mixin(GuiGraphics.class)
public abstract class DrawContextMixin {
    @Unique
    //? if >=26.3 && neoforge {
    /*private static final String DRAW_TOOLTIP = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;ZLnet/minecraft/world/item/ItemStack;)V";
    *///?} elif >=26.3 {
    /*private static final String DRAW_TOOLTIP = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;Z)V";
    *///?} elif >=26.1 && neoforge {
    /*private static final String DRAW_TOOLTIP = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/item/ItemStack;)V";
    *///?} elif >=26.1 {
    /*private static final String DRAW_TOOLTIP = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;)V";
    *///?} elif >=1.21.6 && neoforge {
    /*private static final String DRAW_TOOLTIP = "renderTooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/item/ItemStack;)V";
    *///?} elif >=1.21.6 {
    /*private static final String DRAW_TOOLTIP = "renderTooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;)V";
    *///?} else {
    private static final String DRAW_TOOLTIP = "renderTooltipInternal";
    //?}

    //? if (>=1.21.11 && fabric) || (tooltip_overhaul && >=1.21) {
    /*@Unique
    private static final int AFTER_TOOLTIP_MODS = 1100;
    *///?}

    //? if (>=1.21.11 && fabric) || (tooltip_overhaul && >=1.21) {
    /*@Inject(method = DRAW_TOOLTIP, at = @At("HEAD"), order = AFTER_TOOLTIP_MODS)
    *///?} else
    @Inject(method = DRAW_TOOLTIP, at = @At("HEAD"))
    private void smart_tooltip_scroll$beginDraw(CallbackInfo ci, @Local(argsOnly = true) Font font) {
        //? if >=26.1 {
        /*VanillaTooltip.beginDraw((GuiGraphicsExtractor) (Object) this, font);
        *///?} else
        VanillaTooltip.beginDraw((GuiGraphics) (Object) this, font);
    }

    //? if >=26.3 && fabric {
    /*@Inject(method = DRAW_TOOLTIP, at = @At("HEAD"), order = AFTER_TOOLTIP_MODS)
    private void smart_tooltip_scroll$readTitleGap(CallbackInfo ci, @Local(argsOnly = true) boolean extraSpaceAfterFirstLine) {
        TooltipDraw.setTitleGap(extraSpaceAfterFirstLine);
    }
    *///?} elif >=26.3 {
    /*@Inject(method = DRAW_TOOLTIP, at = @At("HEAD"))
    private void smart_tooltip_scroll$readTitleGap(CallbackInfo ci, @Local(argsOnly = true) boolean extraSpaceAfterFirstLine) {
        TooltipDraw.setTitleGap(extraSpaceAfterFirstLine);
    }
    *///?}

    //? if (>=1.21.11 && fabric) || (tooltip_overhaul && >=1.21) {
    /*@ModifyVariable(method = DRAW_TOOLTIP, at = @At("HEAD"), argsOnly = true, order = AFTER_TOOLTIP_MODS)
    *///?} else
    @ModifyVariable(method = DRAW_TOOLTIP, at = @At("HEAD"), argsOnly = true)
    private List<ClientTooltipComponent> smart_tooltip_scroll$layOut(List<ClientTooltipComponent> list) {
        return VanillaTooltip.layOut(list);
    }

    @Inject(method = DRAW_TOOLTIP, at = @At("RETURN"))
    private void smart_tooltip_scroll$endDraw(CallbackInfo ci) {
        TooltipDraw.end();
    }
}
