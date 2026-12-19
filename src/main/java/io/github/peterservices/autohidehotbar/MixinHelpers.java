package io.github.peterservices.autohidehotbar;

import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class MixinHelpers {
    public static void renderWithVisibility(boolean isActive, AutoHideHotbarConfig.ElementInactivityMode elementInactivityMode, float opacity, GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        if (!isActive) {
            switch (elementInactivityMode) {
                case AutoHideHotbarConfig.ElementInactivityMode.OPACITY -> {
                    instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(opacity));
                    return;
                }
                case AutoHideHotbarConfig.ElementInactivityMode.HIDE -> {
                    return;
                }
            }
        }
        if (elementInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.OPACITY) {
            instance.blitSprite(guiPipeline, location, x, y, width, height, ARGB.white(opacity));
        } else {
            original.call(instance, guiPipeline, location, x, y, width, height);
        }
    }

    public static void renderWithVisibility(boolean isActive, AutoHideHotbarConfig.ElementInactivityMode elementInactivityMode, float opacity, GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int spriteWidth, int spriteHeight, int textureX, int textureY, int x, int y, int width, int height, Operation<Void> original) {
        if (!isActive) {
            switch (elementInactivityMode) {
                case AutoHideHotbarConfig.ElementInactivityMode.OPACITY -> {
                    instance.blitSprite(guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height, ARGB.white(opacity));
                    return;
                }
                case AutoHideHotbarConfig.ElementInactivityMode.HIDE -> {
                    return;
                }
            }
        }
        if (elementInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.OPACITY) {
            instance.blitSprite(guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height, ARGB.white(opacity));
        } else {
            original.call(instance, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height);
        }
    }

    public static void renderWithVisibility(boolean isActive, AutoHideHotbarConfig.ElementInactivityMode elementInactivityMode, float opacity, GuiGraphicsExtractor instance, Font font, Component str, int x, int y, int color, boolean dropShadow, Operation<Void> original) {
        if (!isActive) {
            switch (elementInactivityMode) {
                case AutoHideHotbarConfig.ElementInactivityMode.OPACITY -> {
                    original.call(instance, font, str, x, y, ARGB.multiplyAlpha(color, opacity), dropShadow);
                    return;
                }
                case AutoHideHotbarConfig.ElementInactivityMode.HIDE -> {
                    return;
                }
            }
        }
        if (elementInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.OPACITY) {
            original.call(instance, font, str, x, y, ARGB.multiplyAlpha(color, opacity), dropShadow);
        } else {
            original.call(instance, font, str, x, y, color, dropShadow);
        }
    }
}
