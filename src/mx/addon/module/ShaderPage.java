/*
 * [去混淆] 原类: a.a.a.b.a.a.f.f
 * [去混淆] 新类: mx.addon.module.ShaderPage
 * [去混淆] 枚举语义名: ShaderPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

enum ShaderPage {

    aR, aQ, aS;

    private static ShaderPage[] aT;

    public static boolean $skidonion$1339719274;

    static {
        NativeLoader.___(68, ShaderPage.class);
        NativeRegistration.___68_40(ShaderPage.class);
    }

    private static native Object z(char var0);
}
