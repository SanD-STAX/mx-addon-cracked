/*
 * [去混淆] 原类: a.a.a.a.b.a.o
 * [去混淆] 新类: mx.addon.math.EasingAnimator
 * [去混淆] 运行语义名: EasingAnimator（helper；依据: wraps MathHelper02 and animates a(double target,long length,EasingFunction)）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EasingAnimator {

    public double b;

    public double c;

    private final AnimationTimer a = new AnimationTimer(0L);

    public double a(double target, long length, EasingFunction ease) {
        if (target != this.c) {
            this.b = this.b + (this.c - this.b) * this.a.g(ease);
            this.c = target;
            this.a.a();
        }
        this.a.d(length);
        return this.b + (this.c - this.b) * this.a.g(ease);
    }

    public EasingAnimator() {
        this.b = 0.0;
        this.c = 0.0;
    }

    static {
        NativeLoader.___(113, EasingAnimator.class);
        NativeRegistration.___113_20(EasingAnimator.class);
    }

    public void b() {
        this.b = 0.0;
        this.c = 0.0;
        this.a.a();
    }
}
