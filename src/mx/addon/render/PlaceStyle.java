/*
 * [去混淆] 原类: a.a.a.a.b.b.b
 * [去混淆] 新类: mx.addon.render.PlaceStyle
 * [去混淆] 枚举语义名: PlaceStyle（设置标签: PlaceStyle）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PlaceStyle {

    o, n, p;

    private static PlaceStyle[] q;

    public static boolean $skidonion$1129339704;

    static {
        NativeLoader.___(12, PlaceStyle.class);
        NativeRegistration.___12_40(PlaceStyle.class);
    }

    private static native Object f(char var0);
}
