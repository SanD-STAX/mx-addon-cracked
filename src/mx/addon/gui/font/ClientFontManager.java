/*
 * [去混淆] 原类: a.a.a.b.c.c.b
 * [去混淆] 新类: mx.addon.gui.font.ClientFontManager
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.font;

import mx.addon.render.WorldRenderHelper;
import mx.addon.module.ClickGuiStyle;
import mx.addon.module.ClickGui;
import mx.addon.module.ClickGuiColorMode;
import mx.addon.gui.ClickGuiScreen;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class ClientFontManager implements Closeable {

    private int i;

    private Font L;

    private Future N;

    private boolean O;

    private final ObjectList e;

    private final int I;

    private final Char2ObjectArrayMap f;

    private final String K;

    private static Char2IntArrayMap a;

    private Font M;

    private static ExecutorService G;

    private final int J;

    private final float d;

    private final Object2ObjectMap H = new Object2ObjectOpenHashMap();

    private int g;

    static Object P;

    public ClientFontManager(Font font, float sizePx) {
        this(font, sizePx, 256, 5, null);
    }

    @Nullable
    private FontGlyphMetrics O(char glyph) {
        return (FontGlyphMetrics) this.f.computeIfAbsent(glyph, this::N);
    }

    public ClientFontManager(Font font, Font secondFont, float sizePx, int charactersPerPage, int paddingBetweenCharacters, @Nullable String prebakeCharacters) {
        this(font, sizePx, charactersPerPage, paddingBetweenCharacters, prebakeCharacters);
        this.M = secondFont.deriveFont(sizePx * this.g);
    }

    public void T(PoseStack stack, String s, double x, double y, int color) {
        float var8 = (color >> 16 & 0xFF) / 255.0F;
        float var9 = (color >> 8 & 0xFF) / 255.0F;
        float var10 = (color & 0xFF) / 255.0F;
        float var11 = (color >> 24 & 0xFF) / 255.0F;
        this.V(stack, s, (float) x, (float) y, var8, var9, var10, var11);
    }

    public void S(PoseStack stack, String s, double x, double y, Color color, boolean shadow) {
        this.i(stack, s, (float) x, (float) y, color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha(), shadow);
    }

    public void X(PoseStack stack, String s, double x, double y, Color color) {
        this.V(stack, s, (float) (x - this.Y(s) / 2.0F), (float) y, color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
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
                    var3 = this.O(' ') == null ? 0.0F : (float) Objects.requireNonNull(this.O(' ')).ac() / this.g;
                }
                var4 += var3;
                var3 = 0.0F;
            } else {
                FontGlyphMetrics var9 = this.O(var8);
                var3 = Math.max(var9 == null ? 0.0F : (float) var9.ac() / this.g, var3);
            }
        }
        return var3 + var4;
    }

    private Future L() {
        return G.submit(() -> {
            for (char var4 : this.K.toCharArray()) {
                if (Thread.interrupted()) {
                    break;
                }
                this.O(var4);
            }
            return null;
        });
    }

    private static String I() {
        return IntStream.range(0, 32).mapToObj(operand -> String.valueOf((char) new Random().nextInt(97, 123))).collect(Collectors.joining());
    }

    public void W(PoseStack stack, String s, double x, double y, int color) {
        float var8 = (color >> 16 & 0xFF) / 255.0F;
        float var9 = (color >> 8 & 0xFF) / 255.0F;
        float var10 = (color & 0xFF) / 255.0F;
        float var11 = (color >> 24 & 0xFF) / 255.0F;
        this.V(stack, s, (float) (x - this.Y(s) / 2.0F), (float) y, var8, var9, var10, var11);
    }

    public ClientFontManager(Font font, float sizePx, int charactersPerPage, int paddingBetweenCharacters, @Nullable String prebakeCharacters) {
        this.e = new ObjectArrayList();
        this.f = new Char2ObjectArrayMap();
        this.g = 0;
        this.i = -1;
        this.d = sizePx;
        this.I = charactersPerPage;
        this.J = paddingBetweenCharacters;
        this.K = prebakeCharacters;
        this.K(font, sizePx);
    }

    public void i(PoseStack stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec, boolean shadow) {
        if (this.N != null && !this.N.isDone()) {
            try {
                this.N.get();
            } catch (ExecutionException | InterruptedException var48) {
            }
        }
        this.c();
        float var10 = r;
        float var11 = g;
        float var12 = elementCodec;
        float var13 = r;
        float var14 = g;
        float var15 = elementCodec;
        boolean var16 = this.ac();
        if (var16) {
            Color var17 = ClickGui.lH().lX(y / 10.0);
            var10 = var17.getRed() / 255.0F;
            var11 = var17.getGreen() / 255.0F;
            var12 = var17.getBlue() / 255.0F;
            var13 = var10;
            var14 = var11;
            var15 = var12;
        }
        stack.pushPose();
        stack.translate(J(x, 1), J(y, 1), 0.0);
        stack.scale(1.0F / this.g, 1.0F / this.g, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        GL11.glTexParameteri(3553, 10241, 9729);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        Matrix4f var51 = stack.last().pose();
        char[] var18 = s.toCharArray();
        float var19 = 0.0F;
        float var20 = 0.0F;
        boolean var21 = false;
        int var22 = 0;
        synchronized (this.H) {
            try {
                for (int var24 = 0; var24 < var18.length; var24++) {
                    char var25 = var18[var24];
                    if (var21) {
                        var21 = false;
                        char var26 = Character.toUpperCase(var25);
                        if (a.containsKey(var26)) {
                            int var27 = a.get(var26);
                            int[] var28 = o(var27);
                            var13 = var28[0] / 255.0F;
                            var14 = var28[1] / 255.0F;
                            var15 = var28[2] / 255.0F;
                        } else if (var26 == 'R') {
                            var13 = var10;
                            var14 = var11;
                            var15 = var12;
                        }
                    } else if (var25 == 167) {
                        var21 = true;
                    } else if (var25 == '\n') {
                        var20 += this.m(s.substring(var22, var24)) * this.g;
                        var19 = 0.0F;
                        var22 = var24 + 1;
                        if (var16) {
                            Color var54 = ClickGui.lH().lX((y + var20) / 10.0);
                            var10 = var54.getRed() / 255.0F;
                            var11 = var54.getGreen() / 255.0F;
                            var12 = var54.getBlue() / 255.0F;
                            var13 = var10;
                            var14 = var11;
                            var15 = var12;
                        }
                    } else {
                        FontGlyphMetrics var55 = this.O(var25);
                        if (var55 != null) {
                            if (var55.ad() != ' ') {
                                ResourceLocation var57 = var55.ae().e;
                                if (shadow) {
                                    FontGlyph var59 = new FontGlyph(var19 + 1.0F, var20 + 1.0F, 0.0F, 0.0F, 0.0F, var55);
                                    ((ObjectList) this.H.computeIfAbsent(var57, integer -> new ObjectArrayList())).add(var59);
                                }
                                FontGlyph var60 = new FontGlyph(var19, var20, var13, var14, var15, var55);
                                ((ObjectList) this.H.computeIfAbsent(var57, integer -> new ObjectArrayList())).add(var60);
                            }
                            var19 += var55.ab();
                        }
                    }
                }
                ObjectIterator var52 = this.H.keySet().iterator();
                while (var52.hasNext()) {
                    ResourceLocation var53 = (ResourceLocation) var52.next();
                    RenderSystem.setShaderTexture(0, var53);
                    List var56 = (List) this.H.get(var53);
                    BufferBuilder var58 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                    for (FontGlyph var29 : (java.lang.Iterable<FontGlyph>) (var56)) {
                        float var30 = var29.a;
                        float var31 = var29.b;
                        float var32 = var29.c;
                        float var33 = var29.d;
                        float var34 = var29.z;
                        FontGlyphMetrics var35 = var29.A;
                        FontAtlas var36 = var35.ae();
                        float var37 = var35.ab();
                        float var38 = var35.ac();
                        float var39 = (float) var35.Z() / var36.h;
                        float var40 = (float) var35.aa() / var36.i;
                        float var41 = (float) (var35.Z() + var35.ab()) / var36.h;
                        float var42 = (float) (var35.aa() + var35.ac()) / var36.i;
                        var58.addVertex(var51, var30 + 0.0F, var31 + var38, 0.0F).setUv(var39, var42).setColor(var32, var33, var34, keyCodec);
                        var58.addVertex(var51, var30 + var37, var31 + var38, 0.0F).setUv(var41, var42).setColor(var32, var33, var34, keyCodec);
                        var58.addVertex(var51, var30 + var37, var31 + 0.0F, 0.0F).setUv(var41, var40).setColor(var32, var33, var34, keyCodec);
                        var58.addVertex(var51, var30 + 0.0F, var31 + 0.0F, 0.0F).setUv(var39, var40).setColor(var32, var33, var34, keyCodec);
                    }
                    WorldRenderHelper.fn(var58);
                }
            } finally {
                this.H.clear();
            }
        }
        stack.popPose();
    }

    @Override
    public void close() {
        try {
            if (this.N != null && !this.N.isDone() && !this.N.isCancelled()) {
                this.N.cancel(true);
                this.N.get();
                this.N = null;
            }
            ObjectListIterator var1 = this.e.iterator();
            while (var1.hasNext()) {
                FontAtlas var2 = (FontAtlas) var1.next();
                var2.c();
            }
            this.e.clear();
            this.f.clear();
            this.O = false;
        } catch (Exception var3) {
        }
    }

    private void K(Font font, float sizePx) {
        if (this.O) {
            throw new IllegalStateException("Double call to init()");
        } else {
            this.O = true;
            this.g = this.i = mx.addon.render.MinecraftHolder.Bh != null && mx.addon.render.MinecraftHolder.Bh.getWindow() != null ? (int) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale() : 2;
            this.L = font.deriveFont(sizePx * this.g);
            if (this.K != null && !this.K.isEmpty()) {
                this.N = this.L();
            }
        }
    }

    @Contract(value = "-> new", pure = true)
    @NotNull
    public static ResourceLocation p() {
        return ResourceLocation.fromNamespaceAndPath("mxclient", "temp/" + I());
    }

    public static String b(String text) {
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

    public float aa() {
        return this.m("A");
    }

    public void ab(PoseStack matrices, String s, float x, float y) {
        this.j(matrices, s, x - this.Y(s) / 2.0F, y);
    }

    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public static int[] o(int in) {
        int var1 = in >> 16 & 0xFF;
        int var2 = in >> 8 & 0xFF;
        int var3 = in & 0xFF;
        return new int[] { var1, var2, var3 };
    }

    private static int H(int x, int n) {
        return n * (int) Math.floor((double) x / n);
    }

    public void Q(PoseStack stack, String s, double x, double y, Color color) {
        this.h(stack, s, (float) x, (float) y, color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha());
    }

    public float Y(String text) {
        char[] var2 = b(text).toCharArray();
        float var3 = 0.0F;
        float var4 = 0.0F;
        for (char var8 : var2) {
            if (var8 == '\n') {
                var4 = Math.max(var3, var4);
                var3 = 0.0F;
            } else {
                FontGlyphMetrics var9 = this.O(var8);
                var3 += var9 == null ? 0.0F : (float) var9.ab() / this.g;
            }
        }
        return Math.max(var3, var4);
    }

    public void j(PoseStack stack, String s, float x, float y) {
        this.h(stack, s, x, y, 255.0F, 255.0F, 255.0F, 255.0F);
    }

    public void V(PoseStack stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        this.i(stack, s, x, y, r, g, elementCodec, keyCodec, true);
    }

    public void k(PoseStack stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        this.V(stack, s, x - this.Y(s) / 2.0F, y, r, g, elementCodec, keyCodec);
    }

    public void R(PoseStack stack, String s, double x, double y, int color, boolean shadow) {
        float var9 = (color >> 16 & 0xFF) / 255.0F;
        float var10 = (color >> 8 & 0xFF) / 255.0F;
        float var11 = (color & 0xFF) / 255.0F;
        float var12 = (color >> 24 & 0xFF) / 255.0F;
        this.i(stack, s, (float) x, (float) y, var9, var10, var11, var12, shadow);
    }

    private void c() {
        int var1 = mx.addon.render.MinecraftHolder.Bh != null && mx.addon.render.MinecraftHolder.Bh.getWindow() != null ? (int) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale() : 2;
        if (var1 != this.i) {
            this.close();
            this.K(this.L, this.d);
            if (this.M != null) {
                this.M = this.M.deriveFont(this.d * this.g);
            }
        }
    }

    public void h(PoseStack stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec) {
        this.i(stack, s, x, y, r, g, elementCodec, keyCodec, false);
    }

    public float Z(String str) {
        return this.m(str);
    }

    private FontAtlas M(char from, char to) {
        FontAtlas var3 = this.M != null ? new FontAtlas(from, to, this.L, this.M, p(), this.J) : new FontAtlas(from, to, this.L, p(), this.J);
        this.e.add(var3);
        return var3;
    }

    public void U(PoseStack stack, String s, double x, double y, Color color) {
        this.V(stack, s, (float) x, (float) y, color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha());
    }

    public static double J(double n, int point) {
        if (point == 0) {
            return Math.floor(n);
        } else {
            double var3 = Math.pow(10.0, point);
            return Math.round(n * var3) / var3;
        }
    }

    public ClientFontManager(Font font, Font secondFont, float sizePx) {
        this(font, secondFont, sizePx, 256, 5, null);
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      P = new Object[] { "Double call to init()", "mxclient", "A" };

        a = new GlyphWidthMap();
        G = Executors.newCachedThreadPool();
    }

    private boolean ac() {
        if (mx.addon.render.MinecraftHolder.Bh == null || mx.addon.render.MinecraftHolder.Bh.screen == null) {
            return false;
        } else if (!(mx.addon.render.MinecraftHolder.Bh.screen instanceof ClickGuiScreen)) {
            return false;
        } else {
            ClickGui var1 = ClickGui.lH();
            return var1 == null ? false : var1.lt.al() != ClickGuiStyle.RainbowDelay && var1.mm.u() && var1.mn.al() == ClickGuiColorMode.dA;
        }
    }

    public void P(PoseStack stack, String s, double x, double y, int color) {
        float var8 = (color >> 16 & 0xFF) / 255.0F;
        float var9 = (color >> 8 & 0xFF) / 255.0F;
        float var10 = (color & 0xFF) / 255.0F;
        float var11 = (color >> 24 & 0xFF) / 255.0F;
        this.h(stack, s, (float) x, (float) y, var8, var9, var10, var11);
    }

    private FontGlyphMetrics N(char glyph) {
        ObjectListIterator var2 = this.e.iterator();
        while (var2.hasNext()) {
            FontAtlas var3 = (FontAtlas) var2.next();
            if (var3.d(glyph)) {
                return var3.b(glyph);
            }
        }
        int var4 = H(glyph, this.I);
        FontAtlas var5 = this.M((char) var4, (char) (var4 + this.I));
        return var5.b(glyph);
    }

    private static Object ah(char var0) {
        return ((Object[]) P)[var0];
    }
}
