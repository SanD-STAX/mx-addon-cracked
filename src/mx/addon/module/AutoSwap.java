/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aF
 * [去混淆] 新类: mx.addon.module.AutoSwap
 * [去混淆] 枚举语义名: AutoSwap（设置标签: AutoSwap）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoSwap {

    mG, mH, mF, mE;

    public static boolean $skidonion$124980322;

    static {
        NativeLoader.___(413, AutoSwap.class);
        NativeRegistration.___413_40(AutoSwap.class);
    }

    private static native Object bz(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoSwap[] by();
}
