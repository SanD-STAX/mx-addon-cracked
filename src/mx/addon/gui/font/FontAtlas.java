/*
 * [去混淆] 原类: a.a.a.b.c.c.c
 * [去混淆] 新类: mx.addon.gui.font.FontAtlas
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.font;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.util.ArrayList;
import java.util.Objects;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.NativeImage.Format;

class FontAtlas {

    final int f;

    boolean k;

    int i;

    int h;

    boolean j;

    private final Char2ObjectArrayMap g = new Char2ObjectArrayMap();

    Font d;

    final char a;

    final char b;

    final ResourceLocation e;

    final Font c;

    public void f() {
        if (!this.j && !this.k) {
            int var1 = this.b - this.a - 1;
            int var2 = (int) (Math.ceil(Math.sqrt(var1)) * 1.5);
            this.g.clear();
            int var3 = 0;
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;
            int var8 = 0;
            int var9 = 0;
            ArrayList var10 = new ArrayList();
            AffineTransform var11 = new AffineTransform();
            for (FontRenderContext var12 = new FontRenderContext(var11, true, false); var3 <= var1; var4++) {
                char var13 = (char) (this.a + var3);
                Font var14 = this.e(var13);
                Rectangle2D var15 = var14.getStringBounds(String.valueOf(var13), var12);
                int var16 = (int) Math.ceil(var15.getWidth());
                int var17 = (int) Math.ceil(var15.getHeight());
                var3++;
                var5 = Math.max(var5, var7 + var16);
                var6 = Math.max(var6, var8 + var17);
                if (var4 >= var2) {
                    var7 = 0;
                    var8 += var9 + this.f;
                    var4 = 0;
                    var9 = 0;
                }
                var9 = Math.max(var9, var17);
                var10.add(new FontGlyphMetrics(var7, var8, var16, var17, var13, this));
                var7 += var16 + this.f;
            }
            BufferedImage var18 = new BufferedImage(Math.max(var5 + this.f, 1), Math.max(var6 + this.f, 1), 2);
            this.h = var18.getWidth();
            this.i = var18.getHeight();
            Graphics2D var19 = var18.createGraphics();
            var19.setColor(new Color(255, 255, 255, 0));
            var19.fillRect(0, 0, this.h, this.i);
            var19.setColor(Color.WHITE);
            var19.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
            var19.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            var19.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (FontGlyphMetrics var21 : (java.lang.Iterable<FontGlyphMetrics>) (var10)) {
                var19.setFont(this.e(var21.ad()));
                FontMetrics var22 = var19.getFontMetrics();
                var19.drawString(String.valueOf(var21.ad()), var21.Z(), var21.aa() + var22.getAscent());
                this.g.put(var21.ad(), var21);
            }
            if (!a(this.e, var18)) {
                this.k = true;
            } else {
                this.j = true;
            }
        }
    }

    public FontAtlas(char from, char to, Font font, ResourceLocation identifier, int padding) {
        this.j = false;
        this.k = false;
        this.a = from;
        this.b = to;
        this.c = font;
        this.e = identifier;
        this.f = padding;
    }

    private Font e(char c) {
        return this.c.canDisplay(c) ? this.c : Objects.requireNonNullElse(this.d, this.c);
    }

    public FontAtlas(char from, char to, Font font, Font secondFont, ResourceLocation identifier, int padding) {
        this(from, to, font, identifier, padding);
        this.d = secondFont;
    }

    public static boolean a(ResourceLocation i, BufferedImage bi) {
        NativeImage var2 = null;
        DynamicTexture var3 = null;
        try {
            int var4 = bi.getWidth();
            int var5 = bi.getHeight();
            var2 = new NativeImage(Format.RGBA, var4, var5, false);
            WritableRaster var6 = bi.getRaster();
            ColorModel var7 = bi.getColorModel();
            int var8 = var6.getNumBands();
            int var9 = var6.getDataBuffer().getDataType();
            Object var10 = switch(var9) {
                case 0 ->
                    new byte[var8];
                case 1 ->
                    new short[var8];
                default ->
                    throw new IllegalArgumentException("Unknown data buffer type: " + var9);
                case 3 ->
                    new int[var8];
                case 4 ->
                    new float[var8];
                case 5 ->
                    new double[var8];
            };
            for (int var11 = 0; var11 < var5; var11++) {
                for (int var12 = 0; var12 < var4; var12++) {
                    var6.getDataElements(var12, var11, var10);
                    int var13 = var7.getAlpha(var10);
                    int var14 = var7.getRed(var10);
                    int var15 = var7.getGreen(var10);
                    int var16 = var7.getBlue(var10);
                    int var17 = var13 << 24 | var16 << 16 | var15 << 8 | var14;
                    var2.setPixelRGBA(var12, var11, var17);
                }
            }
            var3 = new DynamicTexture(var2);
            if (RenderSystem.isOnRenderThread()) {
                var3.upload();
                Minecraft.getInstance().getTextureManager().register(i, var3);
            } else {
                final DynamicTexture texture = var3;
                RenderSystem.recordRenderCall(() -> {
                    texture.upload();
                    Minecraft.getInstance().getTextureManager().register(i, texture);
                });
            }
            return true;
        } catch (Throwable var18) {
            if (var3 != null) {
                var3.close();
            } else if (var2 != null) {
                var2.close();
            }
            var18.printStackTrace();
            return false;
        }
    }

    public FontGlyphMetrics b(char c) {
        if (!this.j && !this.k) {
            this.f();
        }
        return !this.j ? null : (FontGlyphMetrics) this.g.get(c);
    }

    public boolean d(char c) {
        return c >= this.a && c < this.b;
    }

    public void c() {
        Minecraft.getInstance().getTextureManager().release(this.e);
        this.g.clear();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
    }
}
