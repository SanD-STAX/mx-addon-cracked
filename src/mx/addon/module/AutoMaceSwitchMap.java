/*
 * [去混淆] 原类: a.a.a.b.a.a.a.b
 * [去混淆] 新类: mx.addon.module.AutoMaceSwitchMap
 * [去混淆] 运行语义名: AutoMaceSwitchMap（module；依据: synthetic enum switch map nested in AutoMace）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AutoMaceSwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        NativeLoader.___(25, AutoMaceSwitchMap.class);
        NativeRegistration.___25_00(AutoMaceSwitchMap.class);
    }
}
