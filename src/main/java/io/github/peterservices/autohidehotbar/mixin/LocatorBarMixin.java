package io.github.peterservices.autohidehotbar.mixin;

//~ renderer_classes_26_1
import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.contextualbar.LocatorBar;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(LocatorBar.class)
//~ !renderer_classes_26_1
public class LocatorBarMixin {
    @WrapOperation(method = "extractBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void onExtractBackground(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        if (AutoHideHotbarConfig.locatorBarDisplayMode == AutoHideHotbarConfig.LocatorBarDisplayMode.OPACITY) {
            instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
        } else if (AutoHideHotbarConfig.locatorBarDisplayMode == AutoHideHotbarConfig.LocatorBarDisplayMode.SHOW) {
            original.call(instance, guiPipeline, location, x, y, width, height);
        }
    }

    @WrapOperation(method = "lambda$extractRenderState$1(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/waypoints/PartialTickSupplier;Lnet/minecraft/client/gui/GuiGraphicsExtractor;ILnet/minecraft/world/waypoints/TrackedWaypoint;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
    private void onExtractRenderStateWaypoint(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, int color, Operation<Void> original) {
        if (List.of(AutoHideHotbarConfig.LocatorBarDisplayMode.OPACITY, AutoHideHotbarConfig.LocatorBarDisplayMode.OPACITYANDNOBACKGROUND).contains(AutoHideHotbarConfig.locatorBarDisplayMode)) {
            instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.multiplyAlpha(color, AutoHideHotbarConfig.hotbarStatsOpacity));
        } else if (List.of(AutoHideHotbarConfig.LocatorBarDisplayMode.SHOW, AutoHideHotbarConfig.LocatorBarDisplayMode.NOBACKGROUND).contains(AutoHideHotbarConfig.locatorBarDisplayMode)) {
            original.call(instance, guiPipeline, location, x, y, width, height, color);
        }
    }

    @WrapOperation(method = "lambda$extractRenderState$1(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/waypoints/PartialTickSupplier;Lnet/minecraft/client/gui/GuiGraphicsExtractor;ILnet/minecraft/world/waypoints/TrackedWaypoint;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void onExtractRenderStateArrow(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        if (List.of(AutoHideHotbarConfig.LocatorBarDisplayMode.OPACITY, AutoHideHotbarConfig.LocatorBarDisplayMode.OPACITYANDNOBACKGROUND).contains(AutoHideHotbarConfig.locatorBarDisplayMode)) {
            instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
        } else if (List.of(AutoHideHotbarConfig.LocatorBarDisplayMode.SHOW, AutoHideHotbarConfig.LocatorBarDisplayMode.NOBACKGROUND).contains(AutoHideHotbarConfig.locatorBarDisplayMode)) {
            original.call(instance, guiPipeline, location, x, y, width, height);
        }
    }
}
