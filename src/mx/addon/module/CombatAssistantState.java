/*
 * [去混淆] 原类: a.a.a.b.a.a.h.A
 * [去混淆] 新类: mx.addon.module.CombatAssistantState
 * [去混淆] 运行语义名: CombatAssistantState（module；依据: CombatAssistant state enum (field Qs)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum CombatAssistantState {

    eQ, eP, eR;

    private static CombatAssistantState[] eS;

    public static boolean $skidonion$489760949;

    static {
        NativeLoader.___(160, CombatAssistantState.class);
        NativeRegistration.___160_40(CombatAssistantState.class);
    }

    private static native Object ab(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.CombatAssistantState[] aa();
}
