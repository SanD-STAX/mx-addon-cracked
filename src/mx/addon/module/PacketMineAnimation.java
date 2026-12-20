/*
 * [去混淆] 原类: a.a.a.b.a.a.c.c
 * [去混淆] 新类: mx.addon.module.PacketMineAnimation
 * [去混淆] 枚举语义名: PacketMineAnimation（设置标签: Animation）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum PacketMineAnimation {

    K,
    L,
    H,
    I,
    J,
    M;

    private static PacketMineAnimation[] N;

    public static boolean $skidonion$1834408936;

    static {
        NativeLoader.___(23, PacketMineAnimation.class);
        NativeRegistration.___23_40(PacketMineAnimation.class);
    }

    private static native Object m(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PacketMineAnimation[] l();
}
