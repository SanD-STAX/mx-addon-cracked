/*
 * [去混淆] 原类: a.a.a.b.a.a.i.e
 * [去混淆] 新类: mx.addon.module.FontsStyle
 * [去混淆] 枚举语义名: FontsStyle（设置标签: Style）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 * [重构] 常量顺序 = 实测 ordinal/values() 顺序：PLAIN, BOLD, ITALIC
 * [重构] 各常量委托给原 ProGuard 抽出的兄弟实现类 FontsStyle*
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum FontsStyle {

    PLAIN { @Override public int t() { return new FontsStylePlain().t(); } },
    BOLD { @Override public int t() { return new FontsStyleBold().t(); } },
    ITALIC { @Override public int t() { return new FontsStyleItalic().t(); } };

    private static FontsStyle[] bs;

    public static boolean $skidonion$2013457074;

    static {
        NativeLoader.___(81, FontsStyle.class);
        NativeRegistration.___81_00(FontsStyle.class);
    }

    public abstract int t();

    private static native Object F(char var0);
}
