/*
 * [去混淆] 原类: a.a.a.b.a.a.g.r
 * [去混淆] 新类: mx.addon.module.VClipMode
 * [去混淆] 枚举语义名: VClipMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum VClipMode {

    dM, dL, dN;

    private static VClipMode[] dO;

    public static boolean $skidonion$2075253152;

    static {
        NativeLoader.___(120, VClipMode.class);
        NativeRegistration.___120_40(VClipMode.class);
    }

    private static native Object Q(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VClipMode[] P();
}
