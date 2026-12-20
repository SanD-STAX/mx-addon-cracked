/*
 * [去混淆] 原类: a.a.a.b.a.a.h.J
 * [去混淆] 新类: mx.addon.module.SwitchMode
 * [去混淆] 枚举语义名: SwitchMode（设置标签: SwitchMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SwitchMode {

    ge, gf, gd, gc;

    public static boolean $skidonion$405929160;

    static {
        NativeLoader.___(197, SwitchMode.class);
        NativeRegistration.___197_40(SwitchMode.class);
    }

    private static native Object an(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SwitchMode[] am();
}
