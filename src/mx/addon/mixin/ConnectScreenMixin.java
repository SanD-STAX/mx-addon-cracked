/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.pl
 * [去混淆] 新类: mx.addon.mixin.ConnectScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/ConnectScreen
 */
package mx.addon.mixin;

import mx.addon.event.ServerConnectEvent;
import mx.addon.MxAddon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ConnectScreen.class })
public abstract class ConnectScreenMixin {

    @Inject(method = { "Lnet/minecraft/client/gui/screens/ConnectScreen;startConnecting(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;ZLnet/minecraft/client/multiplayer/TransferState;)V" }, at = { @At("HEAD") })
    private static void tryConnectEvent(Screen screen, Minecraft client, ServerAddress address, ServerData info, boolean quickPlay, TransferState cookieStorage, CallbackInfo ci) {
        MxAddon.e.b(ServerConnectEvent.a(address, info));
    }

    @Inject(method = { "Lnet/minecraft/client/gui/screens/ConnectScreen;connect(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;Lnet/minecraft/client/multiplayer/TransferState;)V" }, at = { @At("HEAD") })
    private void tryConnectEvent(Minecraft client, ServerAddress address, ServerData info, TransferState cookieStorage, CallbackInfo ci) {
        MxAddon.e.b(ServerConnectEvent.a(address, info));
    }
}
