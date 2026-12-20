/*
 * [去混淆] 原类: a.a.a.b.a.a.a.v
 * [去混淆] 新类: mx.addon.module.AutoMaceTargetMode
 * [去混淆] 运行语义名: AutoMaceTargetMode（module；依据: AutoMace phase enum (field df transitions)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoMaceTargetMode {

    mS, mR, mT;

    private static AutoMaceTargetMode[] mU;

    public static boolean $skidonion$35316274;

    static {
        NativeLoader.___(420, AutoMaceTargetMode.class);
        NativeRegistration.___420_40(AutoMaceTargetMode.class);
    }

    private static native Object bC(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoMaceTargetMode[] bB();
}
