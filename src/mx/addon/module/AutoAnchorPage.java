/*
 * [去混淆] 原类: a.a.a.b.a.a.h.at
 * [去混淆] 新类: mx.addon.module.AutoAnchorPage
 * [去混淆] 枚举语义名: AutoAnchorPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoAnchorPage {

    kx,
    ky,
    ku,
    kv,
    kw,
    kz;

    private static AutoAnchorPage[] kA;

    public static boolean $skidonion$1405277419;

    static {
        NativeLoader.___(352, AutoAnchorPage.class);
        NativeRegistration.___352_40(AutoAnchorPage.class);
    }

    private static native Object bf(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoAnchorPage[] be();
}
