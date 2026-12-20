/*
 * [去混淆] 原类: a.a.a.b.a.a.h.b
 * [去混淆] 新类: mx.addon.module.SelfTrapPage
 * [去混淆] 枚举语义名: SelfTrapPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SelfTrapPage {

    B, C, A, z;

    public static boolean $skidonion$1731370592;

    static {
        NativeLoader.___(18, SelfTrapPage.class);
        NativeRegistration.___18_40(SelfTrapPage.class);
    }

    private static native Object j(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SelfTrapPage[] i();
}
