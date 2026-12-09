package com.stalemated.sts.mixin.client.compat.tooltipoverhaul;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.stalemated.lib.mixin.RequiresMod;
import com.stalemated.sts.compat.tooltipoverhaul.TooltipOverhaulLayoutFixer;
import dev.xylonity.tooltipoverhaul.client.layer.ITooltipLayer;
import dev.xylonity.tooltipoverhaul.client.render.TooltipContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@RequiresMod("tooltipoverhaul")
@Pseudo
@Mixin(targets = "dev.xylonity.tooltipoverhaul.client.style.animation.TooltipAnimator")
public abstract class TooltipAnimatorMixin {

    @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Ldev/xylonity/tooltipoverhaul/client/layer/ITooltipLayer;renderInternal(Ldev/xylonity/tooltipoverhaul/client/render/TooltipContext;)V"))
    private static void smart_tooltip_scroll$keepPreviewOnScreen(ITooltipLayer layer, TooltipContext context, Operation<Void> original) {
        TooltipOverhaulLayoutFixer.renderKeepingPreviewOnScreen(layer, context, () -> original.call(layer, context));
    }
}
