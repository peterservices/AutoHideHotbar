package io.github.peterservices.autohidehotbar;

import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

public final class AutoHideHotbarClientFabric implements AutoHideHotbarClientInterface, ClientModInitializer {
    public void onInitializeClient() {
        AutoHideHotbarClientInterface.initClient();

        HudElementRegistry.replaceElement(VanillaHudElements.HELD_ITEM_TOOLTIP, (original) -> (ctx) -> {
            if (AutoHideHotbarConfig.showHeldItemTooltips) {
                original.extractRenderState(ctx);
            }
        });
        HudElementRegistry.replaceElement(VanillaHudElements.HOTBAR, (original) -> (ctx) -> {
            if (HotbarStateTracker.isHotbarActive() || AutoHideHotbarConfig.hotbarInactivityMode != AutoHideHotbarConfig.ElementInactivityMode.HIDE) {
                original.extractRenderState(ctx);
            }
        });
    }
}
