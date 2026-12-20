/*
 * [去混淆] 原类: a.a.a.a.b.a.v
 * [去混淆] 新类: mx.addon.math.EasingCurve20
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve20 {

    public double f(double progress) {
        return progress < 0.5 ? Math.pow(2.0 * progress, 2.0) * (7.189819 * progress - 2.5949095) / 2.0 : (Math.pow(2.0 * progress - 2.0, 2.0) * (3.5949095 * (progress * 2.0 - 2.0) + 2.5949095) + 2.0) / 2.0;
    }

    static {
        NativeLoader.___(233, EasingCurve20.class);
        NativeRegistration.___233_10(EasingCurve20.class);
    }
}
