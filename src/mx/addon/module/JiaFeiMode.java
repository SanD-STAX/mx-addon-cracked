/*
 * [去混淆] 原类: a.a.a.b.a.a.g.Z
 * [去混淆] 新类: mx.addon.module.JiaFeiMode
 * [去混淆] 枚举语义名: JiaFeiMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum JiaFeiMode {

    lb,
    lc,
    le,
    kY,
    kZ,
    la,
    ld;

    private static JiaFeiMode[] lf;

    public static boolean $skidonion$578378560;

    static {
        NativeLoader.___(372, JiaFeiMode.class);
        NativeRegistration.___372_40(JiaFeiMode.class);
    }

    private static native Object bm(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.JiaFeiMode[] bl();
}
