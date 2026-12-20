/*
 * [去混淆] 原类: a.a.a.b.a.a.c.a
 * [去混淆] 新类: mx.addon.module.ReplenishMode
 * [去混淆] 枚举语义名: ReplenishMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ReplenishMode {

    e, d;

    private static ReplenishMode[] f;

    public static boolean $skidonion$502858450;

    static {
        NativeLoader.___(2, ReplenishMode.class);
        NativeRegistration.___2_40(ReplenishMode.class);
    }

    private static native Object c(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.ReplenishMode[] b();
}
