/*
 * [去混淆] 原类: a.a.a.a.b.a.B
 * [去混淆] 新类: mx.addon.math.EasingCurve02
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve02 {

    public double f(double progress) {
        return progress < 0.5 ? 16.0 * Math.pow(progress, 5.0) : 1.0 - Math.pow(-2.0 * progress + 2.0, 5.0) / 2.0;
    }

    static {
        NativeLoader.___(347, EasingCurve02.class);
        NativeRegistration.___347_10(EasingCurve02.class);
    }
}
