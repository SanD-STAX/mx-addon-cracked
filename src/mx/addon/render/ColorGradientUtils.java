/*
 * [去混淆] 原类: a.a.a.a.b.b.l
 * [去混淆] 新类: mx.addon.render.ColorGradientUtils
 * [去混淆] 运行语义名: ColorGradientUtils（render；依据: static color alpha and animated gradient string/value helpers）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import java.awt.Color;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ColorGradientUtils {

    private static char[] a;

    private static int[] b;

    public static boolean $skidonion$1572218376;

    public static int e(int color, int alpha) {
        return color & 16777215 | alpha << 24;
    }

    public static Color d(Color color, int alpha) {
        alpha = Math.max(Math.min(255, alpha), 0);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    public static String h(String text, Color start, Color end) {
        return j(text, start, end, false);
    }

    public static Color b(float f, float f2, float f3, float f4) {
        if (f2 < 0.0F || f2 > 100.0F) {
            throw new IllegalArgumentException((String) "Color parameter outside of expected range - Saturation");
        } else if (f3 < 0.0F || f3 > 100.0F) {
            throw new IllegalArgumentException((String) "Color parameter outside of expected range - Lightness");
        } else if (!(f4 < 0.0F) && !(f4 > 1.0F)) {
            f %= 360.0F;
            float var8;
            float var4 = f3 < 0.5 ? f3 * (1.0F + f2) : (f3 /= 100.0F) + (var8 = f2 / 100.0F) - var8 * f3;
            f2 = 2.0F * f3 - var4;
            float var7;
            f3 = Math.max(0.0F, c(f2, var4, (var7 = f / 360.0F) + 0.33333334F));
            float var5 = Math.max(0.0F, c(f2, var4, var7));
            f2 = Math.max(0.0F, c(f2, var4, var7 - 0.33333334F));
            f3 = Math.min(f3, 1.0F);
            var5 = Math.min(var5, 1.0F);
            f2 = Math.min(f2, 1.0F);
            return new Color(f3, var5, f2, f4);
        } else {
            throw new IllegalArgumentException((String) "Color parameter outside of expected range - Alpha");
        }
    }

    public static String m(Color color) {
        StringBuilder var1 = new StringBuilder(14);
        var1.append('§').append('x');
        var1.append('§').append(l(color.getRed() >> 4));
        var1.append('§').append(l(color.getRed() & 15));
        var1.append('§').append(l(color.getGreen() >> 4));
        var1.append('§').append(l(color.getGreen() & 15));
        var1.append('§').append(l(color.getBlue() >> 4));
        var1.append('§').append(l(color.getBlue() & 15));
        return var1.toString();
    }

    public static String k(String text, Color start, Color end, boolean animated, double speed) {
        if (text != null && !text.isEmpty()) {
            int var6 = text.length();
            StringBuilder var7 = new StringBuilder(var6 * 14);
            double var8 = animated ? System.currentTimeMillis() % 4000L / 4000.0 * Math.max(0.0, speed) : 0.0;
            for (int var10 = 0; var10 < var6; var10++) {
                char var11 = text.charAt(var10);
                if (var11 == ' ') {
                    var7.append(var11);
                } else {
                    double var12 = var6 <= 1 ? 0.0 : (double) var10 / (var6 - 1);
                    double var14 = animated ? (var12 + var8) % 1.0 : var12;
                    Color var16 = a(start, end, var14);
                    var7.append('§').append('x');
                    var7.append('§').append(l(var16.getRed() >> 4));
                    var7.append('§').append(l(var16.getRed() & 15));
                    var7.append('§').append(l(var16.getGreen() >> 4));
                    var7.append('§').append(l(var16.getGreen() & 15));
                    var7.append('§').append(l(var16.getBlue() >> 4));
                    var7.append('§').append(l(var16.getBlue() & 15));
                    var7.append(var11);
                }
            }
            return var7.toString();
        } else {
            return (String) "";
        }
    }

    static {
        NativeLoader.___(210, ColorGradientUtils.class);
        NativeRegistration.___210_70(ColorGradientUtils.class);
    }

    private static char l(int nibble) {
        return ((String) "0123456789abcdef").charAt(nibble & 15);
    }

    public static Color f(Color startColor, Color endColor, double index, int count, double speed) {
        double var7 = Math.abs((System.currentTimeMillis() * speed % 2000.0 / Float.intBitsToFloat(Float.floatToIntBits(0.0013786979F) ^ 2127476077) + index / count * Float.intBitsToFloat(Float.floatToIntBits(0.09192204F) ^ 2109489567)) % Float.intBitsToFloat(Float.floatToIntBits(0.7858098F) ^ 2135501525) - Float.intBitsToFloat(Float.floatToIntBits(6.46708F) ^ 2135880274));
        double var9 = var7 % Float.intBitsToFloat(Float.floatToIntBits(0.8992331F) ^ 2137404452);
        return a(startColor, endColor, var9);
    }

    public static Color g(Color color, double index, int count, double speed) {
        float[] var6 = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), var6);
        double var7 = Math.abs((System.currentTimeMillis() * speed % 2000.0 / Float.intBitsToFloat(Float.floatToIntBits(0.0013786979F) ^ 2127476077) + index / count * Float.intBitsToFloat(Float.floatToIntBits(0.09192204F) ^ 2109489567)) % Float.intBitsToFloat(Float.floatToIntBits(0.7858098F) ^ 2135501525) - Float.intBitsToFloat(Float.floatToIntBits(6.46708F) ^ 2135880274));
        var7 = Float.intBitsToFloat(Float.floatToIntBits(18.996923F) ^ 2123889075) + Float.intBitsToFloat(Float.floatToIntBits(2.7958195F) ^ 2134044341) * var7;
        var6[2] = (float) (var7 % Float.intBitsToFloat(Float.floatToIntBits(0.8992331F) ^ 2137404452));
        return new Color(Color.HSBtoRGB(var6[0], var6[1], var6[2]));
    }

    public static String o(Color color) {
        return "§" + n(color);
    }

    public static char n(Color color) {
        int var1 = 0;
        double var2 = Double.MAX_VALUE;
        for (int var4 = 0; var4 < b.length; var4++) {
            int var5 = b[var4];
            int var6 = (var5 >> 16 & 0xFF) - color.getRed();
            int var7 = (var5 >> 8 & 0xFF) - color.getGreen();
            int var8 = (var5 & 0xFF) - color.getBlue();
            double var9 = var6 * var6 + var7 * var7 + var8 * var8;
            if (var9 < var2) {
                var2 = var9;
                var1 = var4;
            }
        }
        return a[var1];
    }

    public static String i(String text, Color start, Color end, double speed) {
        return k(text, start, end, true, speed);
    }

    public static Color a(Color startColor, Color endColor, double progress) {
        progress = Math.min(Math.max(progress, 0.0), 1.0);
        int var4 = startColor.getRed();
        int var5 = startColor.getGreen();
        int var6 = startColor.getBlue();
        int var7 = startColor.getAlpha();
        int var8 = endColor.getRed();
        int var9 = endColor.getGreen();
        int var10 = endColor.getBlue();
        int var11 = endColor.getAlpha();
        return new Color(Math.min((int) (var4 + (var8 - var4) * progress), 255), Math.min((int) (var5 + (var9 - var5) * progress), 255), Math.min((int) (var6 + (var10 - var6) * progress), 255), Math.min((int) (var7 + (var11 - var7) * progress), 255));
    }

    private static float c(float f, float f2, float f3) {
        if (f3 < 0.0F) {
            f3++;
        }
        if (f3 > 1.0F) {
            f3--;
        }
        if (6.0F * f3 < 1.0F) {
            return f + (f2 - f) * 6.0F * f3;
        } else if (2.0F * f3 < 1.0F) {
            return f2;
        } else {
            return 3.0F * f3 < 2.0F ? f + (f2 - f) * 6.0F * (0.6666667F - f3) : f;
        }
    }

    public static String j(String text, Color start, Color end, boolean animated) {
        return k(text, start, end, animated, 1.0);
    }

    private static native Object p(char var0);
}
