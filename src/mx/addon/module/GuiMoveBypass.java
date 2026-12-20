/*
 * [去混淆] 原类: a.a.a.b.a.a.g.d
 * [去混淆] 新类: mx.addon.module.GuiMoveBypass
 * [去混淆] 枚举语义名: GuiMoveBypass（设置标签: GuiMoveBypass）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum GuiMoveBypass {

    U, V, T, W, S;

    private static GuiMoveBypass[] X;

    public static boolean $skidonion$64310603;

    static {
        NativeLoader.___(28, GuiMoveBypass.class);
        NativeRegistration.___28_40(GuiMoveBypass.class);
    }

    private static native Object o(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.GuiMoveBypass[] n();
}
