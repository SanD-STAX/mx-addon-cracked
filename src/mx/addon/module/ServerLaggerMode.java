/*
 * [去混淆] 原类: a.a.a.b.a.a.d.y
 * [去混淆] 新类: mx.addon.module.ServerLaggerMode
 * [去混淆] 枚举语义名: ServerLaggerMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ServerLaggerMode {

    lW,
    lU,
    lX,
    lE,
    lL,
    lQ,
    lI,
    lR,
    lV,
    lO,
    lT,
    lZ,
    lH,
    lz,
    lP,
    lK,
    lM,
    lF,
    ma,
    lS,
    lN,
    lG,
    lC,
    lD,
    lY,
    lJ,
    lB,
    lA;

    private static ServerLaggerMode[] mb;

    public static boolean $skidonion$1898319907;

    static {
        NativeLoader.___(395, ServerLaggerMode.class);
        NativeRegistration.___395_40(ServerLaggerMode.class);
    }

    private static native Object bs(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.ServerLaggerMode[] br();
}
