/*
 * [去混淆] 原类: a.a.a.b.a.a.d.w
 * [去混淆] 新类: mx.addon.module.MegaTPMode
 * [去混淆] 枚举语义名: MegaTPMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum MegaTPMode {

    kj, ki;

    private static MegaTPMode[] kk;

    public static boolean $skidonion$1771078412;

    static {
        NativeLoader.___(341, MegaTPMode.class);
        NativeRegistration.___341_40(MegaTPMode.class);
    }

    private static native Object bc(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MegaTPMode[] bb();
}
