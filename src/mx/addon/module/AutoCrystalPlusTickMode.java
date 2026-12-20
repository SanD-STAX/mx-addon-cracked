/*
 * [去混淆] 原类: a.a.a.b.a.a.h.L
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlusTickMode
 * [去混淆] 枚举语义名: AutoCrystalPlusTickMode（设置标签: TickMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoCrystalPlusTickMode {

    gB, gA;

    private static AutoCrystalPlusTickMode[] gC;

    public static boolean $skidonion$1494900931;

    static {
        NativeLoader.___(215, AutoCrystalPlusTickMode.class);
        NativeRegistration.___215_40(AutoCrystalPlusTickMode.class);
    }

    private static native Object ar(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalPlusTickMode[] aq();
}
