/*
 * [去混淆] 原类: a.a.a.b.a.a.c.B
 * [去混淆] 新类: mx.addon.module.XCarryMode
 * [去混淆] 枚举语义名: XCarryMode（设置标签: XCarryMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum XCarryMode {

    oC, oD, oB, oA;

    static {
        NativeLoader.___(463, XCarryMode.class);
        NativeRegistration.___463_40(XCarryMode.class);
    }

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.XCarryMode[] bR();
}
