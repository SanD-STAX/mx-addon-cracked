/*
 * [去混淆] 原类: a.a.a.b.a.a.i.J
 * [去混淆] 新类: mx.addon.module.ColorMode
 * [去混淆] 枚举语义名: ColorMode（设置标签: ColorMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum ColorMode {

    lo, ln, lp;

    private static ColorMode[] lq;

    public static boolean $skidonion$1858738378;

    static {
        NativeLoader.___(377, ColorMode.class);
        NativeRegistration.___377_40(ColorMode.class);
    }

    private static native Object bp(char var0);
}
