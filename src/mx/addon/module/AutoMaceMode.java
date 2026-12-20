/*
 * [去混淆] 原类: a.a.a.b.a.a.a.y
 * [去混淆] 新类: mx.addon.module.AutoMaceMode
 * [去混淆] 枚举语义名: AutoMaceMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoMaceMode {

    pd,
    pc,
    pg,
    pf,
    pe,
    ph,
    pb,
    pa;

    private static AutoMaceMode[] pi;

    public static boolean $skidonion$2109009654;

    static {
        NativeLoader.___(475, AutoMaceMode.class);
        NativeRegistration.___475_40(AutoMaceMode.class);
    }

    private static native Object bW(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoMaceMode[] bV();
}
