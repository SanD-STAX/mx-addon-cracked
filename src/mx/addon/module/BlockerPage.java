/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ae
 * [去混淆] 新类: mx.addon.module.BlockerPage
 * [去混淆] 枚举语义名: BlockerPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum BlockerPage {

    iK, iJ, iL;

    private static BlockerPage[] iM;

    public static boolean $skidonion$1900663763;

    static {
        NativeLoader.___(278, BlockerPage.class);
        NativeRegistration.___278_40(BlockerPage.class);
    }

    private static native Object aM(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.BlockerPage[] aL();
}
