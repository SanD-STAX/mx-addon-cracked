/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aV
 * [去混淆] 新类: mx.addon.module.ExtrapolateTicks
 * [去混淆] 枚举语义名: ExtrapolateTicks（设置标签: ExtrapolateTicks）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ExtrapolateTicks {

    pn, pm;

    private static ExtrapolateTicks[] po;

    public static boolean $skidonion$1669394119;

    static {
        NativeLoader.___(478, ExtrapolateTicks.class);
        NativeRegistration.___478_40(ExtrapolateTicks.class);
    }

    private static native Object bY(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.ExtrapolateTicks[] bX();
}
