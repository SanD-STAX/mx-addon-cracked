/*
 * [去混淆] 原类: a.a.a.b.a.a.d.C
 * [去混淆] 新类: mx.addon.module.DetectMode
 * [去混淆] 枚举语义名: DetectMode（设置标签: DetectMode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum DetectMode {

    pq, pp, pr;

    private static DetectMode[] ps;

    public static boolean $skidonion$145086192;

    static {
        NativeLoader.___(479, DetectMode.class);
        NativeRegistration.___479_40(DetectMode.class);
    }

    private static native Object bZ(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.DetectMode[] bY();
}
