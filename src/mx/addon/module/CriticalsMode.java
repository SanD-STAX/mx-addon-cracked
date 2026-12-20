/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aR
 * [去混淆] 新类: mx.addon.module.CriticalsMode
 * [去混淆] 枚举语义名: CriticalsMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum CriticalsMode {

    oI,
    oH,
    oL,
    oK,
    oJ,
    oM,
    oG,
    oF;

    private static CriticalsMode[] oN;

    public static boolean $skidonion$1776456211;

    static {
        NativeLoader.___(466, CriticalsMode.class);
        NativeRegistration.___466_40(CriticalsMode.class);
    }

    private static native Object bT(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.CriticalsMode[] bS();
}
