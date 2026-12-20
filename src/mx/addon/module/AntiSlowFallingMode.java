/*
 * [去混淆] 原类: a.a.a.b.a.a.g.aa
 * [去混淆] 新类: mx.addon.module.AntiSlowFallingMode
 * [去混淆] 枚举语义名: AntiSlowFallingMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AntiSlowFallingMode {

    lh, lg;

    private static AntiSlowFallingMode[] li;

    public static boolean $skidonion$2111023614;

    static {
        NativeLoader.___(373, AntiSlowFallingMode.class);
        NativeRegistration.___373_40(AntiSlowFallingMode.class);
    }

    private static native Object bn(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AntiSlowFallingMode[] bm();
}
