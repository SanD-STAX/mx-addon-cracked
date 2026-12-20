/*
 * [去混淆] 原类: a.a.a.b.a.a.c.q
 * [去混淆] 新类: mx.addon.module.NoFallMode
 * [去混淆] 枚举语义名: NoFallMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum NoFallMode {

    iH, iG;

    private static NoFallMode[] iI;

    public static boolean $skidonion$584177594;

    static {
        NativeLoader.___(275, NoFallMode.class);
        NativeRegistration.___275_40(NoFallMode.class);
    }

    private static native Object aL(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.NoFallMode[] aK();
}
