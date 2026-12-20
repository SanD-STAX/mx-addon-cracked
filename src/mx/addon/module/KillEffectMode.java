/*
 * [去混淆] 原类: a.a.a.b.a.a.b.j
 * [去混淆] 新类: mx.addon.module.KillEffectMode
 * [去混淆] 枚举语义名: KillEffectMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum KillEffectMode {

    dJ, dI;

    private static KillEffectMode[] dK;

    public static boolean $skidonion$839171739;

    static {
        NativeLoader.___(117, KillEffectMode.class);
        NativeRegistration.___117_40(KillEffectMode.class);
    }

    private static native Object P(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.KillEffectMode[] O();
}
