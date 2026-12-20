/*
 * [去混淆] 原类: a.a.a.b.a.a.i.I
 * [去混淆] 新类: mx.addon.module.BannerStack
 * [去混淆] 枚举语义名: BannerStack（设置标签: BannerStack）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum BannerStack {

    kJ, kI;

    private static BannerStack[] kK;

    public static boolean $skidonion$282022895;

    static {
        NativeLoader.___(361, BannerStack.class);
        NativeRegistration.___361_40(BannerStack.class);
    }

    private static native Object bi(char var0);
}
