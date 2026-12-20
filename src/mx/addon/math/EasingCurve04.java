/*
 * [去混淆] 原类: a.a.a.a.b.a.D
 * [去混淆] 新类: mx.addon.math.EasingCurve04
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve04 {

    public double f(double progress) {
        return 1.0 - Math.pow(1.0 - progress, 3.0);
    }

    static {
        NativeLoader.___(355, EasingCurve04.class);
        NativeRegistration.___355_10(EasingCurve04.class);
    }
}
