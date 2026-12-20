/*
 * [去混淆] 原类: a.a.a.b.a.a.i.H
 * [去混淆] 新类: mx.addon.module.Colors
 * [去混淆] 真实模块名: Colors
 * [去混淆] 角色: Client 分类模块类（真实模块名: Colors）
 */
package mx.addon.module;

import java.awt.Color;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Colors extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting mo;

    public final mx.addon.setting.DoubleSetting mp;

    public final mx.addon.setting.EnumSetting mn = this.bB(new mx.addon.setting.EnumSetting((String) "ColorMode", ColorsColorMode.oh));

    public static Colors MH;

    public final mx.addon.setting.DoubleSetting mq;

    public static boolean $skidonion$1933951295;

    static {
        NativeLoader.___(329, Colors.class);
        NativeRegistration.___329_10(Colors.class);
    }

    public Colors() {
        super((String) "Colors", mx.addon.module.Category.Client);
        this.mo = this.bz(new mx.addon.setting.DoubleSetting((String) "RainbowSpeed", 4.0, 1.0, 10.0, 0.1, () -> this.mn.al() == ColorsColorMode.oi));
        this.mp = this.bz(new mx.addon.setting.DoubleSetting((String) "Saturation", 130.0, 1.0, 255.0, () -> this.mn.al() == ColorsColorMode.oi));
        this.mq = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 350, 0, 1000, () -> this.mn.al() == ColorsColorMode.oi));
        this.aU((String) "颜色");
        MH = this;
    }

    @Override
    public void bk() {
        this.bu = true;
    }

    @Override
    public void bl() {
        this.bu = true;
    }

    @Override
    public boolean bb() {
        return true;
    }

    public Color lV(double delay) {
        if (this.mn.al() == ColorsColorMode.oi) {
            double var3 = Math.ceil((System.currentTimeMillis() * this.mo.O() + delay * this.mq.O()) / 20.0);
            return Color.getHSBColor((float) (var3 % 360.0 / 360.0), this.mp.P() / 255.0F, 1.0F);
        } else {
            return new Color(255, 0, 0);
        }
    }

    public Color lU() {
        return this.lV(0.0);
    }

    private static native Object a(char var0);
}
