package io.github.peterservices.autohidehotbar;

import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import dev.architectury.event.events.client.ClientTickEvent;
import eu.midnightdust.lib.config.MidnightConfig;

public interface AutoHideHotbarClientInterface {
    static void initClient() {
        MidnightConfig.register("autohidehotbar", AutoHideHotbarConfig.class);
        ClientTickEvent.CLIENT_POST.register(HotbarStateTracker::tick);
        ClientTickEvent.CLIENT_POST.register(StatChangeTracker::tick);
    }
}
