/*
 * [去混淆] 原类: a.a.a.a.b.a.u
 * [去混淆] 新类: mx.addon.math.EasingCurve19
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve19 {

    public double f(double progress) {
        double var3 = 1.70158;
        double var5 = var3 + 1.0;
        return 1.0 + var5 * Math.pow(progress - 1.0, 3.0) + var3 * Math.pow(progress - 1.0, 2.0);
    }

    static {
        NativeLoader.___(229, EasingCurve19.class);
        NativeRegistration.___229_10(EasingCurve19.class);
    }
}
