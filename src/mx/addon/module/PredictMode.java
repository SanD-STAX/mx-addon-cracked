/*
 * [去混淆] 原类: a.a.a.b.a.a.h.w
 * [去混淆] 新类: mx.addon.module.PredictMode
 * [去混淆] 枚举语义名: PredictMode（设置标签: PredictMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PredictMode {

    ez, ey;

    private static PredictMode[] eA;

    public static boolean $skidonion$1162682015;

    static {
        NativeLoader.___(153, PredictMode.class);
        NativeRegistration.___153_40(PredictMode.class);
    }

    private static native Object Y(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PredictMode[] X();
}
