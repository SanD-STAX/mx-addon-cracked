/*
 * [去混淆] 原类: a.a.a.a.b.a.d
 * [去混淆] 新类: mx.addon.math.EasingCurve09
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve09 {

    public double f(double progress) {
        return progress;
    }

    static {
        NativeLoader.___(26, EasingCurve09.class);
        NativeRegistration.___26_10(EasingCurve09.class);
    }
}
