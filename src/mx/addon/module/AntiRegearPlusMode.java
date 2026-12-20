/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ab
 * [去混淆] 新类: mx.addon.module.AntiRegearPlusMode
 * [去混淆] 枚举语义名: AntiRegearPlusMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AntiRegearPlusMode {

    ix, iw;

    private static AntiRegearPlusMode[] iy;

    public static boolean $skidonion$1944712017;

    static {
        NativeLoader.___(271, AntiRegearPlusMode.class);
        NativeRegistration.___271_40(AntiRegearPlusMode.class);
    }

    private static native Object aI(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiRegearPlusMode[] aH();
}
