/*
 * [去混淆] 原类: a.a.a.b.a.a.e.q
 * [去混淆] 新类: mx.addon.module.TargetHudBackAnimation
 * [去混淆] 运行语义名: TargetHudBackAnimation（module；依据: TargetHud easeOutBack animation (constants 1.70158/2.70158)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TargetHudBackAnimation {

    private int b;

    private int a;

    public static Minecraft d;

    private final int c;

    static {
        NativeLoader.___(389, TargetHudBackAnimation.class);
        NativeRegistration.___389_00(TargetHudBackAnimation.class);
    }

    public static double a(double value) {
        double var2 = 1.70158;
        double var4 = 2.70158;
        return 1.0 + var4 * Math.pow(value - 1.0, 3.0) + var2 * Math.pow(value - 1.0, 2.0);
    }

    public void b(boolean update) {
        this.a = this.b;
        this.b = Mth.clamp(this.b + (update ? 1 : -1), 0, this.c);
    }

    public TargetHudBackAnimation() {
        this(10);
    }

    public double c() {
        return a((this.a + (this.b - this.a) * mx.addon.render.WorldRenderHelper.Dz()) / this.c);
    }

    public TargetHudBackAnimation(int maxTick) {
        this.c = maxTick;
    }
}
