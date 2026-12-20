/*
 * [去混淆] 原类: a.a.a.b.a.a.g.x
 * [去混淆] 新类: mx.addon.module.HighJumpMode
 * [去混淆] 枚举语义名: HighJumpMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum HighJumpMode {

    fg, fh, ff, fi, fe;

    private static HighJumpMode[] fj;

    public static boolean $skidonion$823353784;

    static {
        NativeLoader.___(174, HighJumpMode.class);
        NativeRegistration.___174_40(HighJumpMode.class);
    }

    private static native Object af(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.HighJumpMode[] ae();
}
