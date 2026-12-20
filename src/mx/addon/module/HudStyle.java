/*
 * [去混淆] 原类: a.a.a.b.a.a.i.b
 * [去混淆] 新类: mx.addon.module.HudStyle
 * [去混淆] 枚举语义名: HudStyle（设置标签: HudStyle）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum HudStyle {

    au, at, av;

    private static HudStyle[] aw;

    public static boolean $skidonion$141820285;

    static {
        NativeLoader.___(58, HudStyle.class);
        NativeRegistration.___58_40(HudStyle.class);
    }

    private static native Object v(char var0);
}
