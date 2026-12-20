/*
 * [去混淆] 原类: a.a.a.b.a.a.b.u
 * [去混淆] 新类: mx.addon.module.AutoDupeStage
 * [去混淆] 运行语义名: AutoDupeStage（module；依据: AutoDupe setting enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoDupeStage {

    if_,
    hZ,
    hX,
    ic,
    ib,
    ih,
    ii,
    ia,
    ig,
    id,
    hY,
    ie,
    ij;

    private static AutoDupeStage[] ik;

    public static boolean $skidonion$2024408849;

    static {
        NativeLoader.___(263, AutoDupeStage.class);
        NativeRegistration.___263_40(AutoDupeStage.class);
    }

    private static native Object aE(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoDupeStage[] aD();
}
