/*
 * [去混淆] 原类: a.a.a.b.a.a.a.x
 * [去混淆] 新类: mx.addon.module.VoidMaceState
 * [去混淆] 运行语义名: VoidMaceState（module；依据: VoidMace state enum (ox/ow/oy) switched in module logic）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum VoidMaceState {

    ox, ow, oy;

    private static VoidMaceState[] oz;

    public static boolean $skidonion$51922791;

    static {
        NativeLoader.___(461, VoidMaceState.class);
        NativeRegistration.___461_40(VoidMaceState.class);
    }

    private static native Object bR(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VoidMaceState[] bQ();
}
