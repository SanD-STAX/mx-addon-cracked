/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.vg
 * [去混淆] 新类: mx.addon.mixin.ConnectionMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/network/Connection
 */
package mx.addon.mixin;

import mx.addon.event.PacketSendEvent;
import mx.addon.event.PacketReceiveEvent;
import mx.addon.module.AutoSpear;
import mx.addon.module.ClientSetting;
import mx.addon.manager.CommandManager;
import mx.addon.MxAddon;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.TimeoutException;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.SkipPacketException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.PacketSendListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ Connection.class })
public class ConnectionMixin {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/network/Connection;genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V" }, cancellable = true)
    private static void onHandlePacket(Packet packet, PacketListener listener, CallbackInfo ci) {
        PacketReceiveEvent var3 = new PacketReceiveEvent(packet);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }

    @Inject(method = { "send(Lnet/minecraft/network/protocol/Packet;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onSendPacketPre(Packet packet, CallbackInfo info) {
        if (packet instanceof ServerboundInteractPacket var3 && mx.addon.compat.InteractPacketFilter.b(var3)) {
            info.cancel();
        } else {
            PacketSendEvent var4 = new PacketSendEvent(packet);
            MxAddon.e.b(var4);
            if (var4.q()) {
                info.cancel();
            }
        }
    }

    @Inject(method = { "send(Lnet/minecraft/network/protocol/Packet;)V" }, at = { @At("RETURN") })
    private void onSendPacketPost(Packet packet, CallbackInfo info) {
        mx.addon.event.PacketSendPostEvent var3 = new mx.addon.event.PacketSendPostEvent(packet);
        MxAddon.e.b(var3);
    }

    @Inject(method = { "Lnet/minecraft/network/Connection;sendPacket(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketSendListener;Z)V" }, at = { @At("HEAD") })
    private void onSendImmediately(Packet packet, PacketSendListener callbacks, boolean flush, CallbackInfo info) {
        AutoSpear.Bq(packet);
    }

    @Inject(method = { "Lnet/minecraft/network/Connection;exceptionCaught(Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void exceptionCaught(ChannelHandlerContext context, Throwable throwable, CallbackInfo ci) {
        if (!(throwable instanceof TimeoutException) && !(throwable instanceof SkipPacketException) && ClientSetting.Xp.caughtException.u()) {
            if (ClientSetting.Xp.log.u()) {
                CommandManager.bm("§4Caught exception §7" + throwable.getMessage());
            }
            ci.cancel();
        }
    }
}
