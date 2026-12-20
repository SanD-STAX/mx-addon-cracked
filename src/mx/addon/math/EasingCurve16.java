/*
 * [去混淆] 原类: a.a.a.a.b.a.q
 * [去混淆] 新类: mx.addon.math.EasingCurve16
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve16 {

    public double f(double progress) {
        return progress == 0.0 ? 0.0 : (progress == 1.0 ? 1.0 : (progress < 0.5 ? Math.pow(2.0, 20.0 * progress - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * progress + 10.0)) / 2.0));
    }

    static {
        NativeLoader.___(170, EasingCurve16.class);
        NativeRegistration.___170_10(EasingCurve16.class);
    }
}
