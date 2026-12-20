/*
 * [去混淆] 原类: a.a.a.b.a.a.d.a
 * [去混淆] 新类: mx.addon.module.NoResourcePack
 * [去混淆] 真实模块名: NoResourcePack
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: NoResourcePack）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoResourcePack extends mx.addon.module.Module {

    private boolean b;

    public static NoResourcePack a;

    private int d;

    private boolean c;

    public static boolean $skidonion$892991245;

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent e) {
        if (e.o() instanceof ClientboundResourcePackPushPacket) {
            this.b = true;
            this.c = false;
            this.d = 0;
            e.p();
        }
    }

    public NoResourcePack() {
        super((String) "NoResourcePack", mx.addon.module.Category.Exploit);
        this.aU((String) "反资源包");
        a = this;
    }

    static {
        NativeLoader.___(4, NoResourcePack.class);
        NativeRegistration.___4_20(NoResourcePack.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.b) {
            this.d++;
            if (this.d > 15 && !this.c) {
                Bh.getConnection().send(new ServerboundResourcePackPacket(Bh.player.getUUID(), Action.ACCEPTED));
                this.c = true;
            }
            if (this.d > 40) {
                Bh.getConnection().send(new ServerboundResourcePackPacket(Bh.player.getUUID(), Action.SUCCESSFULLY_LOADED));
                this.b = false;
            }
        }
    }

    private static native Object v(char var0);
}
