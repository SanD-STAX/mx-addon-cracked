/*
 * [去混淆] 原类: a.a.a.b.a.a.i.w
 * [去混淆] 新类: mx.addon.module.ClientSettingStyle
 * [去混淆] 枚举语义名: ClientSettingStyle（设置标签: Style）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ClientSettingStyle {

    gq,
    gt,
    gs,
    gu,
    gr,
    go,
    gl,
    gm,
    gp,
    gn;

    private static ClientSettingStyle[] gv;

    public static boolean $skidonion$477924751;

    static {
        NativeLoader.___(201, ClientSettingStyle.class);
        NativeRegistration.___201_40(ClientSettingStyle.class);
    }

    private static native Object ap(char var0);
}
