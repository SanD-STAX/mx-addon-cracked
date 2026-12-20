/*
 * [去混淆] 原类: a.a.a.b.a.a.c.z
 * [去混淆] 新类: mx.addon.module.PacketEat
 * [去混淆] 真实模块名: PacketEat
 * [去混淆] 角色: Player 分类模块类（真实模块名: PacketEat）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketEat extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting deSync = this.bA(new mx.addon.setting.BooleanSetting((String) "DeSync", false));

    private final mx.addon.setting.BooleanSetting noRelease = this.bA(new mx.addon.setting.BooleanSetting((String) "NoRelease", true));

    public static PacketEat Wg;

    public static boolean $skidonion$16765667;

    @EventSubscribe
    public void la(PacketSendEvent event) {
        Packet var2;
        if (this.noRelease.u() && (var2 = event.o()) instanceof ServerboundPlayerActionPacket && ((ServerboundPlayerActionPacket) var2).getAction() == Action.RELEASE_USE_ITEM && Bh.player.getUseItem().getItem().components().has(DataComponents.FOOD)) {
            event.p();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.deSync.u() && mx.addon.nativebridge.NativeBridge02.bH() && Bh.player.getUseItem().getItem().components().has(DataComponents.FOOD)) {
            mx.addon.module.Module.bI(id -> new ServerboundUseItemPacket(Bh.player.getUsedItemHand(), id, MxAddon.m.CM(), MxAddon.m.CO()));
        }
    }

    public PacketEat() {
        super((String) "PacketEat", mx.addon.module.Category.Player);
        this.aU((String) "发包进食");
        Wg = this;
    }

    static {
        NativeLoader.___(458, PacketEat.class);
        NativeRegistration.___458_40(PacketEat.class);
    }

    private static native Object a(char var0);
}
