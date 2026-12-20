/*
 * [去混淆] 原类: a.a.a.b.a.a.h.h
 * [去混淆] 新类: mx.addon.module.AntiWeakSwitchMap
 * [去混淆] 运行语义名: AntiWeakSwitchMap（module；依据: synthetic enum switch map nested in AntiWeak）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AntiWeakSwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        NativeLoader.___(50, AntiWeakSwitchMap.class);
        NativeRegistration.___50_00(AntiWeakSwitchMap.class);
    }
}
