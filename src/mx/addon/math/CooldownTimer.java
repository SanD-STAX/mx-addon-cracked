/*
 * [去混淆] 原类: a.a.a.a.b.a.b
 * [去混淆] 新类: mx.addon.math.CooldownTimer
 * [去混淆] 运行语义名: CooldownTimer（helper；依据: cooldown methods d(double)/e(double)/f(int)/g(long)/h(long)）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CooldownTimer {

    private long a = -1L;

    public boolean h(long ms) {
        return ms <= 0L || System.currentTimeMillis() - this.a >= ms;
    }

    static {
        NativeLoader.___(9, CooldownTimer.class);
        NativeRegistration.___9_10(CooldownTimer.class);
    }

    public void g(long ms) {
        this.a = System.currentTimeMillis() - ms;
    }

    public CooldownTimer() {
        this.a();
    }

    public boolean f(int ticks) {
        return this.h(ticks * 50L);
    }

    public void a() {
        this.a = System.currentTimeMillis();
    }

    public long b() {
        return System.currentTimeMillis() - this.a;
    }

    public long c() {
        return System.currentTimeMillis() - this.a;
    }

    public boolean e(double ms) {
        return this.h((long) ms);
    }

    public boolean d(double s) {
        return this.h((long) s * 1000L);
    }
}
