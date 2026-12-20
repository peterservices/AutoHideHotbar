package io.github.peterservices.autohidehotbar.mixin;

//~ renderer_classes_26_1
import io.github.peterservices.autohidehotbar.MixinHelpers;
import io.github.peterservices.autohidehotbar.StatChangeTracker;
import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.contextualbar.ExperienceBar;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ExperienceBar.class)
//~ !renderer_classes_26_1
public class ExperienceBarMixin {
    @WrapOperation(method = "extractBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"))
    private void onExtractBackground(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, Operation<Void> original) {
        MixinHelpers.renderWithVisibility(StatChangeTracker.isExperienceActive(), AutoHideHotbarConfig.experienceInactivityMode, AutoHideHotbarConfig.hotbarStatsOpacity, instance, guiPipeline, location, x, y, width, height, original);
    }

    @WrapOperation(method = "extractBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIIIIII)V"))
    private void onExtractProgress(GuiGraphicsExtractor instance, GuiPipeline guiPipeline, Identifier location, int spriteWidth, int spriteHeight, int textureX, int textureY, int x, int y, int width, int height, Operation<Void> original) {
        MixinHelpers.renderWithVisibility(StatChangeTracker.isExperienceActive(), AutoHideHotbarConfig.experienceInactivityMode, AutoHideHotbarConfig.hotbarStatsOpacity, instance, guiPipeline, location, spriteWidth, spriteHeight, textureX, textureY, x, y, width, height, original);
    }
}
