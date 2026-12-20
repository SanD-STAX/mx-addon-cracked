/*
 * [去混淆] 原类: a.a.a.b.a.a.a.u
 * [去混淆] 新类: mx.addon.module.MaceGodPlusMode
 * [去混淆] 枚举语义名: MaceGodPlusMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MaceGodPlusMode {

    ms, mr;

    private static MaceGodPlusMode[] mt;

    public static boolean $skidonion$637291713;

    static {
        NativeLoader.___(408, MaceGodPlusMode.class);
        NativeRegistration.___408_40(MaceGodPlusMode.class);
    }

    private static native Object bx(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.MaceGodPlusMode[] bw();
}
