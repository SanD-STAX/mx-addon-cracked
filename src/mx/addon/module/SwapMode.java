/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aT
 * [去混淆] 新类: mx.addon.module.SwapMode
 * [去混淆] 枚举语义名: SwapMode（设置标签: SwapMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SwapMode {

    oP, oO, oQ;

    private static SwapMode[] oR;

    public static boolean $skidonion$1218707686;

    static {
        NativeLoader.___(469, SwapMode.class);
        NativeRegistration.___469_40(SwapMode.class);
    }

    private static native Object bU(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SwapMode[] bT();
}
