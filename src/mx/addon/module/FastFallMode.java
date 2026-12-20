/*
 * [去混淆] 原类: a.a.a.b.a.a.g.O
 * [去混淆] 新类: mx.addon.module.FastFallMode
 * [去混淆] 枚举语义名: FastFallMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum FastFallMode {

    iT, iS;

    private static FastFallMode[] iU;

    public static boolean $skidonion$632881903;

    static {
        NativeLoader.___(289, FastFallMode.class);
        NativeRegistration.___289_40(FastFallMode.class);
    }

    private static native Object aO(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.FastFallMode[] aN();
}
