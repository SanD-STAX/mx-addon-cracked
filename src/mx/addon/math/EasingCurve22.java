/*
 * [去混淆] 原类: a.a.a.a.b.a.z
 * [去混淆] 新类: mx.addon.math.EasingCurve22
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve22 {

    public double f(double progress) {
        return Math.sin(progress * Math.PI / 2.0);
    }

    static {
        NativeLoader.___(331, EasingCurve22.class);
        NativeRegistration.___331_10(EasingCurve22.class);
    }
}
