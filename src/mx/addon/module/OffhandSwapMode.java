/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ac
 * [去混淆] 新类: mx.addon.module.OffhandSwapMode
 * [去混淆] 枚举语义名: OffhandSwapMode（设置标签: SwapMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum OffhandSwapMode {

    iA, iz, iB;

    private static OffhandSwapMode[] iC;

    public static boolean $skidonion$1412341450;

    static {
        NativeLoader.___(272, OffhandSwapMode.class);
        NativeRegistration.___272_40(OffhandSwapMode.class);
    }

    private static native Object aJ(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.OffhandSwapMode[] aI();
}
