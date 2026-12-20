/*
 * [去混淆] 原类: a.a.a.b.a.a.d.j
 * [去混淆] 新类: mx.addon.module.SkinFlickerMode
 * [去混淆] 枚举语义名: SkinFlickerMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum SkinFlickerMode {

    dQ, dP, dR;

    private static SkinFlickerMode[] dS;

    public static boolean $skidonion$1244061391;

    static {
        NativeLoader.___(130, SkinFlickerMode.class);
        NativeRegistration.___130_40(SkinFlickerMode.class);
    }

    private static native Object R(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SkinFlickerMode[] Q();
}
