/*
 * [去混淆] 原类: a.a.a.b.a.a.i.E
 * [去混淆] 新类: mx.addon.module.ClickGuiStyle
 * [去混淆] 枚举语义名: ClickGuiStyle（设置标签: Style）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum ClickGuiStyle {
    Static("\u9759\u6001"),
    RainbowDelay("\u5f69\u8679\u6e10\u53d8"),
    SimpleRainbow("\u7b80\u6613\u5f69\u8679"),
    Spectrum("\u5149\u8c31"),
    Pulse("\u8109\u51b2"),
    Hologram("\u5168\u606f"),
    LiquidGlass("Liquid Glass")
;

    private final String jE;

    private static ClickGuiStyle[] jF;

    public static boolean $skidonion$1081553091;

    static {
        NativeLoader.___(311, ClickGuiStyle.class);
        NativeRegistration.___311_00(ClickGuiStyle.class);
    }

    private ClickGuiStyle(String displayName) {
        this.jE = displayName;
    }

    public String aU() {
        if (this == LiquidGlass) {
            return (String) "Liquid Glass";
        } else {
            return ClientSetting.Xp != null && ClientSetting.Xp.chinese.u() ? this.jE : this.name();
        }
    }

    private static native Object aW(char var0);
}
