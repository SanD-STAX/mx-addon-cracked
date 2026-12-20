/*
 * [去混淆] 原类: a.a.a.b.a.a.h.Z
 * [去混淆] 新类: mx.addon.module.CombatAssistantMode
 * [去混淆] 运行语义名: CombatAssistantMode（module；依据: internal CombatAssistant mode enum switching Step/Scaffold）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum CombatAssistantMode {

    im, il, in;

    private static CombatAssistantMode[] io;

    public static boolean $skidonion$198137183;

    static {
        NativeLoader.___(268, CombatAssistantMode.class);
        NativeRegistration.___268_40(CombatAssistantMode.class);
    }

    private static native Object aF(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.CombatAssistantMode[] aE();
}
