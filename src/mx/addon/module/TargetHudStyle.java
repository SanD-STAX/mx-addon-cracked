/*
 * [去混淆] 原类: a.a.a.b.a.a.e.l
 * [去混淆] 新类: mx.addon.module.TargetHudStyle
 * [去混淆] 枚举语义名: TargetHudStyle（设置标签: Style）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum TargetHudStyle {

    gH, gG;

    private static TargetHudStyle[] gI;

    public static boolean $skidonion$406359750;

    static {
        NativeLoader.___(220, TargetHudStyle.class);
        NativeRegistration.___220_40(TargetHudStyle.class);
    }

    private static native Object at(char var0);
}
