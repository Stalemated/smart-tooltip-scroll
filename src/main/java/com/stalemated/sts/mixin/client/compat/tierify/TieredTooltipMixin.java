package com.stalemated.sts.mixin.client.compat.tierify;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.stalemated.lib.mixin.RequiresMod;
import com.llamalad7.mixinextras.sugar.Local;
import com.stalemated.sts.compat.tierify.TierifyCompat;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;

@RequiresMod("tiered")
@Pseudo
@Mixin(targets = "elocindev.tierify.util.TieredTooltip")
public abstract class TieredTooltipMixin {

    @Inject(method = "renderTieredTooltipFromComponents", at = @At("HEAD"))
    private static void smart_tooltip_scroll$beginDraw(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics context, @Local(argsOnly = true) Font textRenderer, @Local(argsOnly = true, ordinal = 0) int x, @Local(argsOnly = true, ordinal = 1) int y, @Local(argsOnly = true) ClientTooltipPositioner positioner) {
        TierifyCompat.beginDraw(context, textRenderer, x, y, positioner);
    }

    @ModifyVariable(method = "renderTieredTooltipFromComponents", at = @At("HEAD"), argsOnly = true)
    private static List<ClientTooltipComponent> smart_tooltip_scroll$layOut(List<ClientTooltipComponent> components) {
        return TierifyCompat.layOut(components);
    }

    @ModifyExpressionValue(method = "renderTieredTooltipFromComponents", at = @At(value = "FIELD", target = "Lelocindev/tierify/config/ClientConfig;centerName:Z", opcode = Opcodes.GETFIELD))
    private static boolean smart_tooltip_scroll$centerName(boolean tierifyCentersName) {
        return TierifyCompat.centersName(tierifyCentersName);
    }

    @WrapOperation(method = "renderTieredTooltipFromComponents", at = @At(value = "INVOKE", target = "Lelocindev/tierify/util/TieredTooltip;renderTooltipBackground(Lnet/minecraft/client/gui/GuiGraphics;IIIIIIII)V"))
    private static void smart_tooltip_scroll$recordBackground(GuiGraphics context, int x, int y, int width, int height, int z, int backgroundColor, int colorStart, int colorEnd, Operation<Void> original) {
        TierifyCompat.recordBackground(x, y, width);
        original.call(context, x, y, width, height, z, backgroundColor, colorStart, colorEnd);
    }

    //? if fabric {
    @Inject(method = "renderTieredTooltipFromComponents", at = @At("TAIL"), order = 900)
    //?} else {
    /*@Inject(method = "renderTieredTooltipFromComponents", at = @At("TAIL"))
    *///?}
    private static void smart_tooltip_scroll$endDraw(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics context, @Local(argsOnly = true) List<ClientTooltipComponent> components) {
        TierifyCompat.endDraw(context, components);
    }
}
