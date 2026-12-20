/*
 * [去混淆] 原类: a.a.a.b.a.a.g.ai
 * [去混淆] 新类: mx.addon.module.ElytraFlyMode
 * [去混淆] 枚举语义名: ElytraFlyMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ElytraFlyMode {

    oV,
    oW,
    oY,
    oS,
    oT,
    oU,
    oX;

    private static ElytraFlyMode[] oZ;

    public static boolean $skidonion$443787652;

    static {
        NativeLoader.___(473, ElytraFlyMode.class);
        NativeRegistration.___473_40(ElytraFlyMode.class);
    }

    private static native Object bV(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.ElytraFlyMode[] bU();
}
