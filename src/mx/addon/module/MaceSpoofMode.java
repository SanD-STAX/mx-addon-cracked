/*
 * [去混淆] 原类: a.a.a.b.a.a.a.d
 * [去混淆] 新类: mx.addon.module.MaceSpoofMode
 * [去混淆] 枚举语义名: MaceSpoofMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MaceSpoofMode {

    am, al, an;

    private static MaceSpoofMode[] ao;

    public static boolean $skidonion$790325196;

    static {
        NativeLoader.___(51, MaceSpoofMode.class);
        NativeRegistration.___51_40(MaceSpoofMode.class);
    }

    private static native Object s(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MaceSpoofMode[] r();
}
