/*
 * [去混淆] 原类: a.a.a.b.a.a.f.G
 * [去混淆] 新类: mx.addon.module.PlaceRenderMode
 * [去混淆] 枚举语义名: PlaceRenderMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum PlaceRenderMode {

    lk, lj, ll;

    private static PlaceRenderMode[] lm;

    public static boolean $skidonion$606112226;

    static {
        NativeLoader.___(375, PlaceRenderMode.class);
        NativeRegistration.___375_40(PlaceRenderMode.class);
    }

    private static native Object bo(char var0);
}
