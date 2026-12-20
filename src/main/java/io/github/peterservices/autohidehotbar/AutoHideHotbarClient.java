package io.github.peterservices.autohidehotbar;

import eu.midnightdust.lib.config.MidnightConfig;
import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
//? if fabric {
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
//?} elif neoforge {
/*import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
*///?}

//? if fabric {
public final class AutoHideHotbarClient implements ClientModInitializer {
    public void onInitializeClient() {
        MidnightConfig.register("autohidehotbar", AutoHideHotbarConfig.class);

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
//?} elif neoforge {
/*@EventBusSubscriber(modid = "autohidehotbar")
public final class AutoHideHotbarClient {
    @SubscribeEvent
    public static void onInitialize(FMLCommonSetupEvent event) {
        MidnightConfig.register("autohidehotbar", AutoHideHotbarConfig.class);
    }

    @SubscribeEvent
    public static void onRenderHudLayer(RenderHudLayerEvent.Pre event) {
        Identifier id = event.getName();

        if (id.equals(VanillaHudLayers.SELECTED_ITEM_NAME)) {
            if (!AutoHideHotbarConfig.showHeldItemTooltips) {
                event.setCanceled(true);
            }
        } else if (id.equals(VanillaHudLayers.HOTBAR)) {
            if (!HotbarStateTracker.isHotbarActive() && AutoHideHotbarConfig.hotbarInactivityMode == AutoHideHotbarConfig.ElementInactivityMode.HIDE) {
                event.setCanceled(true);
            }
        }
    }
}
*///?}
