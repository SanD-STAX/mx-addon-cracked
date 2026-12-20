/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aM
 * [去混淆] 新类: mx.addon.module.AutoSpearPhase
 * [去混淆] 运行语义名: AutoSpearPhase（module；依据: AutoSpear phase enum VERTICAL_SYNC/APPROACH/THROUGH）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoSpearPhase {

    np, no, nq;

    private static AutoSpearPhase[] nr;

    public static boolean $skidonion$2055512618;

    static {
        NativeLoader.___(445, AutoSpearPhase.class);
        NativeRegistration.___445_40(AutoSpearPhase.class);
    }

    private static native Object bH(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoSpearPhase[] bG();
}
