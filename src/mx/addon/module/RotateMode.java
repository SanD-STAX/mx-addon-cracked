/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aa
 * [去混淆] 新类: mx.addon.module.RotateMode
 * [去混淆] 枚举语义名: RotateMode（设置标签: RotateMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum RotateMode {

    iq, ip, ir;

    private static RotateMode[] is;

    public static boolean $skidonion$90762611;

    static {
        NativeLoader.___(269, RotateMode.class);
        NativeRegistration.___269_40(RotateMode.class);
    }

    private static native Object aG(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.RotateMode[] aF();
}
