/*
 * [去混淆] 原类: a.a.a.b.a.a.e.o
 * [去混淆] 新类: mx.addon.module.WaterMarkMode
 * [去混淆] 运行语义名: WaterMarkMode（module；依据: EnumSetting("WaterMark...", ModuleSupport55.xx) in WaterMark）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum WaterMarkMode {

    kC, kB, kD;

    private static WaterMarkMode[] kE;

    public static boolean $skidonion$1082841715;

    static {
        NativeLoader.___(354, WaterMarkMode.class);
        NativeRegistration.___354_40(WaterMarkMode.class);
    }

    private static native Object bg(char var0);
}
