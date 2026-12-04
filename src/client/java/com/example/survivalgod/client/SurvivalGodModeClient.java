package com.example.survivalgod.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SurvivalGodModeClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("survivalgod", "general"));

    private static final KeyMapping TOGGLE_KEY = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.survivalgod.toggle", InputConstants.Type.KEYSYM,
                    InputConstants.KEY_ENTER, CATEGORY));

    private static volatile boolean enabled = true;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (TOGGLE_KEY.consumeClick()) {
                enabled = !enabled;
                if (client.player != null) {
                    String state = enabled ? "开启" : "关闭";
                    client.player.displayClientMessage(
                            Component.literal("[SurvivalGodMode] 客户端伤害事件过滤已" + state), true);
                }
            }
        });
    }

    public static boolean isEnabled() {
        return enabled;
    }
}
