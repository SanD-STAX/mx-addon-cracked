/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.b
 * [去混淆] 新类: mx.addon.module.SkyboxStyle
 * [去混淆] 枚举语义名: SkyboxStyle（设置标签: Style）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SkyboxStyle {

    em, el, en;

    private static SkyboxStyle[] eo;

    public static boolean $skidonion$851917244;

    static {
        NativeLoader.___(140, SkyboxStyle.class);
        NativeRegistration.___140_40(SkyboxStyle.class);
    }

    private static native Object U(char var0);
}
