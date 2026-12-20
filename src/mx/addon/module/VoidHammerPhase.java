/*
 * [去混淆] 原类: a.a.a.b.a.a.a.q
 * [去混淆] 新类: mx.addon.module.VoidHammerPhase
 * [去混淆] 运行语义名: VoidHammerPhase（module；依据: VoidHammer state enum (field Oy)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum VoidHammerPhase {

    jo, jp, jn, jm;

    public static boolean $skidonion$205193532;

    static {
        NativeLoader.___(307, VoidHammerPhase.class);
        NativeRegistration.___307_40(VoidHammerPhase.class);
    }

    private static native Object aT(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VoidHammerPhase[] aS();
}
