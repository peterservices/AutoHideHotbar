package io.github.peterservices.autohidehotbar.mixin;

//~ renderer_classes_26_1
import io.github.peterservices.autohidehotbar.MixinHelpers;
import io.github.peterservices.autohidehotbar.StatChangeTracker;
import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ContextualBar.class)
//~ !renderer_classes_26_1
public interface ContextualBarMixin {
    @WrapOperation(method = "extractExperienceLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"))
    private static void onExtractExperienceLevel(GuiGraphicsExtractor instance, Font font, Component str, int x, int y, int color, boolean dropShadow, Operation<Void> original) {
        MixinHelpers.renderWithVisibility(StatChangeTracker.isExperienceActive(), AutoHideHotbarConfig.experienceInactivityMode, AutoHideHotbarConfig.hotbarStatsOpacity, instance, font, str, x, y, color, dropShadow, original);
    }
}
