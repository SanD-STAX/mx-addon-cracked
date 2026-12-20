/*
 * [去混淆] 原类: a.a.a.b.a.a.i.a
 * [去混淆] 新类: mx.addon.module.FontsStyleItalic
 * [去混淆] 运行语义名: FontsStyleItalic（module；依据: FontsStyle enum constant subclass ITALIC）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class FontsStyleItalic {

    public int t() {
        return 2;
    }

    static {
        NativeLoader.___(57, FontsStyleItalic.class);
        NativeRegistration.___57_10(FontsStyleItalic.class);
    }
}
