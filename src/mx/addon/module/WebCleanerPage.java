/*
 * [去混淆] 原类: a.a.a.b.a.a.h.l
 * [去混淆] 新类: mx.addon.module.WebCleanerPage
 * [去混淆] 枚举语义名: WebCleanerPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum WebCleanerPage {

    aN, aM, aO;

    private static WebCleanerPage[] aP;

    public static boolean $skidonion$787366825;

    static {
        NativeLoader.___(66, WebCleanerPage.class);
        NativeRegistration.___66_40(WebCleanerPage.class);
    }

    private static native Object y(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.WebCleanerPage[] x();
}
