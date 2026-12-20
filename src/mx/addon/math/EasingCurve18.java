/*
 * [去混淆] 原类: a.a.a.a.b.a.s
 * [去混淆] 新类: mx.addon.math.EasingCurve18
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve18 {

    public double f(double progress) {
        return Math.sqrt(1.0 - Math.pow(progress - 1.0, 2.0));
    }

    static {
        NativeLoader.___(221, EasingCurve18.class);
        NativeRegistration.___221_10(EasingCurve18.class);
    }
}
