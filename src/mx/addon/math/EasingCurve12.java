/*
 * [去混淆] 原类: a.a.a.a.b.a.i
 * [去混淆] 新类: mx.addon.math.EasingCurve12
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve12 {

    public double f(double progress) {
        if (progress < 0.36363636363636365) {
            return 7.5625 * progress * progress;
        } else if (progress < 0.7272727272727273) {
            double var5;
            return 7.5625 * (var5 = progress - 0.5454545454545454) * var5 + 0.75;
        } else {
            double var3;
            double var4;
            return progress < 0.9090909090909091 ? 7.5625 * (var3 = progress - 0.8181818181818182) * var3 + 0.9375 : 7.5625 * (var4 = progress - 0.9545454545454546) * var4 + 0.984375;
        }
    }

    static {
        NativeLoader.___(80, EasingCurve12.class);
        NativeRegistration.___80_10(EasingCurve12.class);
    }
}
