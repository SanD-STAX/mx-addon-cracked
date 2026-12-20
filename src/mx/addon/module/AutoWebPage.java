/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aO
 * [去混淆] 新类: mx.addon.module.AutoWebPage
 * [去混淆] 枚举语义名: AutoWebPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoWebPage {

    ol, ok;

    private static AutoWebPage[] om;

    public static boolean $skidonion$627168648;

    static {
        NativeLoader.___(456, AutoWebPage.class);
        NativeRegistration.___456_40(AutoWebPage.class);
    }

    private static native Object bO(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoWebPage[] bN();
}
