/*
 * [去混淆] 原类: a.a.a.b.a.a.e.e
 * [去混淆] 新类: mx.addon.module.NotificationType
 * [去混淆] 运行语义名: NotificationType（module；依据: enum type used by ModuleSupport56 notification constructors）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum NotificationType {

    bm, bn, bl, bk;

    public static boolean $skidonion$600939133;

    static {
        NativeLoader.___(79, NotificationType.class);
        NativeRegistration.___79_40(NotificationType.class);
    }

    private static native Object E(char var0);
}
