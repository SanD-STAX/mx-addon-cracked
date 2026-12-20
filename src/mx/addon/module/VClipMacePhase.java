/*
 * [去混淆] 原类: a.a.a.b.a.a.a.l
 * [去混淆] 新类: mx.addon.module.VClipMacePhase
 * [去混淆] 运行语义名: VClipMacePhase（module；依据: VClipMace setting enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum VClipMacePhase {

    gE, gD;

    private static VClipMacePhase[] gF;

    public static boolean $skidonion$792653051;

    static {
        NativeLoader.___(217, VClipMacePhase.class);
        NativeRegistration.___217_40(VClipMacePhase.class);
    }

    private static native Object as(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VClipMacePhase[] ar();
}
