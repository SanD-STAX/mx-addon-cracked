/*
 * [去混淆] 原类: a.a.a.b.a.a.a.n
 * [去混淆] 新类: mx.addon.module.AutoMaceAction
 * [去混淆] 运行语义名: AutoMaceAction（module；依据: AutoMace state enum (field cV)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoMaceAction {

    hF, hE, hG;

    private static AutoMaceAction[] hH;

    public static boolean $skidonion$365644357;

    static {
        NativeLoader.___(245, AutoMaceAction.class);
        NativeRegistration.___245_40(AutoMaceAction.class);
    }

    private static native Object aA(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoMaceAction[] az();
}
