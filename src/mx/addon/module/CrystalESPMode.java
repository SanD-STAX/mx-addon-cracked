/*
 * [去混淆] 原类: a.a.a.b.a.a.f.M
 * [去混淆] 新类: mx.addon.module.CrystalESPMode
 * [去混淆] 枚举语义名: CrystalESPMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum CrystalESPMode {

    mp, mo;

    private static CrystalESPMode[] mq;

    public static boolean $skidonion$448155811;

    static {
        NativeLoader.___(406, CrystalESPMode.class);
        NativeRegistration.___406_40(CrystalESPMode.class);
    }

    private static native Object bw(char var0);
}
