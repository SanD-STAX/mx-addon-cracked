/*
 * [去混淆] 原类: a.a.a.b.a.a.i.O
 * [去混淆] 新类: mx.addon.module.SnowShape
 * [去混淆] 枚举语义名: SnowShape（设置标签: SnowShape）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SnowShape {

    nW, nV;

    private static SnowShape[] nX;

    public static boolean $skidonion$1842225648;

    static {
        NativeLoader.___(450, SnowShape.class);
        NativeRegistration.___450_40(SnowShape.class);
    }

    private static native Object bK(char var0);
}
