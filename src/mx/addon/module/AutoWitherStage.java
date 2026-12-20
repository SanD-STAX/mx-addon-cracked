/*
 * [去混淆] 原类: a.a.a.b.a.a.b.f
 * [去混淆] 新类: mx.addon.module.AutoWitherStage
 * [去混淆] 运行语义名: AutoWitherStage（module；依据: AutoWither setting enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoWitherStage {

    aK,
    aJ,
    aC,
    aI,
    aD,
    aE,
    aF,
    aH,
    aG;

    private static AutoWitherStage[] aL;

    public static boolean $skidonion$1517877950;

    static {
        NativeLoader.___(60, AutoWitherStage.class);
        NativeRegistration.___60_40(AutoWitherStage.class);
    }

    private static native Object x(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoWitherStage[] w();
}
