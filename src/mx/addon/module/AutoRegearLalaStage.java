/*
 * [去混淆] 原类: a.a.a.b.a.a.h.al
 * [去混淆] 新类: mx.addon.module.AutoRegearLalaStage
 * [去混淆] 运行语义名: AutoRegearLalaStage（module；依据: AutoRegearLala state enum (field eR)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoRegearLalaStage {

    kc,
    kb,
    jU,
    ka,
    jV,
    jW,
    jX,
    jZ,
    jY;

    private static AutoRegearLalaStage[] kd;

    public static boolean $skidonion$344659102;

    static {
        NativeLoader.___(330, AutoRegearLalaStage.class);
        NativeRegistration.___330_40(AutoRegearLalaStage.class);
    }

    private static native Object ba(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoRegearLalaStage[] aZ();
}
