/*
 * [去混淆] 原类: a.a.a.a.b.c.b
 * [去混淆] 新类: mx.addon.render.text.FontFileLoader
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import java.awt.Font;
import com.mojang.blaze3d.vertex.PoseStack;

public class FontFileLoader implements TextLayout {

    final FontRenderer a;

    final float b;

    static Object c;

    @Override
    public void p(PoseStack matrices, String s, float x, float y, float r, float g, float b, float a, boolean dropShadow) {
        this.e(matrices, s, x, y, r, g, b, a);
    }

    @Override
    public float m(String text) {
        return this.l();
    }

    @Override
    public String q(String in, double width) {
        StringBuilder var4 = new StringBuilder();
        for (char var8 : in.toCharArray()) {
            if (this.k(var4.toString() + var8) >= width) {
                return var4.toString();
            }
            var4.append(var8);
        }
        return var4.toString();
    }

    @Override
    public void h(PoseStack matrices, String text, float x, float y, int i) {
        this.g(matrices, text, x - this.k(text) / 2.0F, y, i);
    }

    @Override
    public void e(PoseStack matrices, String text, float x, float y, float r, float g, float b, float a) {
        float var9 = (int) (a * 255.0F) / 255.0F;
        this.a.h(matrices, text, x, y - 3.0F, r, g, b, var9);
    }

    @Override
    public String r(String in, double width, boolean reverse) {
        return this.q(in, width);
    }

    @Override
    public float n() {
        return this.l();
    }

    @Override
    public void c(PoseStack matrices, String text, float x, float y, int color) {
        int var6 = color;
        if ((color & -67108864) == 0) {
            var6 = color | 0xFF000000;
        }
        float var7 = (var6 >> 24 & 0xFF) / 255.0F;
        float var8 = (var6 >> 16 & 0xFF) / 255.0F;
        float var9 = (var6 >> 8 & 0xFF) / 255.0F;
        float var10 = (var6 & 0xFF) / 255.0F;
        this.e(matrices, text, x, y, var8, var9, var10, var7);
    }

    @Override
    public void f(PoseStack matrices, String s, float x, float y, int offset, boolean hud) {
        this.a.j(matrices, s, x, y - 3.0F);
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      c = new Object[] { "abcdefg123" };

    }

    public FontRenderer a() {
        return this.a;
    }

    @Override
    public void j(PoseStack matrices, String text, double x, double y, float r, float g, float b, float a) {
        this.a.k(matrices, text, (float) x, (float) y, r, g, b, a);
    }

    @Override
    public void g(PoseStack matrices, String text, float x, float y, int offset) {
        this.f(matrices, text, x, y, offset, false);
    }

    public float b() {
        return this.b;
    }

    @Override
    public float l() {
        return this.a.m("abcdefg123");
    }

    @Override
    public float k(String text) {
        return this.a.l(text);
    }

    @Override
    public void o(PoseStack matrices, String s, float x, float y, int color, boolean dropShadow) {
        this.c(matrices, s, x, y, color);
    }

    public FontFileLoader(Font fnt, float si) {
        this.a = new FontRenderer(new Font[] { fnt }, si);
        this.b = si;
    }

    @Override
    public void i(PoseStack matrices, String text, double x, double y, int color) {
        int var8 = color;
        if ((color & -67108864) == 0) {
            var8 = color | 0xFF000000;
        }
        float var9 = (var8 >> 24 & 0xFF) / 255.0F;
        float var10 = (var8 >> 16 & 0xFF) / 255.0F;
        float var11 = (var8 >> 8 & 0xFF) / 255.0F;
        float var12 = (var8 & 0xFF) / 255.0F;
        this.j(matrices, text, x, y, var10, var11, var12, var9);
    }

    @Override
    public void d(PoseStack matrices, String text, double x, double y, int color) {
        this.c(matrices, text, (float) x, (float) y, color);
    }

    private static Object s(char var0) {
        return ((Object[]) c)[var0];
    }
}
