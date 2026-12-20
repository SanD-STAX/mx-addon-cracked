/*
 * [去混淆] 原类: a.a.a.a.b.c.c
 * [去混淆] 新类: mx.addon.render.text.FontRenderer
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import mx.addon.module.Colors;
import com.google.common.base.Preconditions;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class FontRenderer implements Closeable {

    private final float d;

    private int i;

    private static char k;

    private final ObjectList e = new ObjectArrayList();

    private int g;

    private static Random l;

    private static char j;

    private final Char2ObjectArrayMap f = new Char2ObjectArrayMap();

    private Font[] h;

    private static int b;

    private static Object2ObjectArrayMap c;

    private static Char2IntArrayMap a;

    static Object m;

    public void k(PoseStack stack, String s, float x, float y, float r, float g, float b, float a) {
        this.h(stack, s, x - this.l(s) / 2.0F, y, r, g, b, a);
    }

    @Contract(value = "-> new", pure = true)
    @NotNull
    public static ResourceLocation p() {
        return ResourceLocation.fromNamespaceAndPath(("MXTOP").toLowerCase(), "temp/" + q(32));
    }

    public void h(@NotNull PoseStack stack, @NotNull String s, float x, float y, float r, float g, float b, float a) {
        this.i(stack, s, (float) (x + 0.5), (float) (y + 0.5), 0.0F, 0.0F, 0.0F, a, true);
        this.i(stack, s, x, y, r, g, b, a, false);
    }

    private static String q(int length) {
        return IntStream.range(0, length).mapToObj(operand -> String.valueOf((char) l.nextInt(97, 123))).collect(Collectors.joining());
    }

    public void i(@NotNull PoseStack stack, @NotNull String s, float x, float y, float r, float g, float b, float a, boolean shadow) {
        this.c();
        float var10 = r;
        float var11 = g;
        float var12 = b;
        stack.pushPose();
        stack.translate(x, y, 0.0F);
        stack.scale(1.0F / this.g, 1.0F / this.g, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        Tesselator var13 = Tesselator.getInstance();
        Matrix4f var14 = stack.last().pose();
        char[] var15 = s.toCharArray();
        float var16 = 0.0F;
        float var17 = 0.0F;
        boolean var18 = false;
        int var19 = 0;
        for (int var20 = 0; var20 < var15.length; var20++) {
            char var21 = var15[var20];
            if (var18) {
                var18 = false;
                char var22 = Character.toUpperCase(var21);
                if (mx.addon.render.text.FontRenderer.a.containsKey(var22) && !shadow) {
                    int var23 = mx.addon.render.text.FontRenderer.a.get(var22);
                    int[] var24 = o(var23);
                    var10 = var24[0] / 255.0F;
                    var11 = var24[1] / 255.0F;
                    var12 = var24[2] / 255.0F;
                } else if (var22 == 'R') {
                    var10 = r;
                    var11 = g;
                    var12 = b;
                }
            } else if (var21 == 167) {
                var18 = true;
            } else if (var21 == '\n') {
                var17 += this.m(s.substring(var19, var20)) * this.g;
                var16 = 0.0F;
                var19 = var20 + 1;
            } else {
                TextMetrics var41 = this.g(var21);
                if (var41.ad() != ' ') {
                    ResourceLocation var43 = var41.am().e;
                    TextStyle var45 = new TextStyle(var16, var17, var10, var11, var12, var41);
                    ((ObjectList) c.computeIfAbsent(var43, integer -> new ObjectArrayList())).add(var45);
                }
                var16 += var41.ab();
            }
        }
        ObjectIterator var39 = c.keySet().iterator();
        while (var39.hasNext()) {
            ResourceLocation var40 = (ResourceLocation) var39.next();
            RenderSystem.setShaderTexture(0, var40);
            List var42 = (List) c.get(var40);
            BufferBuilder var44 = var13.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            for (TextStyle var25 : (java.lang.Iterable<TextStyle>) (var42)) {
                float var26 = var25.a;
                float var27 = var25.b;
                float var28 = var25.c;
                float var29 = var25.d;
                float var30 = var25.e;
                TextMetrics var31 = var25.f;
                TextRenderState var32 = var31.am();
                float var33 = var31.ab();
                float var34 = var31.ac();
                float var35 = (float) var31.Z() / var32.g;
                float var36 = (float) var31.aa() / var32.h;
                float var37 = (float) (var31.Z() + var31.ab()) / var32.g;
                float var38 = (float) (var31.aa() + var31.ac()) / var32.h;
                var44.addVertex(var14, var26 + 0.0F, var27 + var34, 0.0F).setUv(var35, var38).setColor(var28, var29, var30, a);
                var44.addVertex(var14, var26 + var33, var27 + var34, 0.0F).setUv(var37, var38).setColor(var28, var29, var30, a);
                var44.addVertex(var14, var26 + var33, var27 + 0.0F, 0.0F).setUv(var37, var36).setColor(var28, var29, var30, a);
                var44.addVertex(var14, var26 + 0.0F, var27 + 0.0F, 0.0F).setUv(var35, var36).setColor(var28, var29, var30, a);
            }
            BufferUploader.drawWithShader(var44.buildOrThrow());
        }
        stack.popPose();
        c.clear();
    }

    public float l(String text) {
        char[] var2 = b(text).toCharArray();
        float var3 = 0.0F;
        float var4 = 0.0F;
        for (char var8 : var2) {
            if (var8 == '\n') {
                var4 = Math.max(var3, var4);
                var3 = 0.0F;
            } else {
                TextMetrics var9 = this.g(var8);
                float var10 = var9 == null ? 1.0F : var9.ab();
                var3 += var10 / this.g;
            }
        }
        return Math.max(var3, var4);
    }

    private void d(@NotNull Font[] fonts, float sizePx) {
        this.i = n();
        this.g = this.i;
        this.h = new Font[fonts.length];
        for (int var3 = 0; var3 < fonts.length; var3++) {
            this.h[var3] = fonts[var3].deriveFont(sizePx * this.g);
        }
    }

    public void j(@NotNull PoseStack stack, @NotNull String s, float x, float y) {
        this.c();
        stack.pushPose();
        stack.translate(x, y, 0.0F);
        stack.scale(1.0F / this.g, 1.0F / this.g, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        Tesselator var5 = Tesselator.getInstance();
        Matrix4f var6 = stack.last().pose();
        char[] var7 = s.toCharArray();
        float var8 = 0.0F;
        float var9 = 0.0F;
        int var10 = 0;
        float var11 = 1.0F;
        for (int var12 = 0; var12 < var7.length; var12++) {
            char var13 = var7[var12];
            Color var14 = Colors.MH.lU();
            var11 = var14.getAlpha() / 255.0F;
            if (var13 == '\n') {
                var9 += this.m(s.substring(var10, var12)) * this.g;
                var8 = 0.0F;
                var10 = var12 + 1;
            } else {
                TextMetrics var15 = this.g(var13);
                if (var15.ad() != ' ') {
                    ResourceLocation var16 = var15.am().e;
                    TextStyle var17 = new TextStyle(var8, var9, var14.getRed() / 255.0F, var14.getGreen() / 255.0F, var14.getBlue() / 255.0F, var15);
                    ((ObjectList) c.computeIfAbsent(var16, integer -> new ObjectArrayList())).add(var17);
                }
                var8 += var15.ab();
            }
        }
        ObjectIterator var31 = c.keySet().iterator();
        while (var31.hasNext()) {
            ResourceLocation var32 = (ResourceLocation) var31.next();
            RenderSystem.setShaderTexture(0, var32);
            List var33 = (List) c.get(var32);
            BufferBuilder var34 = var5.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            for (TextStyle var36 : (java.lang.Iterable<TextStyle>) (var33)) {
                float var18 = var36.a;
                float var19 = var36.b;
                float var20 = var36.c;
                float var21 = var36.d;
                float var22 = var36.e;
                TextMetrics var23 = var36.f;
                TextRenderState var24 = var23.am();
                float var25 = var23.ab();
                float var26 = var23.ac();
                float var27 = (float) var23.Z() / var24.g;
                float var28 = (float) var23.aa() / var24.h;
                float var29 = (float) (var23.Z() + var23.ab()) / var24.g;
                float var30 = (float) (var23.aa() + var23.ac()) / var24.h;
                var34.addVertex(var6, var18 + 0.0F, var19 + var26, 0.0F).setUv(var27, var30).setColor(var20, var21, var22, var11);
                var34.addVertex(var6, var18 + var25, var19 + var26, 0.0F).setUv(var29, var30).setColor(var20, var21, var22, var11);
                var34.addVertex(var6, var18 + var25, var19 + 0.0F, 0.0F).setUv(var29, var28).setColor(var20, var21, var22, var11);
                var34.addVertex(var6, var18 + 0.0F, var19 + 0.0F, 0.0F).setUv(var27, var28).setColor(var20, var21, var22, var11);
            }
            BufferUploader.drawWithShader(var34.buildOrThrow());
        }
        stack.popPose();
        c.clear();
    }

    private TextMetrics f(char glyph) {
        ObjectListIterator var2 = this.e.iterator();
        while (var2.hasNext()) {
            TextRenderState var3 = (TextRenderState) var2.next();
            if (var3.c(glyph)) {
                return var3.a(glyph);
            }
        }
        int var4 = a(glyph);
        TextRenderState var5 = this.e((char) var4, (char) (var4 + 256));
        return var5.a(glyph);
    }

    private static int a(int x) {
        return 256 * (int) Math.floor(x / 256.0);
    }

    @Override
    public void close() {
        ObjectListIterator var1 = this.e.iterator();
        while (var1.hasNext()) {
            TextRenderState var2 = (TextRenderState) var1.next();
            var2.b();
        }
        this.e.clear();
        this.f.clear();
    }

    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static int[] o(int in) {
        int var1 = in >> 16 & 0xFF;
        int var2 = in >> 8 & 0xFF;
        int var3 = in & 0xFF;
        return new int[] { var1, var2, var3 };
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      m = new Object[] { "MXTOP", "fonts.length == 0" };

        k = 'z';
        j = 'a';
        b = 256;
        a = new TextWidthMap();
        c = new Object2ObjectArrayMap();
        l = new Random();
    }

    public float m(String text) {
        char[] var2 = b(text).toCharArray();
        if (var2.length == 0) {
            var2 = new char[] { ' ' };
        }
        float var3 = 0.0F;
        float var4 = 0.0F;
        for (char var8 : var2) {
            if (var8 == '\n') {
                if (var3 == 0.0F) {
                    var3 = (float) this.g(' ').ac() / this.g;
                }
                var4 += var3;
                var3 = 0.0F;
            } else {
                TextMetrics var9 = this.g(var8);
                var3 = Math.max((float) var9.ac() / this.g, var3);
            }
        }
        return var3 + var4;
    }

    private void c() {
        int var1 = n();
        if (var1 != this.i) {
            this.close();
            this.d(this.h, this.d);
        }
    }

    @NotNull
    private TextRenderState e(char from, char to) {
        TextRenderState var3 = new TextRenderState(from, to, this.h, p());
        this.e.add(var3);
        return var3;
    }

    public static int n() {
        return (int) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale();
    }

    private TextMetrics g(char glyph) {
        return (TextMetrics) this.f.computeIfAbsent(glyph, this::f);
    }

    @NotNull
    public static String b(@NotNull String text) {
        char[] var1 = text.toCharArray();
        StringBuilder var2 = new StringBuilder();
        for (int var3 = 0; var3 < var1.length; var3++) {
            char var4 = var1[var3];
            if (var4 == 167) {
                var3++;
            } else {
                var2.append(var4);
            }
        }
        return var2.toString();
    }

    public FontRenderer(@NotNull Font[] fonts, float sizePx) {
        this.g = 0;
        this.i = -1;
        Preconditions.checkArgument(fonts.length > 0, "fonts.length == 0");
        this.d = sizePx;
        this.d(fonts, sizePx);
    }

    private static Object u(char var0) {
        return ((Object[]) m)[var0];
    }
}
