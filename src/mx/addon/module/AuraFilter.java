/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aK
 * [去混淆] 新类: mx.addon.module.AuraFilter
 * [去混淆] 枚举语义名: AuraFilter（设置标签: Filter）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AuraFilter {

    nh, ng;

    private static AuraFilter[] ni;

    public static boolean $skidonion$479556133;

    static {
        NativeLoader.___(441, AuraFilter.class);
        NativeRegistration.___441_40(AuraFilter.class);
    }

    private static native Object bF(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AuraFilter[] bE();
}
