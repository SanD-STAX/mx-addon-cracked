/*
 * [去混淆] 原类: a.a.a.b.a.a.c.s
 * [去混淆] 新类: mx.addon.module.PacketMinePage
 * [去混淆] 枚举语义名: PacketMinePage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PacketMinePage {

    jt, ju, js, jv, jr;

    private static PacketMinePage[] jw;

    public static boolean $skidonion$482538411;

    static {
        NativeLoader.___(309, PacketMinePage.class);
        NativeRegistration.___309_40(PacketMinePage.class);
    }

    private static native Object aU(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PacketMinePage[] aT();
}
