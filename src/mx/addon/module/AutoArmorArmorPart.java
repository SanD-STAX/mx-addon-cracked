/*
 * [去混淆] 原类: a.a.a.b.a.a.c.p
 * [去混淆] 新类: mx.addon.module.AutoArmorArmorPart
 * [去混淆] 枚举语义名: AutoArmorArmorPart（设置标签: Head, Body, Tights, Feet）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoArmorArmorPart {

    iu, it;

    private static AutoArmorArmorPart[] iv;

    public static boolean $skidonion$1364053084;

    static {
        NativeLoader.___(270, AutoArmorArmorPart.class);
        NativeRegistration.___270_40(AutoArmorArmorPart.class);
    }

    private static native Object aH(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoArmorArmorPart[] aG();
}
