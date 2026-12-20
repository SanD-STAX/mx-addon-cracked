/*
 * [去混淆] 原类: a.a.a.a.b.a.I
 * [去混淆] 新类: mx.addon.math.AnimationTimer
 * [去混淆] 运行语义名: AnimationTimer（helper；依据: Timer fields/methods d(long), a(), g(EasingFunction); used by MathHelper10/MathHelper05）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AnimationTimer {

    public long a;

    private long b;

    protected long c() {
        return System.currentTimeMillis() - this.b;
    }

    public boolean b() {
        return this.c() >= this.a;
    }

    public double f() {
        return 1.0 - (1.0 - this.e()) * (1.0 - this.e());
    }

    public double e() {
        return this.b() ? 1.0 : (double) this.c() / this.a;
    }

    public void d(long length) {
        this.a = length;
    }

    public double g(EasingFunction easing) {
        return easing.f(this.e());
    }

    static {
        NativeLoader.___(421, AnimationTimer.class);
        NativeRegistration.___421_60(AnimationTimer.class);
    }

    public void a() {
        this.b = System.currentTimeMillis();
    }

    public AnimationTimer(long ms) {
        this.a = ms;
        this.a();
    }
}
