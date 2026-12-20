/*
 * [去混淆] 原类: a.a.a.b.a.a.f.R
 * [去混淆] 新类: mx.addon.module.HoleESPBlockType
 * [去混淆] 运行语义名: HoleESPBlockType（module；依据: HoleESP setting enum）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum HoleESPBlockType {

    op, oq, oo, on;

    public static boolean $skidonion$1660387188;

    static {
        NativeLoader.___(459, HoleESPBlockType.class);
        NativeRegistration.___459_40(HoleESPBlockType.class);
    }

    private static native Object bP(char var0);
}
