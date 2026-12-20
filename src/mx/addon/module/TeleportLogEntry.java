/*
 * [去混淆] 原类: a.a.a.b.a.a.d.f
 * [去混淆] 新类: mx.addon.module.TeleportLogEntry
 * [去混淆] 运行语义名: TeleportLogEntry（module；依据: TeleportLogger entry: Vec3 + CooldownTimer）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TeleportLogEntry {

    public final Vec3 g;

    public final mx.addon.math.CooldownTimer h;

    static {
        NativeLoader.___(40, TeleportLogEntry.class);
        NativeRegistration.___40_00(TeleportLogEntry.class);
    }

    @Override
    public final native int hashCode();

    @Override
    public final native boolean equals(Object o);

    public native mx.addon.math.CooldownTimer i();

    public TeleportLogEntry(Vec3 pos, mx.addon.math.CooldownTimer timer) {
        this.g = pos;
        this.h = timer;
    }

    public native boolean g();

    @Override
    public final native String toString();

    public native Vec3 h();
}
