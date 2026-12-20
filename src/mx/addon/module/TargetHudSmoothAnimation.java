/*
 * [去混淆] 原类: a.a.a.b.a.a.e.u
 * [去混淆] 新类: mx.addon.module.TargetHudSmoothAnimation
 * [去混淆] 运行语义名: TargetHudSmoothAnimation（module；依据: TargetHud smooth step/spring interpolation helper）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TargetHudSmoothAnimation {

    private int f;

    private double c;

    private double d;

    private final int b;

    private int e;

    public static Minecraft a;

    static {
        NativeLoader.___(472, TargetHudSmoothAnimation.class);
        NativeRegistration.___472_00(TargetHudSmoothAnimation.class);
    }

    public static double b(double value) {
        return Math.sqrt(1.0 - Math.pow(value - 1.0, 2.0));
    }

    public void c(double value) {
        if (value != this.d) {
            this.e = 0;
            this.f = 0;
            this.c = this.d;
            this.d = value;
        }
    }

    public TargetHudSmoothAnimation(int maxTicks) {
        this.b = maxTicks;
    }

    public TargetHudSmoothAnimation() {
        this(5);
    }

    public void a() {
        this.e = this.f;
        this.f = Mth.clamp(this.f + 1, 0, this.b);
    }

    public double d() {
        double var1 = this.d - this.c;
        double var3 = b((double) (this.e + (this.f - this.e) * mx.addon.render.WorldRenderHelper.Dz()) / this.b);
        return this.c + var1 * var3;
    }
}
