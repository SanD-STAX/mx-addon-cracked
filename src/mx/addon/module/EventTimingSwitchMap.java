/*
 * [去混淆] 原类: a.a.a.b.a.a.a.k
 * [去混淆] 新类: mx.addon.module.EventTimingSwitchMap
 * [去混淆] 运行语义名: EventTimingSwitchMap（module；依据: switch map for EventTiming used by MaceSpoof）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class EventTimingSwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        NativeLoader.___(211, EventTimingSwitchMap.class);
        NativeRegistration.___211_00(EventTimingSwitchMap.class);
    }
}
