/*
 * [去混淆] 原类: a.a.a.b.a.a.d.t
 * [去混淆] 新类: mx.addon.module.PingSpoofEntry
 * [去混淆] 运行语义名: PingSpoofEntry（module；依据: PingSpoof packet/timer entry）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.network.protocol.Packet;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PingSpoofEntry {

    final int b;

    private final mx.addon.math.CooldownTimer c;

    final Packet a;

    public native boolean a();

    public PingSpoofEntry(PingSpoof pingSpoof, Packet p) {
        this.a = p;
        this.c = new mx.addon.math.CooldownTimer();
        this.b = pingSpoof.spoof.Q();
    }

    static {
        NativeLoader.___(285, PingSpoofEntry.class);
        NativeRegistration.___285_20(PingSpoofEntry.class);
    }

    public native void b();
}
