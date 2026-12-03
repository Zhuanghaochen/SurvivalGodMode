package com.example.survivalgod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class SurvivalGodMode implements ModInitializer {
    private static final Set<UUID> IMMUNE_PLAYERS = ConcurrentHashMap.newKeySet();

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(ToggleImmunityPayload.TYPE, ToggleImmunityPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ToggleImmunityPayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                UUID id = player.getUUID();
                boolean enabled;
                if (IMMUNE_PLAYERS.remove(id)) {
                    enabled = false;
                } else {
                    IMMUNE_PLAYERS.add(id);
                    enabled = true;
                }
                player.displayClientMessage(Component.literal(
                        enabled ? "§a[锁血] 伤害免疫：已开启" : "§c[锁血] 伤害免疫：已关闭"), true);
            });
        });

        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (!(entity instanceof ServerPlayer player)) return true;
            if (player.isCreative() || player.isSpectator()) return true;
            return !IMMUNE_PLAYERS.contains(player.getUUID());
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                IMMUNE_PLAYERS.remove(handler.player.getUUID()));
    }
}
