/*
 * [去混淆] 原类: a.a.a.a.b.a.l
 * [去混淆] 新类: mx.addon.math.EasingCurve13
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve13 {

    public double f(double progress) {
        return progress < 0.5 ? 8.0 * Math.pow(progress, 4.0) : 1.0 - Math.pow(-2.0 * progress + 2.0, 4.0) / 2.0;
    }

    static {
        NativeLoader.___(102, EasingCurve13.class);
        NativeRegistration.___102_10(EasingCurve13.class);
    }
}
