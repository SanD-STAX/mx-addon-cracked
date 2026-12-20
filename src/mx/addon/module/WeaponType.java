/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aH
 * [去混淆] 新类: mx.addon.module.WeaponType
 * [去混淆] 运行语义名: WeaponType（module；依据: enum Mace/Axe/Sword weapon type）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum WeaponType {

    mO, mN, mP;

    private static WeaponType[] mQ;

    public static boolean $skidonion$1076455914;

    static {
        NativeLoader.___(419, WeaponType.class);
        NativeRegistration.___419_40(WeaponType.class);
    }

    private static native Object bB(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.WeaponType[] bA();
}
