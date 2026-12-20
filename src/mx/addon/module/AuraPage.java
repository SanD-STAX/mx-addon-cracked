/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aL
 * [去混淆] 新类: mx.addon.module.AuraPage
 * [去混淆] 枚举语义名: AuraPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AuraPage {

    nl, nm, nk, nj;

    public static boolean $skidonion$1076531926;

    static {
        NativeLoader.___(442, AuraPage.class);
        NativeRegistration.___442_40(AuraPage.class);
    }

    private static native Object bG(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AuraPage[] bF();
}
