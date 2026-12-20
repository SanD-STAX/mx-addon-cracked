/*
 * [去混淆] 原类: a.a.a.b.a.a.f.C
 * [去混淆] 新类: mx.addon.module.TargetESPTarget
 * [去混淆] 枚举语义名: TargetESPTarget（设置标签: Target）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum TargetESPTarget {

    kr, kq, ks;

    private static TargetESPTarget[] kt;

    public static boolean $skidonion$99479393;

    static {
        NativeLoader.___(351, TargetESPTarget.class);
        NativeRegistration.___351_40(TargetESPTarget.class);
    }

    private static native Object be(char var0);
}
