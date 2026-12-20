/*
 * [去混淆] 原类: a.a.a.a.b.a.h
 * [去混淆] 新类: mx.addon.math.EasingCurve11
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve11 {

    public double f(double progress) {
        return 1.0 - Math.sqrt(1.0 - Math.pow(progress, 2.0));
    }

    static {
        NativeLoader.___(67, EasingCurve11.class);
        NativeRegistration.___67_10(EasingCurve11.class);
    }
}
