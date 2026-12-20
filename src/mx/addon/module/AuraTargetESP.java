/*
 * [去混淆] 原类: a.a.a.b.a.a.h.Q
 * [去混淆] 新类: mx.addon.module.AuraTargetESP
 * [去混淆] 枚举语义名: AuraTargetESP（设置标签: TargetESP）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AuraTargetESP {

    hA, hB, hz, hC, hy;

    private static AuraTargetESP[] hD;

    public static boolean $skidonion$2062731850;

    static {
        NativeLoader.___(243, AuraTargetESP.class);
        NativeRegistration.___243_40(AuraTargetESP.class);
    }

    private static native Object az(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AuraTargetESP[] ay();
}
