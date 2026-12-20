/*
 * [去混淆] 原类: a.a.a.b.a.a.i.C
 * [去混淆] 新类: mx.addon.module.BackgroundStyle
 * [去混淆] 枚举语义名: BackgroundStyle（设置标签: BackgroundStyle）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum BackgroundStyle {

    iW, iV;

    private static BackgroundStyle[] iX;

    public static boolean $skidonion$2115974731;

    static {
        NativeLoader.___(291, BackgroundStyle.class);
        NativeRegistration.___291_40(BackgroundStyle.class);
    }

    private static native Object aP(char var0);
}
