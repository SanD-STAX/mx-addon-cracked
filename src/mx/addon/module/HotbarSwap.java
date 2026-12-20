/*
 * [去混淆] 原类: a.a.a.b.a.a.c.j
 * [去混淆] 新类: mx.addon.module.HotbarSwap
 * [去混淆] 枚举语义名: HotbarSwap（设置标签: HotbarSwap）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum HotbarSwap {

    eU, eT;

    private static HotbarSwap[] eV;

    public static boolean $skidonion$1667066499;

    static {
        NativeLoader.___(163, HotbarSwap.class);
        NativeRegistration.___163_40(HotbarSwap.class);
    }

    private static native Object ac(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.HotbarSwap[] ab();
}
