/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aA
 * [去混淆] 新类: mx.addon.module.MoveFix
 * [去混淆] 枚举语义名: MoveFix（设置标签: MoveFix）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MoveFix {

    ls, lr;

    private static MoveFix[] lt;

    public static boolean $skidonion$327053795;

    static {
        NativeLoader.___(384, MoveFix.class);
        NativeRegistration.___384_40(MoveFix.class);
    }

    private static native Object bq(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MoveFix[] bp();
}
