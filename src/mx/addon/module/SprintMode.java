/*
 * [去混淆] 原类: a.a.a.b.a.a.g.g
 * [去混淆] 新类: mx.addon.module.SprintMode
 * [去混淆] 枚举语义名: SprintMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum SprintMode {

    ai, aj, ah, ag;

    public static boolean $skidonion$1027282162;

    static {
        NativeLoader.___(44, SprintMode.class);
        NativeRegistration.___44_40(SprintMode.class);
    }

    private static native Object r(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.SprintMode[] q();
}
