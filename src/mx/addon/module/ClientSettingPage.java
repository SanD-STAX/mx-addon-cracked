/*
 * [去混淆] 原类: a.a.a.b.a.a.i.i
 * [去混淆] 新类: mx.addon.module.ClientSettingPage
 * [去混淆] 枚举语义名: ClientSettingPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ClientSettingPage {

    dm, dn, dl, do_, dk;

    private static ClientSettingPage[] dp;

    public static boolean $skidonion$1954971377;

    static {
        NativeLoader.___(93, ClientSettingPage.class);
        NativeRegistration.___93_40(ClientSettingPage.class);
    }

    private static native Object K(char var0);
}
