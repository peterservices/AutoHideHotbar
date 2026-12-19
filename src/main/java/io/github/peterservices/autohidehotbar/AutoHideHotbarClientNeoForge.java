package io.github.peterservices.autohidehotbar;

import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;

@EventBusSubscriber(modid = "autohidehotbar")
public final class AutoHideHotbarClientNeoForge implements AutoHideHotbarClientInterface {
    @SubscribeEvent
    public static void onInitialize(FMLCommonSetupEvent event) {
        AutoHideHotbarClientInterface.initClient();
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
