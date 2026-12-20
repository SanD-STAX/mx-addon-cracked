/*
 * [去混淆] 原类: a.a.a.b.a.a.i.r
 * [去混淆] 新类: mx.addon.module.AntiCheatPage
 * [去混淆] 枚举语义名: AntiCheatPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AntiCheatPage {

    eY, eZ, eX, eW;

    public static boolean $skidonion$2108725605;

    static {
        NativeLoader.___(172, AntiCheatPage.class);
        NativeRegistration.___172_40(AntiCheatPage.class);
    }

    private static native Object ad(char var0);
}
