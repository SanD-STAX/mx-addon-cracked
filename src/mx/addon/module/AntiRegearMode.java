/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aI
 * [去混淆] 新类: mx.addon.module.AntiRegearMode
 * [去混淆] 枚举语义名: AntiRegearMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AntiRegearMode {

    nd, nc, ne;

    private static AntiRegearMode[] nf;

    public static boolean $skidonion$764183767;

    static {
        NativeLoader.___(436, AntiRegearMode.class);
        NativeRegistration.___436_40(AntiRegearMode.class);
    }

    private static native Object bE(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiRegearMode[] bD();
}
