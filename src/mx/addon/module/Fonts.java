/*
 * [去混淆] 原类: a.a.a.b.a.a.i.L
 * [去混淆] 新类: mx.addon.module.Fonts
 * [去混淆] 真实模块名: Fonts
 * [去混淆] 角色: Client 分类模块类（真实模块名: Fonts）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Fonts extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting aZ;

    public final mx.addon.setting.EnumSetting lt;

    public final mx.addon.setting.DoubleSetting lh;

    public final mx.addon.setting.DoubleSetting RR;

    public static Fonts RN;

    public final mx.addon.setting.StringSetting font = this.bx(new mx.addon.setting.StringSetting((String) "Font", (String) "default").ag(this::GC));

    public final mx.addon.setting.StringSetting alternate = this.bx(new mx.addon.setting.StringSetting((String) "Alternate", (String) "msyh").ag(this::GC));

    public final mx.addon.setting.DoubleSetting RQ;

    public static boolean $skidonion$1917537825;

    @Override
    public void z() {
        mx.addon.manager.FontManager.c();
    }

    public void GC() {
        if (this.bb()) {
            try {
                if (mx.addon.manager.FontManager.a != null) {
                    mx.addon.manager.FontManager.a.close();
                }
                if (mx.addon.manager.FontManager.b != null) {
                    mx.addon.manager.FontManager.b.close();
                }
                if (this.font.ab().equals((String) "default")) {
                    if (this.alternate.ab().equals((String) "null")) {
                        mx.addon.manager.FontManager.a = mx.addon.manager.FontManager.f(this.lh.Q(), this.font.ab(), ((FontsStyle) this.lt.al()).t());
                        mx.addon.manager.FontManager.b = mx.addon.manager.FontManager.f(6.0F, this.font.ab(), ((FontsStyle) this.lt.al()).t());
                    } else {
                        mx.addon.manager.FontManager.a = mx.addon.manager.FontManager.d(this.lh.Q(), this.font.ab(), ((FontsStyle) this.lt.al()).t(), this.alternate.ab());
                        mx.addon.manager.FontManager.b = mx.addon.manager.FontManager.d(6.0F, this.font.ab(), ((FontsStyle) this.lt.al()).t(), this.alternate.ab());
                    }
                } else if (this.alternate.ab().equals((String) "null")) {
                    mx.addon.manager.FontManager.a = mx.addon.manager.FontManager.h(this.lh.Q(), this.font.ab(), ((FontsStyle) this.lt.al()).t());
                    mx.addon.manager.FontManager.b = mx.addon.manager.FontManager.h(6, this.font.ab(), ((FontsStyle) this.lt.al()).t());
                } else {
                    mx.addon.manager.FontManager.a = mx.addon.manager.FontManager.g(this.lh.Q(), this.font.ab(), ((FontsStyle) this.lt.al()).t(), this.alternate.ab());
                    mx.addon.manager.FontManager.b = mx.addon.manager.FontManager.g(6, this.font.ab(), ((FontsStyle) this.lt.al()).t(), this.alternate.ab());
                }
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }
    }

    @Override
    public void v() {
        this.GC();
    }

    public Fonts() {
        super((String) "Fonts", mx.addon.module.Category.Client);
        this.lt = this.bB(new mx.addon.setting.EnumSetting((String) "Style", FontsStyle.PLAIN).ao(this::GC));
        this.lh = this.bz(new mx.addon.setting.DoubleSetting((String) "Size", 8.0, 1.0, 15.0, 1.0).Y(this::GC));
        this.RQ = this.bz(new mx.addon.setting.DoubleSetting((String) "Shift", 0.0, -10.0, 10.0, 1.0).Y(this::GC));
        this.RR = this.bz(new mx.addon.setting.DoubleSetting((String) "Translate", 0.0, -10.0, 10.0, 1.0).Y(this::GC));
        this.aZ = this.bA(new mx.addon.setting.BooleanSetting((String) "Shadow", true));
        this.aU((String) "字体");
        RN = this;
    }

    static {
        NativeLoader.___(392, Fonts.class);
        NativeRegistration.___392_40(Fonts.class);
    }

    private static native Object GD(char var0);
}
