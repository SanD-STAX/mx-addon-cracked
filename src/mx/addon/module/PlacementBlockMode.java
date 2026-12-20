/*
 * [去混淆] 原类: a.a.a.b.a.a.f.K
 * [去混淆] 新类: mx.addon.module.PlacementBlockMode
 * [去混淆] 运行语义名: PlacementBlockMode（module；依据: enum None/Air/Normal/Bedrock placement block mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PlacementBlockMode {

    lw, lx, lv, lu;

    public static boolean $skidonion$239738497;

    static {
        NativeLoader.___(390, PlacementBlockMode.class);
        NativeRegistration.___390_40(PlacementBlockMode.class);
    }

    private static native Object br(char var0);
}
