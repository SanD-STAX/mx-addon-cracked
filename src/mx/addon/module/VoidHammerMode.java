/*
 * [去混淆] 原类: a.a.a.b.a.a.a.a
 * [去混淆] 新类: mx.addon.module.VoidHammerMode
 * [去混淆] 枚举语义名: VoidHammerMode（设置标签: Mode）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum VoidHammerMode {

    b, a;

    private static VoidHammerMode[] c;

    public static boolean $skidonion$1711277557;

    static {
        NativeLoader.___(0, VoidHammerMode.class);
        NativeRegistration.___0_40(VoidHammerMode.class);
    }

    private static native Object b(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.VoidHammerMode[] a();
}
