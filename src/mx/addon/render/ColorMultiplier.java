/*
 * [去混淆] 原类: a.a.a.a.b.b.i
 * [去混淆] 新类: mx.addon.render.ColorMultiplier
 * [去混淆] 运行语义名: ColorMultiplier（render；依据: static Color a(Color, float multiplier) brightness helper）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import java.awt.Color;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class ColorMultiplier {

    public static int B;

    public static float x;

    public static Color n;

    public static int D;

    public static float A;

    public static Color f;

    public static Color j;

    public static int C;

    public static Color l;

    public static float p;

    public static Color g;

    public static Color d;

    public static float z;

    public static Color h;

    public static float t;

    public static Color i;

    public static float r;

    public static Color o;

    public static Color k;

    public static Color e;

    public static float u;

    public static Color c;

    public static Color a;

    public static float s;

    public static Color m;

    public static Color b;

    public static float q;

    public static float v;

    public static float w;

    public static float y;

    public static Color a(Color color, float multiplier) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.round(color.getAlpha() * Math.clamp(multiplier, 0.0F, 1.0F)));
    }

    static {
        NativeLoader.___(171, ColorMultiplier.class);
        NativeRegistration.___171_10(ColorMultiplier.class);
    }

    private ColorMultiplier() {
    }
}
