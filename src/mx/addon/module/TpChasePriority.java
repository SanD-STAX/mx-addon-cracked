/*
 * [去混淆] 原类: a.a.a.b.a.a.h.f
 * [去混淆] 新类: mx.addon.module.TpChasePriority
 * [去混淆] 枚举语义名: TpChasePriority（设置标签: Priority）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum TpChasePriority {

    ae, ad;

    private static TpChasePriority[] af;

    public static boolean $skidonion$1597110032;

    static {
        NativeLoader.___(32, TpChasePriority.class);
        NativeRegistration.___32_40(TpChasePriority.class);
    }

    private static native Object q(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.TpChasePriority[] p();
}
