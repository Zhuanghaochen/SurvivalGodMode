package com.example.survivalgod.mixin;

import com.example.survivalgod.client.SurvivalGodModeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Filters only the client-side damage event notification.
 * The server has already decided whether damage occurred; this cannot undo it.
 */
@Mixin(ClientboundDamageEventPacket.class)
public abstract class DamagePacketMixin {
    @Inject(
            method = "handle(Lnet/minecraft/network/protocol/game/ClientGamePacketListener;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void survivalgod$filterSelectedDamage(ClientGamePacketListener listener, CallbackInfo ci) {
        if (!SurvivalGodModeClient.isEnabled()) {
            return;
        }

        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null) {
            return;
        }

        ClientboundDamageEventPacket packet = (ClientboundDamageEventPacket) (Object) this;
        if (packet.entityId() != client.player.getId()) {
            return;
        }

        DamageSource source = packet.getSource(client.level);
        boolean causedByPlayer = source.getEntity() instanceof Player;
        boolean explosion = source.is(DamageTypeTags.IS_EXPLOSION);

        if (causedByPlayer || explosion) {
            ci.cancel();
        }
    }
}
