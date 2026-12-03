package com.example.survivalgod;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ToggleImmunityPayload() implements CustomPacketPayload {
    public static final Type<ToggleImmunityPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("survivalgod", "toggle_immunity"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ToggleImmunityPayload> CODEC =
            StreamCodec.unit(new ToggleImmunityPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
