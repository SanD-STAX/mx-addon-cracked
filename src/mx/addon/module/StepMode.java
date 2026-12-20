/*
 * [去混淆] 原类: a.a.a.b.a.a.g.ag
 * [去混淆] 新类: mx.addon.module.StepMode
 * [去混淆] 枚举语义名: StepMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum StepMode {

    nS, nR, nT;

    private static StepMode[] nU;

    public static boolean $skidonion$1261916636;

    static {
        NativeLoader.___(448, StepMode.class);
        NativeRegistration.___448_40(StepMode.class);
    }

    private static native Object bJ(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.StepMode[] bI();
}
