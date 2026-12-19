package io.github.peterservices.autohidehotbar.mixin;

import io.github.peterservices.autohidehotbar.MixinHelpers;
import io.github.peterservices.autohidehotbar.StatChangeTracker;
import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.contextualbar.JumpableVehicleBar;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(JumpableVehicleBar.class)
public class JumpableVehicleBarMixin {
    @WrapOperation(method = "extractBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void onExtractBackground(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        MixinHelpers.renderWithVisibility(StatChangeTracker.isJumpBarActive(), AutoHideHotbarConfig.experienceInactivityMode, AutoHideHotbarConfig.hotbarStatsOpacity, instance, guiPipeline, location, x, y, width, height, original);
        /*if (!StatChangeTracker.isJumpBarActive()) {
            switch (AutoHideHotbarConfig.experienceInactivityMode) {
                case AutoHideHotbarConfig.ElementInactivityMode.OPACITY -> {
                    instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
                    return;
                }
                case AutoHideHotbarConfig.ElementInactivityMode.HIDE -> {
                    return;
                }
            }
        }
        if (AutoHideHotbarConfig.experienceInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.OPACITY) {
            instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
        } else {
            original.call(instance, guiPipeline, location, x, y, width, height);
        }*/
    }

    @WrapOperation(method = "extractBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"))
    private void onExtractProgress(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int spriteWidth, int spriteHeight, int textureX, int textureY, int x, int y, int width, int height, Operation<Void> original) {
        MixinHelpers.renderWithVisibility(StatChangeTracker.isJumpBarActive(), AutoHideHotbarConfig.experienceInactivityMode, AutoHideHotbarConfig.hotbarStatsOpacity, instance, guiPipeline, location, x, y, width, height, original);
        /*if (!StatChangeTracker.isJumpBarActive()) {
            switch (AutoHideHotbarConfig.experienceInactivityMode) {
                case AutoHideHotbarConfig.ElementInactivityMode.OPACITY -> {
                    instance.blitSprite(guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
                    return;
                }
                case AutoHideHotbarConfig.ElementInactivityMode.HIDE -> {
                    return;
                }
            }
        }
        if (AutoHideHotbarConfig.experienceInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.OPACITY) {
            instance.blitSprite(guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height, ARGB.white(AutoHideHotbarConfig.hotbarStatsOpacity));
        } else {
            original.call(instance, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height);
        }*/
    }
}
