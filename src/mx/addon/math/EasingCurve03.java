/*
 * [去混淆] 原类: a.a.a.a.b.a.C
 * [去混淆] 新类: mx.addon.math.EasingCurve03
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve03 {

    public double f(double progress) {
        return progress < 0.5 ? 4.0 * Math.pow(progress, 3.0) : 1.0 - Math.pow(-2.0 * progress + 2.0, 3.0) / 2.0;
    }

    static {
        NativeLoader.___(353, EasingCurve03.class);
        NativeRegistration.___353_10(EasingCurve03.class);
    }
}
