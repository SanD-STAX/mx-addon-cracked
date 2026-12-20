/*
 * [去混淆] 原类: a.a.a.b.a.a.i.u
 * [去混淆] 新类: mx.addon.module.BlurType
 * [去混淆] 枚举语义名: BlurType（设置标签: BlurType）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum BlurType {

    ft, fu, fs, fv, fr;

    private static BlurType[] fw;

    public static boolean $skidonion$1521017839;

    static {
        NativeLoader.___(185, BlurType.class);
        NativeRegistration.___185_40(BlurType.class);
    }

    private static native Object ah(char var0);
}
