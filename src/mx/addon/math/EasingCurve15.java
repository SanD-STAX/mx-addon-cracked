/*
 * [去混淆] 原类: a.a.a.a.b.a.p
 * [去混淆] 新类: mx.addon.math.EasingCurve15
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve15 {

    public double f(double progress) {
        return progress < 0.5 ? 8.0 * Math.pow(progress, 4.0) : 1.0 - Math.pow(-2.0 * progress + 2.0, 4.0) / 2.0;
    }

    static {
        NativeLoader.___(135, EasingCurve15.class);
        NativeRegistration.___135_10(EasingCurve15.class);
    }
}
