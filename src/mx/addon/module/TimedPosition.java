/*
 * [去混淆] 原类: a.a.a.b.a.a.b.k
 * [去混淆] 新类: mx.addon.module.TimedPosition
 * [去混淆] 运行语义名: TimedPosition（module；依据: immutable x/y/z + timestamp record used by module helpers）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TimedPosition {

    public final double b;

    public final double a;

    public final long d;

    public final double c;

    public TimedPosition(double x, double y, double z, long timestamp) {
        this.a = x;
        this.b = y;
        this.c = z;
        this.d = timestamp;
    }

    static {
        NativeLoader.___(119, TimedPosition.class);
        NativeRegistration.___119_10(TimedPosition.class);
    }
}
