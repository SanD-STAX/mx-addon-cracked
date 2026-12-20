/*
 * [去混淆] 原类: a.a.a.b.a.a.e.a
 * [去混淆] 新类: mx.addon.module.LeftHandMode
 * [去混淆] 枚举语义名: LeftHandMode（设置标签: LeftHandMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum LeftHandMode {

    l, k;

    private static LeftHandMode[] m;

    public static boolean $skidonion$2065931608;

    static {
        NativeLoader.___(6, LeftHandMode.class);
        NativeRegistration.___6_40(LeftHandMode.class);
    }

    private static native Object e(char var0);
}
