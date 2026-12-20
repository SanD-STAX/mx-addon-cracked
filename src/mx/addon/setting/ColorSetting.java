/*
 * [去混淆] 原类: a.a.a.b.a.b.b.a
 * [去混淆] 新类: mx.addon.setting.ColorSetting
 * [去混淆] 角色: ColorSetting - 颜色设置（含 Rainbow 与颜色回调）
 */
package mx.addon.setting;

import mx.addon.module.Colors;
import mx.addon.module.ColorsColorMode;
import java.awt.Color;
import java.util.function.BooleanSupplier;

public class ColorSetting extends mx.addon.setting.Setting {

    private boolean i;

    private boolean j;

    private boolean h;

    public static final mx.addon.math.CooldownTimer a = new mx.addon.math.CooldownTimer();

    private Color g;

    public static final float b = 4.0F;

    private final Color c;

    public boolean d = false;

    public boolean f;

    public boolean e = false;

    public ColorSetting e(boolean defaultRainbow) {
        this.h = defaultRainbow;
        this.d = defaultRainbow;
        return this;
    }

    public void b(Color value) {
        this.g = value;
    }

    public ColorSetting(String name, int defaultValue, BooleanSupplier visibilityIn) {
        this(name, new Color(defaultValue, true), visibilityIn);
    }

    public Color a() {
        if (this.d) {
            Colors var1 = Colors.MH;
            if (this.j && var1 != null && var1.mn.al() == ColorsColorMode.oi) {
                double var2 = Math.ceil((System.currentTimeMillis() * var1.mo.O() + var1.mq.O()) / 20.0);
                Color var7 = Color.getHSBColor((float) (var2 % 360.0 / 360.0), var1.mp.P() / 255.0F, 1.0F);
                this.b(new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), this.g.getAlpha()));
            } else {
                float[] var5 = Color.RGBtoHSB(this.g.getRed(), this.g.getGreen(), this.g.getBlue(), null);
                float var6 = (float) (a.b() * 0.36 * 4.0 / 20.0 % 361.0 / 360.0);
                Color var4 = Color.getHSBColor(var6, var5[1], var5[2]);
                this.b(new Color(var4.getRed(), var4.getGreen(), var4.getBlue(), this.g.getAlpha()));
            }
        }
        return this.g;
    }

    public void c(int value) {
        this.g = new Color(value, true);
    }

    public boolean k() {
        return this.h;
    }

    public void d(boolean rainbow) {
        this.d = rainbow;
    }

    public ColorSetting f(boolean value) {
        this.e = true;
        this.i = value;
        this.f = value;
        return this;
    }

    public ColorSetting h(String chinese) {
        super.l(chinese);
        return this;
    }

    public ColorSetting(String name, Color defaultValue) {
        super(name);
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        this.g = defaultValue;
        this.c = defaultValue;
    }

    public ColorSetting(String name) {
        this(name, new Color(255, 255, 255));
        this.h = true;
    }

    public ColorSetting g(boolean value) {
        this.j = value;
        return this;
    }

    public boolean j() {
        return this.i;
    }

    public ColorSetting(String name, int defaultValue) {
        this(name, new Color(defaultValue, true));
    }

    public ColorSetting(String name, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        this.c = this.g = new Color(255, 255, 255);
        this.h = true;
    }

    public Color i() {
        return this.c;
    }

    public ColorSetting(String name, Color defaultValue, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.f = false;
        this.h = false;
        this.i = false;
        this.j = true;
        this.g = defaultValue;
        this.c = defaultValue;
    }
}
