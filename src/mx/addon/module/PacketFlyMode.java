/*
 * [去混淆] 原类: a.a.a.b.a.a.g.ac
 * [去混淆] 新类: mx.addon.module.PacketFlyMode
 * [去混淆] 枚举语义名: PacketFlyMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PacketFlyMode {

    mf,
    mg,
    mc,
    md,
    me,
    mh;

    private static PacketFlyMode[] mi;

    public static boolean $skidonion$1130695515;

    static {
        NativeLoader.___(396, PacketFlyMode.class);
        NativeRegistration.___396_40(PacketFlyMode.class);
    }

    private static native Object bt(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PacketFlyMode[] bs();
}
