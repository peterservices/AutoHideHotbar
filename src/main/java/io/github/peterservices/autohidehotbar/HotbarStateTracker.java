package io.github.peterservices.autohidehotbar;

import io.github.peterservices.autohidehotbar.config.AutoHideHotbarConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;

import java.util.Arrays;

public class HotbarStateTracker {
    private static int lastSlot = -1;
    private static long lastChangeTime = 0L;
    private static Item[] lastHotbarItems = new Item[9];

    public static void tick(Minecraft client) {
        LocalPlayer player = client.player;
        if (player != null) {
            int current = player.getInventory().getSelectedSlot();
            if (current != lastSlot) {
                lastSlot = current;
                lastChangeTime = System.currentTimeMillis();
            }

            Item[] hotbarItems = getHotbarItems(player);
            if (!Arrays.equals(hotbarItems, lastHotbarItems)) {
                lastHotbarItems = hotbarItems;
                lastChangeTime = System.currentTimeMillis();
            }
        }
    }

    public static boolean isHotbarActive() {
        return System.currentTimeMillis() - lastChangeTime < AutoHideHotbarConfig.hotbarActiveMilliseconds;
    }

    private static Item[] getHotbarItems(LocalPlayer player) {
        Item[] hotbarItems = new Item[9];
        for (int i = 0; i < 9; i++) {
            hotbarItems[i] = player.getInventory().getItem(i).getItem();
        }
        return hotbarItems;
    }
}
