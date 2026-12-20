/*
 * [去混淆] 原类: a.a.a.b.a.a.i.F
 * [去混淆] 新类: mx.addon.module.HUDPage
 * [去混淆] 枚举语义名: HUDPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum HUDPage {

    jM, jL, jN;

    private static HUDPage[] jO;

    public static boolean $skidonion$1382550273;

    static {
        NativeLoader.___(318, HUDPage.class);
        NativeRegistration.___318_40(HUDPage.class);
    }

    private static native Object aY(char var0);
}
