/*
 * [去混淆] 原类: a.a.a.b.a.a.b.b
 * [去混淆] 新类: mx.addon.module.AutoEZType
 * [去混淆] 枚举语义名: AutoEZType（设置标签: Type）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoEZType {

    h, g, i;

    private static AutoEZType[] j;

    public static boolean $skidonion$1842058344;

    static {
        NativeLoader.___(5, AutoEZType.class);
        NativeRegistration.___5_40(AutoEZType.class);
    }

    private static native Object d(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoEZType[] c();
}
