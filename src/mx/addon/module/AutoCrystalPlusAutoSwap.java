/*
 * [去混淆] 原类: a.a.a.b.a.a.h.au
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlusAutoSwap
 * [去混淆] 枚举语义名: AutoCrystalPlusAutoSwap（设置标签: AutoSwap）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoCrystalPlusAutoSwap {

    kG, kF;

    private static AutoCrystalPlusAutoSwap[] kH;

    public static boolean $skidonion$1992840641;

    static {
        NativeLoader.___(358, AutoCrystalPlusAutoSwap.class);
        NativeRegistration.___358_40(AutoCrystalPlusAutoSwap.class);
    }

    private static native Object bh(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalPlusAutoSwap[] bg();
}
