/*
 * [去混淆] 原类: a.a.a.b.a.a.d.b
 * [去混淆] 新类: mx.addon.module.ClipMode
 * [去混淆] 枚举语义名: ClipMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ClipMode {

    P, O, Q;

    private static ClipMode[] R;

    public static boolean $skidonion$1583131630;

    static {
        NativeLoader.___(27, ClipMode.class);
        NativeRegistration.___27_40(ClipMode.class);
    }

    private static native Object n(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.ClipMode[] m();
}
