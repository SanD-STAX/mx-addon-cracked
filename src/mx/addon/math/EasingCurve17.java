/*
 * [去混淆] 原类: a.a.a.a.b.a.r
 * [去混淆] 新类: mx.addon.math.EasingCurve17
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve17 {

    public double f(double progress) {
        return 1.0 - Math.pow(1.0 - progress, 4.0);
    }

    static {
        NativeLoader.___(178, EasingCurve17.class);
        NativeRegistration.___178_10(EasingCurve17.class);
    }
}
