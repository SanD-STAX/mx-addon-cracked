/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.NotebotSignMixin
 * [去混淆] 新类: mx.addon.mixin.AbstractSignEditScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/inventory/AbstractSignEditScreen
 */
package mx.addon.mixin;

import mx.addon.module.AutoSign;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = { AbstractSignEditScreen.class }, priority = 1100)
public class AbstractSignEditScreenMixin {

    @Redirect(method = { "Lnet/minecraft/client/gui/screens/inventory/AbstractSignEditScreen;removed()V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"))
    private void notebotReplaceSignPacket(ClientPacketListener handler, Packet packet) {
        AutoSign var3 = AutoSign.OA;
        if (var3 != null && !var3.bc() && packet instanceof ServerboundSignUpdatePacket var4) {
            String[] var5 = var4.getLines();
            if (var5 != null && var5.length >= 4) {
                String[] var6 = var3.Ep(var5);
                if (var6 != null && var6.length >= 4 && var6 != var5) {
                    try {
                        handler.send(new ServerboundSignUpdatePacket(var4.getPos(), var4.isFrontText(), safe(var6[0]), safe(var6[1]), safe(var6[2]), safe(var6[3])));
                    } finally {
                        var3.Eq();
                    }
                } else {
                    handler.send(packet);
                }
            } else {
                handler.send(packet);
            }
        } else {
            handler.send(packet);
        }
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}
