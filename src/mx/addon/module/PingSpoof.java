/*
 * [去混淆] 原类: a.a.a.b.a.a.d.B
 * [去混淆] 新类: mx.addon.module.PingSpoof
 * [去混淆] 真实模块名: PingSpoof
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: PingSpoof）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PingSpoof extends mx.addon.module.Module {

    final CopyOnWriteArrayList UZ = new CopyOnWriteArrayList();

    public final mx.addon.setting.DoubleSetting spoof = this.bz(new mx.addon.setting.DoubleSetting((String) "Spoof", 500.0, 0.0, 5000.0, 1.0).X((String) "ms"));

    public static boolean $skidonion$314362318;

    static {
        NativeLoader.___(449, PingSpoof.class);
        NativeRegistration.___449_00(PingSpoof.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.ce();
    }

    @Override
    public void M(PoseStack matrixStack) {
        this.ce();
    }

    public native void ce();

    public PingSpoof() {
        super((String) "PingSpoof", mx.addon.module.Category.Exploit);
        this.aU((String) "延迟欺骗");
    }

    @Override
    public void bt() {
        this.UZ.clear();
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (!bG()) {
            if (event.o() instanceof ClientboundPingPacket || event.o() instanceof ClientboundKeepAlivePacket) {
                this.UZ.add(new PingSpoofEntry(this, event.o()));
                event.p();
            }
        }
    }

    @Override
    public void z() {
        if (bG()) {
            this.UZ.clear();
        } else {
            for (PingSpoofEntry var2 : (java.lang.Iterable<PingSpoofEntry>) (this.UZ)) {
                var2.b();
            }
        }
    }

    public static native Object a(char var0);
}
