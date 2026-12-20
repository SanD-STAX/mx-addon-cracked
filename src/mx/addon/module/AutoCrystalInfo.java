/*
 * [去混淆] 原类: a.a.a.b.a.a.h.r
 * [去混淆] 新类: mx.addon.module.AutoCrystalInfo
 * [去混淆] 枚举语义名: AutoCrystalInfo（设置标签: Info）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoCrystalInfo {

    ds, dt, dr, du, dq;

    private static AutoCrystalInfo[] dv;

    public static boolean $skidonion$45069256;

    static {
        NativeLoader.___(95, AutoCrystalInfo.class);
        NativeRegistration.___95_40(AutoCrystalInfo.class);
    }

    private static native Object L(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalInfo[] K();
}
