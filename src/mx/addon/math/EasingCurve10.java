/*
 * [去混淆] 原类: a.a.a.a.b.a.g
 * [去混淆] 新类: mx.addon.math.EasingCurve10
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve10 {

    public double f(double progress) {
        return -(Math.cos(Math.PI * progress) - 1.0) / 2.0;
    }

    static {
        NativeLoader.___(54, EasingCurve10.class);
        NativeRegistration.___54_10(EasingCurve10.class);
    }
}
