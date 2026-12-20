/*
 * [去混淆] 原类: a.a.a.a.b.a.c
 * [去混淆] 新类: mx.addon.math.EasingCurve08
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve08 {

    public double f(double progress) {
        return Math.pow(progress, 3.0);
    }

    static {
        NativeLoader.___(16, EasingCurve08.class);
        NativeRegistration.___16_10(EasingCurve08.class);
    }
}
