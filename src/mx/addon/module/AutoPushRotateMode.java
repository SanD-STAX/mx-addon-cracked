/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ar
 * [去混淆] 新类: mx.addon.module.AutoPushRotateMode
 * [去混淆] 枚举语义名: AutoPushRotateMode（设置标签: RotateMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoPushRotateMode {

    kn, ko, km, kl;

    public static boolean $skidonion$137380385;

    static {
        NativeLoader.___(349, AutoPushRotateMode.class);
        NativeRegistration.___349_40(AutoPushRotateMode.class);
    }

    private static native Object bd(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoPushRotateMode[] bc();
}
