/*
 * [去混淆] 原类: a.a.a.a.b.c.d
 * [去混淆] 新类: mx.addon.render.text.TextRenderState
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.accessor.NativeImageAccessor;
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
import java.nio.IntBuffer;
import java.util.ArrayList;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.NativeImage.Format;
import org.lwjgl.system.MemoryUtil;

class TextRenderState {

    final Font[] d;

    final char c;

    int g;

    private final Char2ObjectArrayMap f = new Char2ObjectArrayMap();

    final ResourceLocation e;

    int h;

    boolean i = false;

    final char b;

    private static final int a = 5;

    public boolean c(char c) {
        return c >= this.b && c < this.c;
    }

    public void b() {
        Minecraft.getInstance().getTextureManager().release(this.e);
        this.f.clear();
        this.g = -1;
        this.h = -1;
        this.i = false;
    }

    public static void f(ResourceLocation i, BufferedImage bi) {
        try {
            int var2 = bi.getWidth();
            int var3 = bi.getHeight();
            NativeImage var4 = new NativeImage(Format.RGBA, var2, var3, false);
            long var5 = ((NativeImageAccessor)(Object) var4).getPointer();
            IntBuffer var7 = MemoryUtil.memIntBuffer(var5, var4.getWidth() * var4.getHeight());
            boolean var8 = false;
            WritableRaster var9 = bi.getRaster();
            ColorModel var10 = bi.getColorModel();
            int var11 = var9.getNumBands();
            int var12 = var9.getDataBuffer().getDataType();
            Object var13 = switch(var12) {
                case 0 ->
                    new byte[var11];
                case 1 ->
                    new short[var11];
                default ->
                    throw new IllegalArgumentException("Unknown data buffer type: " + var12);
                case 3 ->
                    new int[var11];
                case 4 ->
                    new float[var11];
                case 5 ->
                    new double[var11];
            };
            for (int var14 = 0; var14 < var3; var14++) {
                for (int var15 = 0; var15 < var2; var15++) {
                    var9.getDataElements(var15, var14, var13);
                    int var16 = var10.getAlpha(var13);
                    int var17 = var10.getRed(var13);
                    int var18 = var10.getGreen(var13);
                    int var19 = var10.getBlue(var13);
                    int var20 = var16 << 24 | var19 << 16 | var18 << 8 | var17;
                    var7.put(var20);
                }
            }
            DynamicTexture var22 = new DynamicTexture(var4);
            var22.upload();
            if (RenderSystem.isOnRenderThread()) {
                Minecraft.getInstance().getTextureManager().register(i, var22);
            } else {
                RenderSystem.recordRenderCall(() -> Minecraft.getInstance().getTextureManager().register(i, var22));
            }
        } catch (Throwable var21) {
            var21.printStackTrace();
        }
    }

    public void e() {
        if (!this.i) {
            int var1 = this.c - this.b - 1;
            int var2 = (int) (Math.ceil(Math.sqrt(var1)) * 1.5);
            this.f.clear();
            int var3 = 0;
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;
            int var8 = 0;
            int var9 = 0;
            ArrayList var10 = new ArrayList();
            AffineTransform var11 = new AffineTransform();
            for (FontRenderContext var12 = new FontRenderContext(var11, true, true); var3 <= var1; var4++) {
                char var13 = (char) (this.b + var3);
                Font var14 = this.d(var13);
                Rectangle2D var15 = var14.getStringBounds(String.valueOf(var13), var12);
                int var16 = (int) Math.ceil(var15.getWidth());
                int var17 = (int) Math.ceil(var15.getHeight());
                var3++;
                var5 = Math.max(var5, var7 + var16);
                var6 = Math.max(var6, var8 + var17);
                if (var4 >= var2) {
                    var7 = 0;
                    var8 += var9 + 5;
                    var4 = 0;
                    var9 = 0;
                }
                var9 = Math.max(var9, var17);
                var10.add(new TextMetrics(var7, var8, var16, var17, var13, this));
                var7 += var16 + 5;
            }
            BufferedImage var18 = new BufferedImage(Math.max(var5 + 5, 1), Math.max(var6 + 5, 1), 2);
            this.g = var18.getWidth();
            this.h = var18.getHeight();
            Graphics2D var19 = var18.createGraphics();
            var19.setColor(new Color(255, 255, 255, 0));
            var19.fillRect(0, 0, this.g, this.h);
            var19.setColor(Color.WHITE);
            var19.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            var19.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            var19.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (TextMetrics var21 : (java.lang.Iterable<TextMetrics>) (var10)) {
                var19.setFont(this.d(var21.ad()));
                FontMetrics var22 = var19.getFontMetrics();
                var19.drawString(String.valueOf(var21.ad()), var21.Z(), var21.aa() + var22.getAscent());
                this.f.put(var21.ad(), var21);
            }
            f(this.e, var18);
            this.i = true;
        }
    }

    private Font d(char c) {
        for (Font var5 : this.d) {
            if (var5.canDisplay(c)) {
                return var5;
            }
        }
        return this.d[0];
    }

    public TextMetrics a(char c) {
        if (!this.i) {
            this.e();
        }
        return (TextMetrics) this.f.get(c);
    }

    public TextRenderState(char from, char to, Font[] fonts, ResourceLocation identifier) {
        this.b = from;
        this.c = to;
        this.d = fonts;
        this.e = identifier;
    }
}
