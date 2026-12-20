/*
 * [去混淆] 原类: a.a.a.a.b.a.A
 * [去混淆] 新类: mx.addon.math.EasingCurve01
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve01 {

    public double f(double progress) {
        return Math.pow(progress, 5.0);
    }

    static {
        NativeLoader.___(332, EasingCurve01.class);
        NativeRegistration.___332_10(EasingCurve01.class);
    }
}
