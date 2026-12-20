/*
 * [去混淆] 原类: a.a.a.b.a.a.d.g
 * [去混淆] 新类: mx.addon.module.InfiniteTrident
 * [去混淆] 真实模块名: InfiniteTrident
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: InfiniteTrident）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.PacketSendPostEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class InfiniteTrident extends mx.addon.module.Module {

    public static boolean $skidonion$286294713;

    @EventSubscribe(c = 201)
    private void gW(PacketSendEvent event) {
        Packet var2 = event.o();
        if (var2 instanceof ServerboundPlayerActionPacket && ((ServerboundPlayerActionPacket) var2).getAction() == Action.RELEASE_USE_ITEM) {
            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 3, Bh.player.getInventory().selected, ClickType.SWAP, Bh.player);
        }
    }

    public InfiniteTrident() {
        super((String) "InfiniteTrident", mx.addon.module.Category.Exploit);
        this.aU((String) "无限三叉戟");
    }

    static {
        NativeLoader.___(63, InfiniteTrident.class);
        NativeRegistration.___63_20(InfiniteTrident.class);
    }

    @EventSubscribe(c = 201)
    private void gX(PacketSendPostEvent event) {
        Packet var2 = event.o();
        if (var2 instanceof ServerboundPlayerActionPacket && ((ServerboundPlayerActionPacket) var2).getAction() == Action.RELEASE_USE_ITEM) {
            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 3, Bh.player.getInventory().selected, ClickType.SWAP, Bh.player);
        }
    }

    private static native Object gY(char var0);
}
