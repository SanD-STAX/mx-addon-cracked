/*
 * [去混淆] 原类: a.a.a.b.a.a.c.x
 * [去混淆] 新类: mx.addon.module.InventorySwap
 * [去混淆] 枚举语义名: InventorySwap（设置标签: InventorySwap）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum InventorySwap {

    mL, mK;

    private static InventorySwap[] mM;

    public static boolean $skidonion$58501423;

    static {
        NativeLoader.___(416, InventorySwap.class);
        NativeRegistration.___416_40(InventorySwap.class);
    }

    private static native Object bA(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.InventorySwap[] bz();
}
