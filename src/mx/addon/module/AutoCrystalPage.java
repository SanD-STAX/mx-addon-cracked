/*
 * [去混淆] 原类: a.a.a.b.a.a.h.I
 * [去混淆] 新类: mx.addon.module.AutoCrystalPage
 * [去混淆] 枚举语义名: AutoCrystalPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoCrystalPage {

    fX,
    fY,
    ga,
    fU,
    fV,
    fW,
    fZ;

    private static AutoCrystalPage[] gb;

    public static boolean $skidonion$1742483866;

    static {
        NativeLoader.___(196, AutoCrystalPage.class);
        NativeRegistration.___196_40(AutoCrystalPage.class);
    }

    private static native Object am(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalPage[] al();
}
