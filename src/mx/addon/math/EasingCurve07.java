/*
 * [去混淆] 原类: a.a.a.a.b.a.G
 * [去混淆] 新类: mx.addon.math.EasingCurve07
 * [去混淆] 角色: 缓动曲线实现
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EasingCurve07 {

    public double f(double progress) {
        return progress < 0.5 ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * progress, 2.0))) / 2.0 : (Math.sqrt(1.0 - Math.pow(-2.0 * progress + 2.0, 2.0)) + 1.0) / 2.0;
    }

    static {
        NativeLoader.___(385, EasingCurve07.class);
        NativeRegistration.___385_10(EasingCurve07.class);
    }
}
