/*
 * [去混淆] 原类: a.a.a.b.a.a.i.z
 * [去混淆] 新类: mx.addon.module.FontsStyleBold
 * [去混淆] 运行语义名: FontsStyleBold（module；依据: FontsStyle enum constant subclass BOLD）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class FontsStyleBold {

    public int t() {
        return 1;
    }

    static {
        NativeLoader.___(254, FontsStyleBold.class);
        NativeRegistration.___254_10(FontsStyleBold.class);
    }
}
