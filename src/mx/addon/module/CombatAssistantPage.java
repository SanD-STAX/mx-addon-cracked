/*
 * [去混淆] 原类: a.a.a.b.a.a.h.q
 * [去混淆] 新类: mx.addon.module.CombatAssistantPage
 * [去混淆] 枚举语义名: CombatAssistantPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum CombatAssistantPage {

    dd, de, dc, df, db;

    private static CombatAssistantPage[] dg;

    public static boolean $skidonion$1252300925;

    static {
        NativeLoader.___(88, CombatAssistantPage.class);
        NativeRegistration.___88_40(CombatAssistantPage.class);
    }

    private static native Object I(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.CombatAssistantPage[] H();
}
