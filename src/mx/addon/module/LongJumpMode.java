/*
 * [去混淆] 原类: a.a.a.b.a.a.g.I
 * [去混淆] 新类: mx.addon.module.LongJumpMode
 * [去混淆] 枚举语义名: LongJumpMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum LongJumpMode {

    hu,
    hv,
    hr,
    hs,
    ht,
    hw;

    private static LongJumpMode[] hx;

    public static boolean $skidonion$95271404;

    static {
        NativeLoader.___(241, LongJumpMode.class);
        NativeRegistration.___241_40(LongJumpMode.class);
    }

    private static native Object ay(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.LongJumpMode[] ax();
}
