/*
 * [去混淆] 原类: a.a.a.a.b.a.m
 * [去混淆] 新类: mx.addon.math.EasingCurve14
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve14 {

    public double f(double progress) {
        return Math.pow(progress, 4.0);
    }

    static {
        NativeLoader.___(105, EasingCurve14.class);
        NativeRegistration.___105_10(EasingCurve14.class);
    }
}
