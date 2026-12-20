/*
 * [去混淆] 原类: a.a.a.b.a.a.g.ad
 * [去混淆] 新类: mx.addon.module.NoSlowMode
 * [去混淆] 枚举语义名: NoSlowMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum NoSlowMode {

    mY,
    mZ,
    mV,
    mW,
    mX,
    na;

    private static NoSlowMode[] nb;

    public static boolean $skidonion$1667421894;

    static {
        NativeLoader.___(427, NoSlowMode.class);
        NativeRegistration.___427_40(NoSlowMode.class);
    }

    private static native Object bD(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.NoSlowMode[] bC();
}
