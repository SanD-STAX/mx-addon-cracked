/*
 * [去混淆] 原类: a.a.a.b.a.a.g.A
 * [去混淆] 新类: mx.addon.module.PearlTrackerMode
 * [去混淆] 枚举语义名: PearlTrackerMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum PearlTrackerMode {

    fy, fx;

    private static PearlTrackerMode[] fz;

    public static boolean $skidonion$2072238934;

    static {
        NativeLoader.___(186, PearlTrackerMode.class);
        NativeRegistration.___186_40(PearlTrackerMode.class);
    }

    private static native Object ai(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.PearlTrackerMode[] ah();
}
