/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aE
 * [去混淆] 新类: mx.addon.module.BurrowLagMode
 * [去混淆] 枚举语义名: BurrowLagMode（设置标签: LagMode, MoveLagMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum BurrowLagMode {

    mC,
    mB,
    mu,
    mA,
    mv,
    mw,
    mx,
    mz,
    my;

    private static BurrowLagMode[] mD;

    public static boolean $skidonion$1950624717;

    static {
        NativeLoader.___(411, BurrowLagMode.class);
        NativeRegistration.___411_40(BurrowLagMode.class);
    }

    private static native Object by(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.BurrowLagMode[] bx();
}
