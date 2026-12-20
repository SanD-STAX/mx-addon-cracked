/*
 * [去混淆] 原类: a.a.a.b.a.a.g.h
 * [去混淆] 新类: mx.addon.module.PacketFlyPhase
 * [去混淆] 枚举语义名: PacketFlyPhase（设置标签: Phase）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PacketFlyPhase {

    aq, ap, ar;

    private static PacketFlyPhase[] as;

    public static boolean $skidonion$694382275;

    static {
        NativeLoader.___(55, PacketFlyPhase.class);
        NativeRegistration.___55_40(PacketFlyPhase.class);
    }

    private static native Object t(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PacketFlyPhase[] s();
}
