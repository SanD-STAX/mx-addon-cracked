/*
 * [去混淆] 原类: a.a.a.a.b.a.F
 * [去混淆] 新类: mx.addon.math.EasingCurve06
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve06 {

    public double f(double progress) {
        return 1.0 - Math.pow(1.0 - progress, 5.0);
    }

    static {
        NativeLoader.___(383, EasingCurve06.class);
        NativeRegistration.___383_10(EasingCurve06.class);
    }
}
