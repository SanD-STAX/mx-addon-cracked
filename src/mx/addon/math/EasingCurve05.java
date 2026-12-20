/*
 * [去混淆] 原类: a.a.a.a.b.a.E
 * [去混淆] 新类: mx.addon.math.EasingCurve05
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve05 {

    public double f(double progress) {
        return 1.0 - (1.0 - progress) * (1.0 - progress);
    }

    static {
        NativeLoader.___(357, EasingCurve05.class);
        NativeRegistration.___357_10(EasingCurve05.class);
    }
}
