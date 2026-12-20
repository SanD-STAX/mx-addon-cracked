/*
 * [去混淆] 原类: a.a.a.b.a.a.h.av
 * [去混淆] 新类: mx.addon.module.RenderMode
 * [去混淆] 枚举语义名: RenderMode（设置标签: RenderMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum RenderMode {

    kM, kL;

    private static RenderMode[] kN;

    public static boolean $skidonion$2009843574;

    static {
        NativeLoader.___(362, RenderMode.class);
        NativeRegistration.___362_40(RenderMode.class);
    }

    private static native Object bj(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.RenderMode[] bi();
}
