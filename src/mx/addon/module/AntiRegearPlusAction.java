/*
 * [去混淆] 原类: a.a.a.b.a.a.h.u
 * [去混淆] 新类: mx.addon.module.AntiRegearPlusAction
 * [去混淆] 枚举语义名: AntiRegearPlusAction（设置标签: Action）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AntiRegearPlusAction {

    eq, ep;

    private static AntiRegearPlusAction[] er;

    public static boolean $skidonion$911622590;

    static {
        NativeLoader.___(144, AntiRegearPlusAction.class);
        NativeRegistration.___144_40(AntiRegearPlusAction.class);
    }

    private static native Object V(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiRegearPlusAction[] U();
}
