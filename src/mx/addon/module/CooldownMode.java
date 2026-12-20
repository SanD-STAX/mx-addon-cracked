/*
 * [去混淆] 原类: a.a.a.b.a.a.h.c
 * [去混淆] 新类: mx.addon.module.CooldownMode
 * [去混淆] 枚举语义名: CooldownMode（设置标签: CooldownMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum CooldownMode {

    F, E;

    private static CooldownMode[] G;

    public static boolean $skidonion$591807438;

    static {
        NativeLoader.___(19, CooldownMode.class);
        NativeRegistration.___19_40(CooldownMode.class);
    }

    private static native Object l(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.CooldownMode[] k();
}
