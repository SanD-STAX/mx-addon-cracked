/*
 * [去混淆] 原类: a.a.a.b.a.a.i.f
 * [去混淆] 新类: mx.addon.module.AntiCheatMotion
 * [去混淆] 枚举语义名: AntiCheatMotion（设置标签: Motion）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AntiCheatMotion {

    di, dh;

    private static AntiCheatMotion[] dj;

    public static boolean $skidonion$811820788;

    static {
        NativeLoader.___(89, AntiCheatMotion.class);
        NativeRegistration.___89_40(AntiCheatMotion.class);
    }

    private static native Object J(char var0);
}
