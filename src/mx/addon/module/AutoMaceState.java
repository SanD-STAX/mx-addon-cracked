/*
 * [去混淆] 原类: a.a.a.b.a.a.a.r
 * [去混淆] 新类: mx.addon.module.AutoMaceState
 * [去混淆] 运行语义名: AutoMaceState（module；依据: AutoMace state enum (field df)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoMaceState {

    jR, jS, jQ, jP;

    public static boolean $skidonion$24116880;

    static {
        NativeLoader.___(321, AutoMaceState.class);
        NativeRegistration.___321_40(AutoMaceState.class);
    }

    private static native Object aZ(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoMaceState[] aY();
}
