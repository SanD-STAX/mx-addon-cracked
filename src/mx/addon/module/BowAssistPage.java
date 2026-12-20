/*
 * [去混淆] 原类: a.a.a.b.a.a.h.n
 * [去混淆] 新类: mx.addon.module.BowAssistPage
 * [去混淆] 枚举语义名: BowAssistPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum BowAssistPage {

    bh, bg, bi;

    private static BowAssistPage[] bj;

    public static boolean $skidonion$755917338;

    static {
        NativeLoader.___(74, BowAssistPage.class);
        NativeRegistration.___74_40(BowAssistPage.class);
    }

    private static native Object D(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.BowAssistPage[] C();
}
