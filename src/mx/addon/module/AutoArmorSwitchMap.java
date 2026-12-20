/*
 * [去混淆] 原类: a.a.a.b.a.a.c.r
 * [去混淆] 新类: mx.addon.module.AutoArmorSwitchMap
 * [去混淆] 运行语义名: AutoArmorSwitchMap（module；依据: synthetic enum switch map nested in AutoArmor）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AutoArmorSwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        NativeLoader.___(276, AutoArmorSwitchMap.class);
        NativeRegistration.___276_00(AutoArmorSwitchMap.class);
    }
}
