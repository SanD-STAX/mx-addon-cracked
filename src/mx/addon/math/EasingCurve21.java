/*
 * [去混淆] 原类: a.a.a.a.b.a.y
 * [去混淆] 新类: mx.addon.math.EasingCurve21
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve21 {

    public double f(double progress) {
        return Math.pow(progress, 2.0);
    }

    static {
        NativeLoader.___(306, EasingCurve21.class);
        NativeRegistration.___306_10(EasingCurve21.class);
    }
}
