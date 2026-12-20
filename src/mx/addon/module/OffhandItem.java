/*
 * [去混淆] 原类: a.a.a.b.a.a.h.S
 * [去混淆] 新类: mx.addon.module.OffhandItem
 * [去混淆] 枚举语义名: OffhandItem（设置标签: Item）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum OffhandItem {

    hL,
    hM,
    hI,
    hJ,
    hK,
    hN;

    private static OffhandItem[] hO;

    public static boolean $skidonion$589967567;

    static {
        NativeLoader.___(252, OffhandItem.class);
        NativeRegistration.___252_40(OffhandItem.class);
    }

    private static native Object aB(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.OffhandItem[] aA();
}
