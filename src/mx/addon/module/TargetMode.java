/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aU
 * [去混淆] 新类: mx.addon.module.TargetMode
 * [去混淆] 枚举语义名: TargetMode（设置标签: TargetMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum TargetMode {

    pk, pj;

    private static TargetMode[] pl;

    public static boolean $skidonion$1403865378;

    static {
        NativeLoader.___(477, TargetMode.class);
        NativeRegistration.___477_40(TargetMode.class);
    }

    private static native Object bX(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.TargetMode[] bW();
}
