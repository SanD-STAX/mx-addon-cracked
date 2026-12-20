/*
 * [去混淆] 原类: a.a.a.b.a.a.g.M
 * [去混淆] 新类: mx.addon.module.VelocityMode
 * [去混淆] 枚举语义名: VelocityMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum VelocityMode {

    iP, iQ, iO, iN;

    public static boolean $skidonion$776423957;

    static {
        NativeLoader.___(282, VelocityMode.class);
        NativeRegistration.___282_40(VelocityMode.class);
    }

    private static native Object aN(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VelocityMode[] aM();
}
