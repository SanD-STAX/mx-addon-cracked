/*
 * [去混淆] 原类: a.a.a.b.a.a.b.p
 * [去混淆] 新类: mx.addon.module.AutoLogMode
 * [去混淆] 枚举语义名: AutoLogMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoLogMode {

    gi, gh, gj;

    private static AutoLogMode[] gk;

    public static boolean $skidonion$1375757172;

    static {
        NativeLoader.___(198, AutoLogMode.class);
        NativeRegistration.___198_40(AutoLogMode.class);
    }

    private static native Object ao(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoLogMode[] an();
}
