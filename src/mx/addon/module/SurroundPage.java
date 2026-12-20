/*
 * [去混淆] 原类: a.a.a.b.a.a.h.af
 * [去混淆] 新类: mx.addon.module.SurroundPage
 * [去混淆] 枚举语义名: SurroundPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SurroundPage {

    iZ, iY, ja;

    private static SurroundPage[] jb;

    public static boolean $skidonion$1227655387;

    static {
        NativeLoader.___(293, SurroundPage.class);
        NativeRegistration.___293_40(SurroundPage.class);
    }

    private static native Object aQ(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SurroundPage[] aP();
}
