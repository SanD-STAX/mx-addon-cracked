/*
 * [去混淆] 原类: a.a.a.b.a.a.a.m
 * [去混淆] 新类: mx.addon.module.MaceGodLalaMode
 * [去混淆] 枚举语义名: MaceGodLalaMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MaceGodLalaMode {

    gK, gJ;

    private static MaceGodLalaMode[] gL;

    public static boolean $skidonion$393591087;

    static {
        NativeLoader.___(224, MaceGodLalaMode.class);
        NativeRegistration.___224_40(MaceGodLalaMode.class);
    }

    private static native Object au(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MaceGodLalaMode[] at();
}
