/*
 * [去混淆] 原类: a.a.a.b.a.a.g.D
 * [去混淆] 新类: mx.addon.module.SpeedMode
 * [去混淆] 枚举语义名: SpeedMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SpeedMode {

    gx, gw, gy;

    private static SpeedMode[] gz;

    public static boolean $skidonion$274613537;

    static {
        NativeLoader.___(207, SpeedMode.class);
        NativeRegistration.___207_40(SpeedMode.class);
    }

    private static native Object aq(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SpeedMode[] ap();
}
