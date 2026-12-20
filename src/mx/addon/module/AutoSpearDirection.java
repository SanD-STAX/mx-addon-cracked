/*
 * [去混淆] 原类: a.a.a.b.a.a.h.W
 * [去混淆] 新类: mx.addon.module.AutoSpearDirection
 * [去混淆] 运行语义名: AutoSpearDirection（module；依据: AutoSpear mode enum (field LN)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum AutoSpearDirection {

    hV, hU;

    private static AutoSpearDirection[] hW;

    public static boolean $skidonion$1977369045;

    static {
        NativeLoader.___(261, AutoSpearDirection.class);
        NativeRegistration.___261_40(AutoSpearDirection.class);
    }

    private static native Object aD(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoSpearDirection[] aC();
}
