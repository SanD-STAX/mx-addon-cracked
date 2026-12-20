/*
 * [去混淆] 原类: a.a.a.b.a.a.b.L
 * [去混淆] 新类: mx.addon.module.PacketLoggerMode
 * [去混淆] 枚举语义名: PacketLoggerMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum PacketLoggerMode {

    mm, ml;

    private static PacketLoggerMode[] mn;

    public static boolean $skidonion$1425712531;

    static {
        NativeLoader.___(405, PacketLoggerMode.class);
        NativeRegistration.___405_40(PacketLoggerMode.class);
    }

    private static native Object bv(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PacketLoggerMode[] bu();
}
