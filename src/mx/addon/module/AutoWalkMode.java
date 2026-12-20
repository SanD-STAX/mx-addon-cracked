/*
 * [去混淆] 原类: a.a.a.b.a.a.g.L
 * [去混淆] 新类: mx.addon.module.AutoWalkMode
 * [去混淆] 枚举语义名: AutoWalkMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoWalkMode {

    iE, iD;

    private static AutoWalkMode[] iF;

    public static boolean $skidonion$1910819728;

    static {
        NativeLoader.___(274, AutoWalkMode.class);
        NativeRegistration.___274_40(AutoWalkMode.class);
    }

    private static native Object aK(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoWalkMode[] aJ();
}
