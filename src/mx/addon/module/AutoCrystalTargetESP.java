/*
 * [去混淆] 原类: a.a.a.b.a.a.h.am
 * [去混淆] 新类: mx.addon.module.AutoCrystalTargetESP
 * [去混淆] 枚举语义名: AutoCrystalTargetESP（设置标签: TargetESP）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoCrystalTargetESP {

    kf, ke, kg;

    private static AutoCrystalTargetESP[] kh;

    public static boolean $skidonion$633321286;

    static {
        NativeLoader.___(333, AutoCrystalTargetESP.class);
        NativeRegistration.___333_40(AutoCrystalTargetESP.class);
    }

    private static native Object bb(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalTargetESP[] ba();
}
