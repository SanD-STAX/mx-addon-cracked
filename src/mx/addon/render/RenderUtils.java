/*
 * [去混淆] 原类: a.a.a.a.b.b.c
 * [去混淆] 新类: mx.addon.render.RenderUtils
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render;

import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Stack;
import java.util.function.BiConsumer;
import java.util.function.DoubleFunction;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RenderUtils implements mx.addon.render.MinecraftHolder {

    public static HashMap dw;

    private static float[] du;

    public static HashMap dx;

    static Stack dy;

    public static mx.addon.render.pipeline.RenderPipeline04 do_;

    private static int dq;

    private static mx.addon.render.pipeline.RenderPipeline01 dp;

    private static float ds;

    private static HashMap dk;

    private static boolean dv;

    public static mx.addon.render.pipeline.RenderPipeline02 dl;

    private static float dr;

    public static mx.addon.render.pipeline.RenderPipeline05 dn;

    public static mx.addon.render.pipeline.RenderPipeline03 dm;

    private static float[] dt;

    public static boolean $skidonion$557552055;

    public static void dQ(PoseStack matrices, float cx, float cy, float r, Color c) {
        dR(matrices, cx, cy, r, c, 1.25F, 64);
    }

    public static boolean em() {
        mx.addon.module.ClickGui var0 = mx.addon.module.ClickGui.lH();
        return eP() || var0 != null && var0.mc() && (Bh.screen instanceof mx.addon.gui.ClickGuiScreen || var0.mD > 0.001);
    }

    public static Color eF(int speed, int index, float saturation, float brightness, float opacity) {
        int var5 = (int) ((System.currentTimeMillis() / speed + index) % 360L);
        float var6 = var5 / 360.0F;
        Color var7 = new Color(Color.HSBtoRGB(var6, saturation, brightness));
        return new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.max(0, Math.min(255, (int) (opacity * 255.0F))));
    }

    public static void eK(PoseStack matrices, float x, float y, float width, float height, float alpha, Color c1, Color c2, Color c3, Color c4) {
        eL(matrices, x, y, width, height, mx.addon.module.HudEditor.rD.rH.P(), alpha, c1, c2, c3, c4);
    }

    public static void dI(PoseStack matrices, float x, float y, float width, float height, Color c) {
        dH(matrices, x, y, width, height, c.getRGB());
    }

    public static void fk() {
        dy.pop();
        if (dy.empty()) {
            fi();
        } else {
            ScreenRect var0 = (ScreenRect) dy.peek();
            fh(var0.F, var0.G, var0.H, var0.I);
        }
    }

    public static void dD(PoseStack matrices, float x1, float y1, float x2, float y2, Color startColor, Color endColor) {
        Matrix4f var7 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x1, y1, 0.0F).setColor(startColor.getRGB());
        var8.addVertex(var7, x2, y1, 0.0F).setColor(startColor.getRGB());
        var8.addVertex(var7, x2, y2, 0.0F).setColor(endColor.getRGB());
        var8.addVertex(var7, x1, y2, 0.0F).setColor(endColor.getRGB());
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static void fn(BufferBuilder bb) {
        MeshData var1 = bb.build();
        if (var1 != null) {
            BufferUploader.drawWithShader(var1);
        }
    }

    public static void ep() {
        if (dq > 0) {
            try {
                dp.w();
            } finally {
                dq--;
                dr = dt[dq];
                ds = du[dq];
            }
        }
    }

    public static void dY(PoseStack matrices, float x, float y, float width, float height, float radius, int seg, float speed, int alpha) {
        Matrix4f var9 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var10 = Tesselator.getInstance().begin(Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        float var11 = Math.min(radius, Math.min(width, height) / 2.0F);
        float var12 = x + var11;
        float var13 = y + var11;
        float var14 = x + width - var11;
        float var15 = y + height - var11;
        double var16 = (double) (System.currentTimeMillis() % (long) (1000.0F / Math.max(0.001F, speed))) / (1000.0F / Math.max(0.001F, speed));
        for (int var18 = 0; var18 <= seg; var18++) {
            double var19 = (-Math.PI / 2) + var18 * (Math.PI / 2) / seg;
            float var21 = (float) ((var19 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var22 = Color.HSBtoRGB(var21, 1.0F, 1.0F);
            int var23 = alpha << 24 | var22 & 16777215;
            var10.addVertex(var9, (float) (var14 + Math.cos(var19) * var11), (float) (var13 + Math.sin(var19) * var11), 0.0F).setColor(var23);
        }
        for (int var32 = 0; var32 <= seg; var32++) {
            double var35 = 0.0 + var32 * (Math.PI / 2) / seg;
            float var38 = (float) ((var35 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var41 = Color.HSBtoRGB(var38, 1.0F, 1.0F);
            int var44 = alpha << 24 | var41 & 16777215;
            var10.addVertex(var9, (float) (var14 + Math.cos(var35) * var11), (float) (var15 + Math.sin(var35) * var11), 0.0F).setColor(var44);
        }
        for (int var33 = 0; var33 <= seg; var33++) {
            double var36 = (Math.PI / 2) + var33 * (Math.PI / 2) / seg;
            float var39 = (float) ((var36 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var42 = Color.HSBtoRGB(var39, 1.0F, 1.0F);
            int var45 = alpha << 24 | var42 & 16777215;
            var10.addVertex(var9, (float) (var12 + Math.cos(var36) * var11), (float) (var15 + Math.sin(var36) * var11), 0.0F).setColor(var45);
        }
        for (int var34 = 0; var34 <= seg; var34++) {
            double var37 = Math.PI + var34 * (Math.PI / 2) / seg;
            float var40 = (float) ((var37 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var43 = Color.HSBtoRGB(var40, 1.0F, 1.0F);
            int var46 = alpha << 24 | var43 & 16777215;
            var10.addVertex(var9, (float) (var12 + Math.cos(var37) * var11), (float) (var13 + Math.sin(var37) * var11), 0.0F).setColor(var46);
        }
        BufferUploader.drawWithShader(var10.buildOrThrow());
        BufferBuilder var24 = Tesselator.getInstance().begin(Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        float var25 = Math.max(0.5F, var11 - 1.2F);
        for (int var26 = 0; var26 <= seg; var26++) {
            double var27 = (-Math.PI / 2) + var26 * (Math.PI / 2) / seg;
            float var29 = (float) ((var27 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var30 = Color.HSBtoRGB(var29, 1.0F, 1.0F);
            int var31 = alpha << 24 | var30 & 16777215;
            var24.addVertex(var9, (float) (var14 + Math.cos(var27) * var25), (float) (var13 + Math.sin(var27) * var25), 0.0F).setColor(var31);
        }
        for (int var47 = 0; var47 <= seg; var47++) {
            double var50 = 0.0 + var47 * (Math.PI / 2) / seg;
            float var53 = (float) ((var50 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var56 = Color.HSBtoRGB(var53, 1.0F, 1.0F);
            int var59 = alpha << 24 | var56 & 16777215;
            var24.addVertex(var9, (float) (var14 + Math.cos(var50) * var25), (float) (var15 + Math.sin(var50) * var25), 0.0F).setColor(var59);
        }
        for (int var48 = 0; var48 <= seg; var48++) {
            double var51 = (Math.PI / 2) + var48 * (Math.PI / 2) / seg;
            float var54 = (float) ((var51 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var57 = Color.HSBtoRGB(var54, 1.0F, 1.0F);
            int var60 = alpha << 24 | var57 & 16777215;
            var24.addVertex(var9, (float) (var12 + Math.cos(var51) * var25), (float) (var15 + Math.sin(var51) * var25), 0.0F).setColor(var60);
        }
        for (int var49 = 0; var49 <= seg; var49++) {
            double var52 = Math.PI + var49 * (Math.PI / 2) / seg;
            float var55 = (float) ((var52 + (Math.PI * 2)) / (Math.PI * 2) + var16) % 1.0F;
            int var58 = Color.HSBtoRGB(var55, 1.0F, 1.0F);
            int var61 = alpha << 24 | var58 & 16777215;
            var24.addVertex(var9, (float) (var12 + Math.cos(var52) * var25), (float) (var13 + Math.sin(var52) * var25), 0.0F).setColor(var61);
        }
        BufferUploader.drawWithShader(var24.buildOrThrow());
        RenderSystem.disableBlend();
    }

    private static void ej(BufferBuilder buffer, Matrix4f matrix, float x1, float y1, float x2, float y2, int color) {
        buffer.addVertex(matrix, x1, y2, 0.0F).setColor(color);
        buffer.addVertex(matrix, x2, y2, 0.0F).setColor(color);
        buffer.addVertex(matrix, x2, y1, 0.0F).setColor(color);
        buffer.addVertex(matrix, x1, y1, 0.0F).setColor(color);
    }

    public static void fb(PoseStack matrices, double x0, double y0, double width, double height, float u, float v, double regionWidth, double regionHeight, double textureWidth, double textureHeight) {
        double var19 = x0 + width;
        double var21 = y0 + height;
        double var23 = 0.0;
        Matrix4f var25 = matrices.last().pose();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferBuilder var26 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        var26.addVertex(var25, (float) x0, (float) var21, (float) var23).setUv(u / (float) textureWidth, (v + (float) regionHeight) / (float) textureHeight);
        var26.addVertex(var25, (float) var19, (float) var21, (float) var23).setUv((u + (float) regionWidth) / (float) textureWidth, (v + (float) regionHeight) / (float) textureHeight);
        var26.addVertex(var25, (float) var19, (float) y0, (float) var23).setUv((u + (float) regionWidth) / (float) textureWidth, v / (float) textureHeight);
        var26.addVertex(var25, (float) x0, (float) y0, (float) var23).setUv(u / (float) textureWidth, (v + 0.0F) / (float) textureHeight);
        BufferUploader.drawWithShader(var26.buildOrThrow());
    }

    public static void eq() {
        if (dp != null && dq == 0) {
            dp.F();
        }
    }

    public static void el() {
        dq = 0;
        dr = 1.0F;
        ds = 1.0F;
        if (dp != null) {
            dp.u();
        }
    }

    public static void fj(PoseStack stack, float x, float y, float x1, float y1, double animation_factor) {
        float var7 = y + y1;
        float var8 = (float) (var7 * (1.0 - b(animation_factor, 0.0, 1.0025F)));
        float var10 = y + var8;
        float var11 = x1;
        float var12 = y1 - var8;
        if (x1 < x) {
            var11 = x;
        }
        if (var12 < var10) {
            var12 = var10;
        }
        fg(stack, new ScreenRect(x, var10, var11, var12));
    }

    public static Color eC(int speed, int index) {
        int var2 = (int) ((System.currentTimeMillis() / speed + index) % 360L);
        int var3;
        return Color.getHSBColor((float) ((var3 = var2 % 360) / 360.0) < 0.5 ? -((float) (var3 / 360.0)) : (float) (var3 / 360.0), 0.5F, 1.0F);
    }

    public static void ed(PoseStack matrices, float x, float y, float width, float height, float radius, float blurRadius, Color color, float offsetX, float offsetY) {
        if (!(width <= 0.0F) && !(height <= 0.0F) && color.getAlpha() > 0) {
            int var10 = Math.max(1, Math.round(blurRadius));
            float var11 = var10 * 2.0F;
            int var12 = Math.round(width);
            int var13 = Math.round(height);
            int var14 = Math.round(radius * 2.0F);
            int var15 = ((var12 * 31 + var13) * 31 + var14) * 31 + var10;
            DynamicFontTexture var16 = (DynamicFontTexture) dk.get(var15);
            if (var16 == null) {
                if (dk.size() > 64) {
                    dk.clear();
                }
                dk.put(var15, new DynamicFontTexture(ee(var12, var13, radius, var10, var11)));
            } else {
                float var17 = var12 + var11 * 2.0F;
                float var18 = var13 + var11 * 2.0F;
                fl();
                RenderSystem.setShaderColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
                var16.a();
                fb(matrices, x + offsetX - var11, y + offsetY - var11, var17, var18, 0.0F, 0.0F, var17, var18, var17, var18);
                fm();
            }
        }
    }

    public static boolean eP() {
        return mx.addon.module.HudEditor.rD != null && (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.av) || Bh.screen instanceof mx.addon.gui.ClickGuiScreen && mx.addon.module.ClickGui.lH() != null && mx.addon.module.ClickGui.lH().mc());
    }

    public static void fo(mx.addon.render.text.FontResource i, BufferedImage bi) {
        try {
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            ImageIO.write(bi, (String) "png", var2);
            byte[] var3 = var2.toByteArray();
            fp(i, var3);
        } catch (Exception var4) {
        }
    }

    public static void ex(PoseStack matrices, float width, float height, float opacity) {
        fl();
        try {
            eA(matrices, 0.0F, 0.0F, width, height, ColorMultiplier.a(ColorMultiplier.m, opacity), ColorMultiplier.a(new Color(5, 8, 16, 105), opacity));
            float var4 = (float) (System.nanoTime() % 120000000000L) / 1.2E11F * (float) (Math.PI * 2);
            ey(matrices, width * (0.28F + 0.08F * (float) Math.sin(var4)), height * 0.23F, width * 0.47F, height * 0.72F, new Color(140, 165, 225, Math.round(13.0F * opacity)));
            ey(matrices, width * 0.8F, height * (0.58F + 0.05F * (float) Math.cos(var4)), width * 0.36F, height * 0.64F, new Color(125, 115, 195, Math.round(9.0F * opacity)));
        } finally {
            fm();
        }
    }

    private static void dW(BufferBuilder buffer, Matrix4f m, float ocx, float ocy, float or, float icx, float icy, float ir, double startAngle, double endAngle, int segments, int argb) {
        for (int var14 = 0; var14 < segments; var14++) {
            double var15 = startAngle + (endAngle - startAngle) * var14 / segments;
            double var17 = startAngle + (endAngle - startAngle) * (var14 + 1) / segments;
            float var19 = (float) (ocx + Math.cos(var15) * or);
            float var20 = (float) (ocy + Math.sin(var15) * or);
            float var21 = (float) (ocx + Math.cos(var17) * or);
            float var22 = (float) (ocy + Math.sin(var17) * or);
            float var23 = (float) (icx + Math.cos(var15) * ir);
            float var24 = (float) (icy + Math.sin(var15) * ir);
            float var25 = (float) (icx + Math.cos(var17) * ir);
            float var26 = (float) (icy + Math.sin(var17) * ir);
            buffer.addVertex(m, var19, var20, 0.0F).setColor(argb);
            buffer.addVertex(m, var21, var22, 0.0F).setColor(argb);
            buffer.addVertex(m, var25, var26, 0.0F).setColor(argb);
            buffer.addVertex(m, var19, var20, 0.0F).setColor(argb);
            buffer.addVertex(m, var25, var26, 0.0F).setColor(argb);
            buffer.addVertex(m, var23, var24, 0.0F).setColor(argb);
        }
    }

    public static void fy(Matrix4f matrix, float cr, float cg, float cb, float ca, double fromX, double fromY, double toX, double toY, double radius, double samples) {
        Tesselator var17 = Tesselator.getInstance();
        BufferBuilder var18 = var17.begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        double[][] var19 = new double[][] { { toX - radius, toY - radius, radius }, { toX - radius, fromY + radius, radius }, { fromX + radius, fromY + radius, radius }, { fromX + radius, toY - radius, radius } };
        for (int var20 = 0; var20 < 4; var20++) {
            double[] var21 = var19[var20];
            double var22 = var21[2];
            double var24 = var20 * 90.0;
            while (var24 < 90.0 + var20 * 90.0) {
                float var26 = (float) Math.toRadians(var24);
                float var27 = (float) (Math.sin(var26) * var22);
                float var28 = (float) (Math.cos(var26) * var22);
                var18.addVertex(matrix, (float) var21[0] + var27, (float) var21[1] + var28, 0.0F).setColor(cr, cg, cb, ca);
                var24 += 90.0 / samples;
            }
            float var29 = (float) Math.toRadians(90.0 + var20 * 90.0);
            float var30 = (float) (Math.sin(var29) * var22);
            float var31 = (float) (Math.cos(var29) * var22);
            var18.addVertex(matrix, (float) var21[0] + var30, (float) var21[1] + var31, 0.0F).setColor(cr, cg, cb, ca);
        }
        BufferUploader.drawWithShader(var18.buildOrThrow());
    }

    public static native double h(double oldValue, double newValue, double interpolationValue);

    public static BufferBuilder eZ(PoseStack matrices, float x, float y, float width, float height) {
        fl();
        Matrix4f var5 = matrices.last().pose();
        BufferBuilder var6 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION);
        ff(var6, var5, x, y, x + width, y + height);
        return var6;
    }

    public static void dC(PoseStack matrices, float x1, float y1, float x2, float y2, int startColor, int endColor) {
        Matrix4f var7 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x1, y1, 0.0F).setColor(startColor);
        var8.addVertex(var7, x1, y2, 0.0F).setColor(startColor);
        var8.addVertex(var7, x2, y2, 0.0F).setColor(endColor);
        var8.addVertex(var7, x2, y1, 0.0F).setColor(endColor);
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static native double b(double num, double min, double max);

    public static void fg(PoseStack stack, ScreenRect r1) {
        Matrix4f var2 = stack.last().pose();
        Vector4f var3 = new Vector4f(r1.F, r1.G, 0.0F, 1.0F);
        Vector4f var4 = new Vector4f(r1.H, r1.I, 0.0F, 1.0F);
        var3.mulTranspose(var2);
        var4.mulTranspose(var2);
        float var5 = var3.x();
        float var6 = var3.y();
        float var7 = var4.x();
        float var8 = var4.y();
        ScreenRect var9 = new ScreenRect(var5, var6, var7, var8);
        if (dy.empty()) {
            dy.push(var9);
            fh(var9.F, var9.G, var9.H, var9.I);
        } else {
            ScreenRect var10 = (ScreenRect) dy.peek();
            float var11 = var10.F;
            float var12 = var10.G;
            float var13 = var10.H;
            float var14 = var10.I;
            float var15 = Mth.clamp(var9.F, var11, var13);
            float var16 = Mth.clamp(var9.G, var12, var14);
            float var17 = Mth.clamp(var9.H, var15, var13);
            float var18 = Mth.clamp(var9.I, var16, var14);
            dy.push(new ScreenRect(var15, var16, var17, var18));
            fh(var15, var16, var17, var18);
        }
    }

    public static Color eE(Color color) {
        float[] var1 = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        float var2 = 0.84F;
        float var3 = var1[0] - var2;
        return new Color(Color.HSBtoRGB(var3, var1[1], var1[2]));
    }

    private static void fp(mx.addon.render.text.FontResource i, byte[] content) {
        try {
            ByteBuffer var2 = BufferUtils.createByteBuffer(content.length).put(content);
            var2.flip();
            DynamicTexture var3 = new DynamicTexture(NativeImage.read(var2));
            Bh.execute(() -> Bh.getTextureManager().register(i.b(), var3));
        } catch (Exception var4) {
        }
    }

    public static void ew(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength, Color tint) {
        if (!(width <= 0.0F) && !(height <= 0.0F) && !(alpha <= 0.0F) && !(dr * ds <= 0.001F)) {
            if (do_ != null && do_.x()) {
                ShaderInstance var12 = RenderSystem.getShader();
                float[] var13 = RenderSystem.getShaderColor();
                float var14 = var13[0];
                float var15 = var13[1];
                float var16 = var13[2];
                float var17 = var13[3];
                boolean var18 = GL11.glIsEnabled(2929);
                boolean var19 = GL11.glIsEnabled(2884);
                boolean var20 = GL11.glGetBoolean(2930);
                int var21 = GL11.glGetInteger(35725);
                int var22 = RenderSystem.getShaderTexture(0);
                int var23 = GL11.glGetInteger(34016);
                RenderSystem.activeTexture(33984);
                int var24 = GL11.glGetInteger(32873);
                boolean var25 = GL11.glIsEnabled(3042);
                int var26 = GL11.glGetInteger(32969);
                int var27 = GL11.glGetInteger(32968);
                int var28 = GL11.glGetInteger(32971);
                int var29 = GL11.glGetInteger(32970);
                int var30 = GL11.glGetInteger(32777);
                int var31 = GL11.glGetInteger(34877);
                try {
                    GL20.glBlendEquationSeparate(32774, 32774);
                    RenderSystem.disableDepthTest();
                    RenderSystem.depthMask(false);
                    RenderSystem.disableCull();
                    do_.ah(matrices, x, y, width, height, radius, alpha, blurStrength, refraction, borderThickness, highlightStrength, tint, dp);
                    do_.ai(dr * ds);
                    float var32 = 12.0F;
                    BufferBuilder var33 = eZ(matrices, x - var32, y - var32, width + var32 * 2.0F, height + var32 * 2.0F);
                    do_.aj();
                    BufferUploader.drawWithShader(var33.buildOrThrow());
                } finally {
                    fm();
                    RenderSystem.depthMask(var20);
                    if (var18) {
                        RenderSystem.enableDepthTest();
                    } else {
                        RenderSystem.disableDepthTest();
                    }
                    if (var19) {
                        RenderSystem.enableCull();
                    } else {
                        RenderSystem.disableCull();
                    }
                    RenderSystem.setShaderTexture(0, var22);
                    RenderSystem.activeTexture(33984);
                    RenderSystem.bindTexture(var24);
                    RenderSystem.activeTexture(var23);
                    RenderSystem.blendFuncSeparate(var26, var27, var28, var29);
                    GL20.glBlendEquationSeparate(var30, var31);
                    if (var25) {
                        RenderSystem.enableBlend();
                    } else {
                        RenderSystem.disableBlend();
                    }
                    GL20.glUseProgram(var21);
                    RenderSystem.setShader(() -> var12);
                    RenderSystem.setShaderColor(var14, var15, var16, var17);
                }
            } else {
                dZ(matrices, x, y, width, height, Math.min(radius, Math.min(width, height) * 0.5F), ColorMultiplier.a(tint, dr * ds));
            }
        }
    }

    public static void dF(PoseStack matrices, float x, float y, float x1, float y1, int color) {
        Matrix4f var6 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);
        var7.addVertex(var6, x, y, 0.0F).setColor(color);
        var7.addVertex(var6, x1, y1, 0.0F).setColor(color);
        BufferUploader.drawWithShader(var7.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static void ec(PoseStack matrices, float x, float y, float width, float height, float radius, float blurRadius, Color color) {
        ed(matrices, x, y, width, height, radius, blurRadius, color, 0.0F, 3.0F);
    }

    public static void eJ(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha) {
        BufferBuilder var7 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
        dm.a(x, y, width, height, radius, alpha);
        dm.c();
        BufferUploader.drawWithShader(var7.buildOrThrow());
        fm();
    }

    private static BufferedImage ee(int width, int height, float radius, int blur, float pad) {
        int var5 = Math.max(1, (int) (width + pad * 2.0F));
        int var6 = Math.max(1, (int) (height + pad * 2.0F));
        BufferedImage var7 = new BufferedImage(var5, var6, 2);
        Graphics var8 = var7.getGraphics();
        var8.setColor(new Color(-1));
        int var9 = (int) Math.min(radius, Math.min(width, height) / 2.0F);
        var8.fillRoundRect((int) pad, (int) pad, Math.max(1, width), Math.max(1, height), var9 * 2, var9 * 2);
        var8.dispose();
        return new ImageBlurFilter(blur).e(var7, null);
    }

    public static void dz(PoseStack matrixStack, float x, float y, Color color) {
        dG(matrixStack, x - 1.0F, y - 1.0F, 2.0F, 2.0F, color, Color.BLACK);
    }

    public static void dJ(GuiGraphics drawContext, float x, float y, float width, float height, Color c) {
        dI(drawContext.pose(), x, y, width, height, c);
    }

    public static void ev(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength) {
        ew(matrices, x, y, width, height, radius, alpha, blurStrength, refraction, borderThickness, highlightStrength, ColorMultiplier.a);
    }

    public static void eY(PoseStack matrices, float x, float y, float width, float height, float radius, Color c1, float blurStrenth, float blurOpacity) {
        BufferBuilder var9 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
        dn.a(x, y, width, height, radius, c1, blurStrenth, blurOpacity);
        dn.b();
        BufferUploader.drawWithShader(var9.buildOrThrow());
        fm();
    }

    public static void eO(PoseStack matrices, float x, float y, float width, float height, float radius, float opacity) {
        BufferBuilder var7 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
        dl.a(x, y, width, height, radius, 1.0F, opacity);
        dl.b();
        BufferUploader.drawWithShader(var7.buildOrThrow());
        fm();
    }

    public static void fm() {
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static void fe(PoseStack matrices, float x, float y, float width, float height, int blurRadius, Color color1, Color color2, Color color3, Color color4) {
        if (mx.addon.module.HudEditor.rD.rG.u()) {
            width += blurRadius * 2;
            height += blurRadius * 2;
            x -= blurRadius;
            y -= blurRadius;
            int var10 = (int) (width * height + width * blurRadius);
            if (dx.containsKey(var10)) {
                ((DynamicFontTexture) dx.get(var10)).a();
                fl();
                RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE);
                fc(matrices, x, y, width, height, 0.0F, 0.0F, width, height, width, height, color1, color2, color3, color4);
                fm();
            } else {
                BufferedImage var11 = new BufferedImage((int) width, (int) height, 2);
                Graphics var12 = var11.getGraphics();
                var12.setColor(new Color(-1));
                var12.fillRect(blurRadius, blurRadius, (int) (width - blurRadius * 2), (int) (height - blurRadius * 2));
                var12.dispose();
                BufferedImage var13 = new ImageBlurFilter(blurRadius).e(var11, null);
                BufferedImage var14 = new BufferedImage((int) width + blurRadius * 2, (int) height + blurRadius * 2, 2);
                Graphics var15 = var14.getGraphics();
                var15.setColor(new Color(0));
                var15.fillRect(0, 0, (int) width + blurRadius * 2, (int) height + blurRadius * 2);
                var15.dispose();
                BufferedImage var16 = new BufferedImage((int) width, (int) height, 2);
                Graphics var17 = var16.getGraphics();
                var17.drawImage(var14, -blurRadius, -blurRadius, null);
                var17.drawImage(var13, 0, 0, null);
                var17.dispose();
                dx.put(var10, new DynamicFontTexture(var16));
            }
        }
    }

    public static void eT(PoseStack matrices, float x, float y, float width, float height, float radius, float blurStrenth, float blurOpacity, float animationFactor) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, animationFactor);
        } else {
            if (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at)) {
                blurStrenth *= animationFactor;
                blurOpacity = (float) h(1.0, blurOpacity, animationFactor);
                Color var9 = ft(Color.BLACK, mx.addon.module.HudEditor.rD.rF.a(), animationFactor);
                eY(matrices, x, y, width, height, radius, var9, blurStrenth, blurOpacity);
            } else {
                BufferBuilder var12 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
                dl.a(x, y, width, height, radius, mx.addon.module.HudEditor.rD.lF.P(), mx.addon.module.HudEditor.rD.lF.P());
                dl.b();
                BufferUploader.drawWithShader(var12.buildOrThrow());
                fm();
            }
        }
    }

    public static Color eG(Color cl1, Color cl2, double speed, double count) {
        int var6 = (int) ((System.currentTimeMillis() / speed + count) % 360.0);
        var6 = (var6 >= 180 ? 360 - var6 : var6) * 2;
        return ft(cl1, cl2, var6 / 360.0F);
    }

    public static void fh(double x, double y, double endX, double endY) {
        double var8 = endX - x;
        double var10 = endY - y;
        var8 = Math.max(0.0, var8);
        var10 = Math.max(0.0, var10);
        float var12 = ((Integer) Bh.options.guiScale().get()).intValue();
        int var13 = (int) ((Bh.getWindow().getGuiScaledHeight() - (y + var10)) * var12);
        RenderSystem.enableScissor((int) (x * var12), var13, (int) (var8 * var12), (int) (var10 * var12));
    }

    public static Color eI(Color color1, Color color2, float amount) {
        amount = Math.min(1.0F, Math.max(0.0F, amount));
        float[] var3 = Color.RGBtoHSB(color1.getRed(), color1.getGreen(), color1.getBlue(), null);
        float[] var4 = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);
        Color var5 = Color.getHSBColor(fq(var3[0], var4[0], amount), fq(var3[1], var4[1], amount), fq(var3[2], var4[2], amount));
        return new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), fr(color1.getAlpha(), color2.getAlpha(), amount));
    }

    public static Color eH(int speed, int index, Color start, Color end, boolean trueColor) {
        int var5 = (int) ((System.currentTimeMillis() / speed + index) % 360L);
        var5 = (var5 >= 180 ? 360 - var5 : var5) * 2;
        return trueColor ? eI(start, end, var5 / 360.0F) : ft(start, end, var5 / 360.0F);
    }

    public static int fv(int color_int, float opacity) {
        opacity = Math.min(1.0F, Math.max(0.0F, opacity));
        Color var2 = new Color(color_int);
        return new Color(var2.getRed(), var2.getGreen(), var2.getBlue(), (int) (var2.getAlpha() * opacity)).getRGB();
    }

    public static void eU(PoseStack matrices, float x, float y, float width, float height, float radius, boolean hud) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, 1.0F);
        } else {
            BufferBuilder var7 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
            dl.a(x, y, width, height, radius, mx.addon.module.HudEditor.rD.lF.P(), mx.addon.module.HudEditor.rD.lF.P());
            dl.b();
            BufferUploader.drawWithShader(var7.buildOrThrow());
            fm();
        }
    }

    private static void eQ(PoseStack matrices, float x, float y, float width, float height, float radius, float factor) {
        mx.addon.module.HudEditor var7 = mx.addon.module.HudEditor.rD;
        float var8 = et(ds * Math.clamp(factor, 0.0F, 1.0F));
        try {
            Color var9 = ft(ColorMultiplier.a, var7.rF.a(), Math.clamp(var7.rI.P() / 60.0F, 0.0F, 0.25F));
            ew(matrices, x, y, width, height, radius, 0.18F * var7.lF.P() * (0.5F + var7.rL.P()), var7.rM.P() * 0.3F, 1.2F, var7.rJ.P(), var7.rG.u() ? 0.55F * (0.5F + var7.rK.P()) : 0.25F, var9);
        } finally {
            et(var8);
        }
    }

    public static void ef(PoseStack matrices, float x, float y, float width, float height, Color color, Color outlineColor, boolean enableOutline, float outlineThickness) {
        eg(matrices, x, y, width, height, color, outlineColor, enableOutline, outlineThickness, true, true, true, true);
    }

    public static void dE(PoseStack matrices, float x1, float y1, float x2, float y2, int startColor, int endColor) {
        Matrix4f var7 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x1, y1, 0.0F).setColor(startColor);
        var8.addVertex(var7, x2, y1, 0.0F).setColor(startColor);
        var8.addVertex(var7, x2, y2, 0.0F).setColor(endColor);
        var8.addVertex(var7, x1, y2, 0.0F).setColor(endColor);
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static Color fs(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Mth.clamp(alpha, 0, 255));
    }

    public static void dZ(PoseStack matrices, float x, float y, float width, float height, float radius, Color c) {
        if (radius <= 0.0F) {
            dI(matrices, x, y, width, height, c);
        } else {
            float var7 = Math.min(radius, Math.min(width, height) / 2.0F);
            dI(matrices, x + var7, y, width - 2.0F * var7, height, c);
            dI(matrices, x, y + var7, var7, height - 2.0F * var7, c);
            dI(matrices, x + width - var7, y + var7, var7, height - 2.0F * var7, c);
            Matrix4f var8 = matrices.last().pose();
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            byte var9 = 48;
            float var10 = x + var7;
            float var11 = y + var7;
            BufferBuilder var12 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
            var12.addVertex(var8, var10, var11, 0.0F).setColor(c.getRGB());
            for (int var13 = 0; var13 <= var9; var13++) {
                double var14 = Math.PI + var13 * (Math.PI / 2) / var9;
                var12.addVertex(var8, (float) (var10 + Math.cos(var14) * var7), (float) (var11 + Math.sin(var14) * var7), 0.0F).setColor(c.getRGB());
            }
            BufferUploader.drawWithShader(var12.buildOrThrow());
            var10 = x + width - var7;
            var11 = y + var7;
            var12 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
            var12.addVertex(var8, var10, var11, 0.0F).setColor(c.getRGB());
            for (int var25 = 0; var25 <= var9; var25++) {
                double var28 = (Math.PI * 3.0 / 2.0) + var25 * (Math.PI / 2) / var9;
                var12.addVertex(var8, (float) (var10 + Math.cos(var28) * var7), (float) (var11 + Math.sin(var28) * var7), 0.0F).setColor(c.getRGB());
            }
            BufferUploader.drawWithShader(var12.buildOrThrow());
            var10 = x + width - var7;
            var11 = y + height - var7;
            var12 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
            var12.addVertex(var8, var10, var11, 0.0F).setColor(c.getRGB());
            for (int var26 = 0; var26 <= var9; var26++) {
                double var29 = 0.0 + var26 * (Math.PI / 2) / var9;
                var12.addVertex(var8, (float) (var10 + Math.cos(var29) * var7), (float) (var11 + Math.sin(var29) * var7), 0.0F).setColor(c.getRGB());
            }
            BufferUploader.drawWithShader(var12.buildOrThrow());
            var10 = x + var7;
            var11 = y + height - var7;
            var12 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
            var12.addVertex(var8, var10, var11, 0.0F).setColor(c.getRGB());
            for (int var27 = 0; var27 <= var9; var27++) {
                double var30 = (Math.PI / 2) + var27 * (Math.PI / 2) / var9;
                var12.addVertex(var8, (float) (var10 + Math.cos(var30) * var7), (float) (var11 + Math.sin(var30) * var7), 0.0F).setColor(c.getRGB());
            }
            BufferUploader.drawWithShader(var12.buildOrThrow());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void ek() {
        dl = new mx.addon.render.pipeline.RenderPipeline02();
        dm = new mx.addon.render.pipeline.RenderPipeline03();
        dn = new mx.addon.render.pipeline.RenderPipeline05();
        if (do_ == null) {
            do_ = new mx.addon.render.pipeline.RenderPipeline04();
        }
        if (dp == null) {
            dp = new mx.addon.render.pipeline.RenderPipeline01();
        }
        if (!dv) {
            dv = true;
            ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping) client -> {
                if (dp != null) {
                    dp.close();
                }
                if (do_ != null) {
                    do_.close();
                }
            });
        }
    }

    public static native int fr(int oldValue, int newValue, double interpolationValue);

    public static void dV(PoseStack matrices, float x, float y, float width, float height, float radius, Color c, int seg, float thickness) {
        if (!(width <= 0.0F) && !(height <= 0.0F) && !(thickness <= 0.0F)) {
            int var9 = Math.max(seg, 12);
            int var10 = c.getRGB();
            Matrix4f var11 = matrices.last().pose();
            float var12 = Math.min(radius, Math.min(width, height) / 2.0F);
            float var13 = Math.max(0.0F, var12 - thickness);
            float var14 = x + var12;
            float var15 = y + var12;
            float var16 = x + width - var12;
            float var17 = y + height - var12;
            float var18 = x + thickness + var13;
            float var19 = y + thickness + var13;
            float var20 = x + width - thickness - var13;
            float var21 = y + height - thickness - var13;
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            BufferBuilder var22 = Tesselator.getInstance().begin(Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
            dW(var22, var11, var14, var15, var12, var18, var19, var13, Math.PI, Math.PI * 3.0 / 2.0, var9, var10);
            dW(var22, var11, var16, var15, var12, var20, var19, var13, Math.PI * 3.0 / 2.0, Math.PI * 2, var9, var10);
            dW(var22, var11, var16, var17, var12, var20, var21, var13, 0.0, Math.PI / 2, var9, var10);
            dW(var22, var11, var14, var17, var12, var18, var21, var13, Math.PI / 2, Math.PI, var9, var10);
            dX(var22, var11, var14, y, var16 - var14, thickness, true, var10);
            dX(var22, var11, var14, y + height - thickness, var16 - var14, thickness, true, var10);
            dX(var22, var11, x, var15, var17 - var15, thickness, false, var10);
            dX(var22, var11, x + width - thickness, var15, var17 - var15, thickness, false, var10);
            BufferUploader.drawWithShader(var22.buildOrThrow());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void fa(PoseStack matrices, float x, float y, float width, float height, int blurRadius, Color color) {
        if (mx.addon.module.HudEditor.rD.rG.u()) {
            width += blurRadius * 2;
            height += blurRadius * 2;
            x -= blurRadius;
            y -= blurRadius;
            int var7 = (int) (width * height + width * blurRadius);
            if (dw.containsKey(var7)) {
                ((DynamicFontTexture) dw.get(var7)).a();
                fl();
                RenderSystem.setShaderColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
                fb(matrices, x, y, width, height, 0.0F, 0.0F, width, height, width, height);
                fm();
            } else {
                BufferedImage var8 = new BufferedImage((int) width, (int) height, 2);
                Graphics var9 = var8.getGraphics();
                var9.setColor(new Color(-1));
                var9.fillRect(blurRadius, blurRadius, (int) (width - blurRadius * 2), (int) (height - blurRadius * 2));
                var9.dispose();
                ImageBlurFilter var10 = new ImageBlurFilter(blurRadius);
                BufferedImage var11 = var10.e(var8, null);
                dw.put(var7, new DynamicFontTexture(var11));
            }
        }
    }

    public static void dB(PoseStack matrices, float x1, float y1, float x2, float y2, Color startColor, Color endColor) {
        Matrix4f var7 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x1, y1, 0.0F).setColor(startColor.getRGB());
        var8.addVertex(var7, x1, y2, 0.0F).setColor(startColor.getRGB());
        var8.addVertex(var7, x2, y2, 0.0F).setColor(endColor.getRGB());
        var8.addVertex(var7, x2, y1, 0.0F).setColor(endColor.getRGB());
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static void eh(PoseStack matrices, float x, float y, float width, float height, Color outlineColor, float outlineThickness) {
        ei(matrices, x, y, width, height, outlineColor, outlineThickness, true, true, true, true);
    }

    public static void dU(PoseStack matrices, float x, float y, float width, float height, float radius, Color c, int seg) {
        dV(matrices, x, y, width, height, radius, c, seg, 1.0F);
    }

    public static void eA(PoseStack matrices, float x, float y, float width, float height, Color startColor, Color endColor) {
        Matrix4f var7 = matrices.last().pose();
        Tesselator var8 = Tesselator.getInstance();
        fl();
        BufferBuilder var9 = var8.begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        var9.addVertex(var7, x, y, 0.0F).setColor(startColor.getRGB());
        var9.addVertex(var7, x, y + height, 0.0F).setColor(endColor.getRGB());
        var9.addVertex(var7, x + width, y + height, 0.0F).setColor(endColor.getRGB());
        var9.addVertex(var7, x + width, y, 0.0F).setColor(startColor.getRGB());
        BufferUploader.drawWithShader(var9.buildOrThrow());
        fm();
    }

    public static void eL(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha, Color c1, Color c2, Color c3, Color c4) {
        BufferBuilder var11 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
        dm.b(x, y, width, height, radius, alpha, c1, c2, c3, c4);
        dm.c();
        BufferUploader.drawWithShader(var11.buildOrThrow());
        fm();
    }

    private static void dX(BufferBuilder buffer, Matrix4f m, float x, float y, float len, float thickness, boolean horizontal, int argb) {
        if (!(len <= 0.0F) && !(thickness <= 0.0F)) {
            float var8 = horizontal ? x + len : x + thickness;
            float var9 = horizontal ? y + thickness : y + len;
            buffer.addVertex(m, x, y, 0.0F).setColor(argb);
            buffer.addVertex(m, var8, y, 0.0F).setColor(argb);
            buffer.addVertex(m, var8, var9, 0.0F).setColor(argb);
            buffer.addVertex(m, x, y, 0.0F).setColor(argb);
            buffer.addVertex(m, var8, var9, 0.0F).setColor(argb);
            buffer.addVertex(m, x, var9, 0.0F).setColor(argb);
        }
    }

    public static native float fq(float oldValue, float newValue, double interpolationValue);

    public static void dR(PoseStack matrices, float cx, float cy, float r, Color c, float feather, int segments) {
        if (!(r <= 0.0F)) {
            float var7 = Math.max(0.0F, r - feather);
            int var8 = c.getRGB();
            int var9 = ColorGradientUtils.d(c, 0).getRGB();
            Matrix4f var10 = matrices.last().pose();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            if (var7 > 0.0F) {
                BufferBuilder var11 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
                var11.addVertex(var10, cx, cy, 0.0F).setColor(var8);
                for (int var12 = 0; var12 <= segments; var12++) {
                    double var13 = var12 * (Math.PI * 2) / segments;
                    var11.addVertex(var10, (float) (cx + Math.cos(var13) * var7), (float) (cy + Math.sin(var13) * var7), 0.0F).setColor(var8);
                }
                BufferUploader.drawWithShader(var11.buildOrThrow());
            }
            BufferBuilder var25 = Tesselator.getInstance().begin(Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
            for (int var26 = 0; var26 < segments; var26++) {
                double var27 = var26 * (Math.PI * 2) / segments;
                double var15 = (var26 + 1) * (Math.PI * 2) / segments;
                float var17 = (float) (cx + Math.cos(var27) * var7);
                float var18 = (float) (cy + Math.sin(var27) * var7);
                float var19 = (float) (cx + Math.cos(var15) * var7);
                float var20 = (float) (cy + Math.sin(var15) * var7);
                float var21 = (float) (cx + Math.cos(var27) * r);
                float var22 = (float) (cy + Math.sin(var27) * r);
                float var23 = (float) (cx + Math.cos(var15) * r);
                float var24 = (float) (cy + Math.sin(var15) * r);
                var25.addVertex(var10, var17, var18, 0.0F).setColor(var8);
                var25.addVertex(var10, var19, var20, 0.0F).setColor(var8);
                var25.addVertex(var10, var23, var24, 0.0F).setColor(var9);
                var25.addVertex(var10, var17, var18, 0.0F).setColor(var8);
                var25.addVertex(var10, var23, var24, 0.0F).setColor(var9);
                var25.addVertex(var10, var21, var22, 0.0F).setColor(var9);
            }
            BufferUploader.drawWithShader(var25.buildOrThrow());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void ei(PoseStack matrices, float rectX, float rectY, float rectWidth, float rectHeight, Color color, float thickness, Boolean upSide, Boolean downSide, Boolean leftSide, Boolean rightSide) {
        float var11 = 0.2F;
        float var12 = rectX - var11 - thickness;
        float var13 = rectY - var11 - thickness;
        float var14 = rectWidth + 2.0F * (var11 + thickness);
        float var15 = rectHeight + 2.0F * (var11 + thickness);
        Matrix4f var16 = matrices.last().pose();
        Tesselator var17 = Tesselator.getInstance();
        fl();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var18 = var17.begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        int var19 = color.getRGB();
        float var20 = var12 + var14;
        float var21 = var13 + var15;
        if (upSide) {
            ej(var18, var16, var12 + thickness, var13, var20 - thickness, var13 + thickness, var19);
        }
        if (rightSide) {
            ej(var18, var16, var20 - thickness, var13 + thickness, var20, var21 - thickness, var19);
        }
        if (downSide) {
            ej(var18, var16, var12 + thickness, var21 - thickness, var20 - thickness, var21, var19);
        }
        if (leftSide) {
            ej(var18, var16, var12, var13 + thickness, var12 + thickness, var21 - thickness, var19);
        }
        ej(var18, var16, var12, var13, var12 + thickness, var13 + thickness, var19);
        ej(var18, var16, var20 - thickness, var13, var20, var13 + thickness, var19);
        ej(var18, var16, var20 - thickness, var21 - thickness, var20, var21, var19);
        ej(var18, var16, var12, var21 - thickness, var12 + thickness, var21, var19);
        BufferUploader.drawWithShader(var18.buildOrThrow());
        fm();
    }

    public static void eb(PoseStack matrices, float x, float y, float width, float height, float radius) {
    }

    public static void dH(PoseStack matrices, float x, float y, float width, float height, int c) {
        Matrix4f var6 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var7.addVertex(var6, x, y + height, 0.0F).setColor(c);
        var7.addVertex(var6, x + width, y + height, 0.0F).setColor(c);
        var7.addVertex(var6, x + width, y, 0.0F).setColor(c);
        var7.addVertex(var6, x, y, 0.0F).setColor(c);
        BufferUploader.drawWithShader(var7.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static native boolean dM(double mouseX, double mouseY, double x, double y, double width, double height);

    public static void eS(PoseStack matrices, float x, float y, float width, float height, float radius) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, 1.0F);
        } else {
            if (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at)) {
                eX(matrices, x, y, width, height, radius, mx.addon.module.HudEditor.rD.rF.a());
            } else {
                BufferBuilder var6 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
                dl.a(x, y, width, height, radius, mx.addon.module.HudEditor.rD.lF.P(), mx.addon.module.HudEditor.rD.lF.P());
                dl.b();
                BufferUploader.drawWithShader(var6.buildOrThrow());
                fm();
            }
        }
    }

    public static void fl() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static void dN(PoseStack matrices, float x, float y, float width, float height, int color) {
        Matrix4f var6 = matrices.last().pose();
        int var7 = ColorGradientUtils.e(color, 20);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        float var9 = width / 2.0F;
        float var10 = height / 2.0F;
        float var11 = x + var9;
        float var12 = y + var10;
        float var13 = x + width;
        float var14 = y + height;
        var8.addVertex(var6, var11, var12, 0.0F).setColor(color);
        var8.addVertex(var6, x, var12, 0.0F).setColor(var7);
        var8.addVertex(var6, x, y, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, y, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, var12, 0.0F).setColor(color);
        var8.addVertex(var6, var11, y, 0.0F).setColor(var7);
        var8.addVertex(var6, var13, y, 0.0F).setColor(var7);
        var8.addVertex(var6, var13, var12, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, var12, 0.0F).setColor(color);
        var8.addVertex(var6, x, var12, 0.0F).setColor(var7);
        var8.addVertex(var6, x, var14, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, var14, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, var12, 0.0F).setColor(color);
        var8.addVertex(var6, var13, var12, 0.0F).setColor(var7);
        var8.addVertex(var6, var13, var14, 0.0F).setColor(var7);
        var8.addVertex(var6, var11, var14, 0.0F).setColor(var7);
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
        RenderSystem.enableCull();
    }

    public static void dO(PoseStack matrices, float cx, float cy, float r, Color c, int segments) {
        Matrix4f var6 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        var7.addVertex(var6, cx, cy, 0.0F).setColor(c.getRGB());
        for (int var8 = 0; var8 <= segments; var8++) {
            double var9 = var8 * (Math.PI * 2) / segments;
            float var11 = (float) (cx + Math.cos(var9) * r);
            float var12 = (float) (cy + Math.sin(var9) * r);
            var7.addVertex(var6, var11, var12, 0.0F).setColor(c.getRGB());
        }
        BufferUploader.drawWithShader(var7.buildOrThrow());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void eX(PoseStack matrices, float x, float y, float width, float height, float radius, Color c1) {
        eY(matrices, x, y, width, height, radius, c1, mx.addon.module.HudEditor.rD.rM.P(), mx.addon.module.HudEditor.rD.rL.P());
    }

    public static float es() {
        return ds;
    }

    public static float et(float opacity) {
        float var1 = ds;
        ds = Math.clamp(opacity, 0.0F, 1.0F);
        return var1;
    }

    public static void dG(PoseStack matrices, float x, float y, float width, float height, Color c, Color c2) {
        Matrix4f var7 = matrices.last().pose();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var8 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x, y + height, 0.0F).setColor(c.getRGB());
        var8.addVertex(var7, x + width, y + height, 0.0F).setColor(c.getRGB());
        var8.addVertex(var7, x + width, y, 0.0F).setColor(c.getRGB());
        var8.addVertex(var7, x, y, 0.0F).setColor(c.getRGB());
        BufferUploader.drawWithShader(var8.buildOrThrow());
        var8 = Tesselator.getInstance().begin(Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        var8.addVertex(var7, x, y + height, 0.0F).setColor(c2.getRGB());
        var8.addVertex(var7, x + width, y + height, 0.0F).setColor(c2.getRGB());
        var8.addVertex(var7, x + width, y, 0.0F).setColor(c2.getRGB());
        var8.addVertex(var7, x, y, 0.0F).setColor(c2.getRGB());
        var8.addVertex(var7, x, y + height, 0.0F).setColor(c2.getRGB());
        BufferUploader.drawWithShader(var8.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static void eW(PoseStack matrices, float x, float y, float width, float height, float radius, float factor) {
        if (!(factor <= 0.001F)) {
            if (factor > 1.0F) {
                factor = 1.0F;
            }
            if (eP()) {
                eQ(matrices, x, y, width, height, radius, factor);
            } else {
                if (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at)) {
                    eY(matrices, x, y, width, height, radius, mx.addon.module.HudEditor.rD.rF.a(), mx.addon.module.HudEditor.rD.rM.P(), mx.addon.module.HudEditor.rD.rL.P() * factor);
                } else {
                    float var7 = mx.addon.module.HudEditor.rD.lF.P() * factor;
                    BufferBuilder var8 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
                    dl.a(x, y, width, height, radius, var7, mx.addon.module.HudEditor.rD.lF.P());
                    dl.b();
                    BufferUploader.drawWithShader(var8.buildOrThrow());
                    fm();
                }
            }
        }
    }

    public static void fi() {
        RenderSystem.disableScissor();
    }

    public static void eR(PoseStack matrices, float x, float y, float width, float height) {
        eS(matrices, x, y, width, height, mx.addon.module.HudEditor.rD.rH.P());
    }

    public static void dP(PoseStack matrices, float x, float y, float width, float height, Color c) {
        float var6 = height / 2.0F;
        dI(matrices, x + var6, y, width - 2.0F * var6, height, c);
        dO(matrices, x + var6, y + var6, var6, c, 64);
        dO(matrices, x + width - var6, y + var6, var6, c, 64);
    }

    public static void eo(GuiGraphics context, float opacity, float blurStrength) {
        if (dp != null) {
            if (dq >= dt.length) {
                throw new IllegalStateException((String) "Unbalanced glass frame scopes");
            } else {
                context.flush();
                dt[dq] = dr;
                du[dq] = ds;
                dp.v(blurStrength);
                dr = Math.clamp(opacity, 0.0F, 1.0F);
                ds = 1.0F;
                dq++;
            }
        }
    }

    public static void fc(PoseStack matrices, double x0, double y0, double width, double height, float u, float v, double regionWidth, double regionHeight, double textureWidth, double textureHeight, Color c1, Color c2, Color c3, Color c4) {
        double var23 = x0 + width;
        double var25 = y0 + height;
        double var27 = 0.0;
        Matrix4f var29 = matrices.last().pose();
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        Tesselator var30 = Tesselator.getInstance();
        BufferBuilder var31 = var30.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        var31.addVertex(var29, (float) x0, (float) var25, (float) var27).setUv(u / (float) textureWidth, (v + (float) regionHeight) / (float) textureHeight).setColor(c1.getRGB());
        var31.addVertex(var29, (float) var23, (float) var25, (float) var27).setUv((u + (float) regionWidth) / (float) textureWidth, (v + (float) regionHeight) / (float) textureHeight).setColor(c2.getRGB());
        var31.addVertex(var29, (float) var23, (float) y0, (float) var27).setUv((u + (float) regionWidth) / (float) textureWidth, v / (float) textureHeight).setColor(c3.getRGB());
        var31.addVertex(var29, (float) x0, (float) y0, (float) var27).setUv(u / (float) textureWidth, (v + 0.0F) / (float) textureHeight).setColor(c4.getRGB());
        BufferUploader.drawWithShader(var31.buildOrThrow());
    }

    public static void eg(PoseStack matrices, float x, float y, float width, float height, Color color, Color outlineColor, boolean enableOutline, float outlineThickness, Boolean upSide, Boolean downSide, Boolean leftSide, Boolean rightSide) {
        if (color.getAlpha() > 5) {
            dI(matrices, x, y, width, height, color);
        }
        if (enableOutline && outlineThickness > 0.0F) {
            ei(matrices, x, y, width, height, outlineColor, outlineThickness, upSide, downSide, leftSide, rightSide);
        }
    }

    public static void er(GuiGraphics context, int x1, int y1, int x2, int y2) {
        Matrix4f var5 = context.pose().last().pose();
        float var6 = var5.m00() * x1 + var5.m10() * y1 + var5.m30();
        float var7 = var5.m01() * x1 + var5.m11() * y1 + var5.m31();
        float var8 = var5.m00() * x2 + var5.m10() * y2 + var5.m30();
        float var9 = var5.m01() * x2 + var5.m11() * y2 + var5.m31();
        context.enableScissor((int) Math.floor(Math.min(var6, var8)), (int) Math.floor(Math.min(var7, var9)), (int) Math.ceil(Math.max(var6, var8)), (int) Math.ceil(Math.max(var7, var9)));
    }

    public static void dK(PoseStack matrices, float x, float y, float width, float height, float segment, DoubleFunction colorAtY) {
        if (!(width <= 0.0F) && !(height <= 0.0F) && !(segment <= 0.0F)) {
            float var7 = y + height;
            float var8 = Math.min(y, var7);
            float var9 = Math.max(y, var7);
            for (float var10 = var8; var10 < var9; var10 += segment) {
                float var11 = Math.min(var10 + segment, var9);
                int var12 = (Integer) colorAtY.apply(var10);
                dH(matrices, x, var10, width, var11 - var10, var12);
            }
        }
    }

    public static void ea(PoseStack matrices, float x, float y, float width, float height, float radius, Color c) {
        if (!(width <= 0.0F) && !(height <= 0.0F)) {
            if (radius <= 0.0F) {
                dI(matrices, x, y, width, height, c);
            } else {
                float var7 = Math.min(radius, Math.min(width, height) / 2.0F);
                int var8 = Math.max(0, Math.min(255, (int) Math.round(c.getRed() * 0.85)));
                int var9 = Math.max(0, Math.min(255, (int) Math.round(c.getGreen() * 0.85)));
                int var10 = Math.max(0, Math.min(255, (int) Math.round(c.getBlue() * 0.85)));
                dO(matrices, x + width - var7, y + height / 2.0F, var7, new Color(var8, var9, var10, c.getAlpha()), 64);
                dI(matrices, x, y, width - var7, height, c);
                if (height > 2.0F * var7) {
                    dI(matrices, x + width - var7, y + var7, var7, height - 2.0F * var7, c);
                }
                Matrix4f var11 = matrices.last().pose();
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.setShader(GameRenderer::getPositionColorShader);
                byte var12 = 48;
                float var13 = x + width - var7;
                float var14 = y + var7;
                BufferBuilder var15 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
                var15.addVertex(var11, var13, var14, 0.0F).setColor(c.getRGB());
                for (int var16 = 0; var16 <= var12; var16++) {
                    double var17 = (Math.PI * 3.0 / 2.0) + var16 * (Math.PI / 2) / var12;
                    var15.addVertex(var11, (float) (var13 + Math.cos(var17) * var7), (float) (var14 + Math.sin(var17) * var7), 0.0F).setColor(c.getRGB());
                }
                BufferUploader.drawWithShader(var15.buildOrThrow());
                var13 = x + width - var7;
                var14 = y + height - var7;
                var15 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
                var15.addVertex(var11, var13, var14, 0.0F).setColor(c.getRGB());
                for (int var22 = 0; var22 <= var12; var22++) {
                    double var23 = 0.0 + var22 * (Math.PI / 2) / var12;
                    var15.addVertex(var11, (float) (var13 + Math.cos(var23) * var7), (float) (var14 + Math.sin(var23) * var7), 0.0F).setColor(c.getRGB());
                }
                BufferUploader.drawWithShader(var15.buildOrThrow());
                RenderSystem.enableCull();
                RenderSystem.disableBlend();
            }
        }
    }

    public static void eV(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha) {
        if (eP()) {
            eQ(matrices, x, y, width, height, radius, alpha);
        } else {
            BufferBuilder var7 = eZ(matrices, x - 10.0F, y - 10.0F, width + 20.0F, height + 20.0F);
            dl.a(x, y, width, height, radius, alpha, mx.addon.module.HudEditor.rD.lF.P());
            dl.b();
            BufferUploader.drawWithShader(var7.buildOrThrow());
            fm();
        }
    }

    public static void eu(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha) {
        ew(matrices, x, y, width, height, radius, alpha, 6.0F, 1.2F, 0.85F, 0.55F, ColorMultiplier.a);
    }

    private static void ey(PoseStack matrices, float x, float y, float rx, float ry, Color color) {
        fl();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var6 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        Matrix4f var7 = matrices.last().pose();
        var6.addVertex(var7, x, y, 0.0F).setColor(color.getRGB());
        int var8 = color.getRGB() & 16777215;
        for (int var9 = 0; var9 <= 48; var9++) {
            double var10 = (Math.PI * 2) * var9 / 48.0;
            var6.addVertex(var7, x + (float) Math.cos(var10) * rx, y + (float) Math.sin(var10) * ry, 0.0F).setColor(var8);
        }
        BufferUploader.drawWithShader(var6.buildOrThrow());
    }

    static {
        NativeLoader.___(43, RenderUtils.class);
        NativeRegistration.___43_940(RenderUtils.class);
    }

    private static void dT(BufferBuilder buf, Matrix4f m, float x, float y, int argb) {
        buf.addVertex(m, x, y, 0.0F).setColor(argb);
    }

    public static void eM(PoseStack matrices, float x, float y, float x1, float y1, Color c1) {
        Matrix4f var6 = matrices.last().pose();
        fl();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var7.addVertex(var6, x, y1, 0.0F).setColor(c1.getRGB());
        var7.addVertex(var6, x1, y1, 0.0F).setColor(c1.getRGB());
        var7.addVertex(var6, x1, y, 0.0F).setColor(c1.getRGB());
        var7.addVertex(var6, x, y, 0.0F).setColor(c1.getRGB());
        BufferUploader.drawWithShader(var7.buildOrThrow());
        fm();
    }

    public static void eB(PoseStack matrices, float x, float y, float width, float height, Color startColor, Color endColor) {
        Matrix4f var7 = matrices.last().pose();
        Tesselator var8 = Tesselator.getInstance();
        fl();
        BufferBuilder var9 = var8.begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        var9.addVertex(var7, x, y, 0.0F).setColor(startColor.getRGB());
        var9.addVertex(var7, x, y + height, 0.0F).setColor(startColor.getRGB());
        var9.addVertex(var7, x + width, y + height, 0.0F).setColor(endColor.getRGB());
        var9.addVertex(var7, x + width, y, 0.0F).setColor(endColor.getRGB());
        BufferUploader.drawWithShader(var9.buildOrThrow());
        fm();
    }

    public static void dy(PoseStack stack, float x1, float y1, float x2, float y2, int color) {
        dA(stack, x1, y1, x2, y2, color);
    }

    public static void ez(BufferBuilder bufferBuilder, Matrix4f matrix, float x, float y, float x1, float y1, Color c1, Color c2, Color c3, Color c4) {
        bufferBuilder.addVertex(matrix, x, y1, 0.0F).setColor(c1.getRGB());
        bufferBuilder.addVertex(matrix, x1, y1, 0.0F).setColor(c2.getRGB());
        bufferBuilder.addVertex(matrix, x1, y, 0.0F).setColor(c3.getRGB());
        bufferBuilder.addVertex(matrix, x, y, 0.0F).setColor(c4.getRGB());
    }

    public static Color eD(int speed, int index, Color color, float alpha) {
        float[] var4 = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        int var5 = (int) ((System.currentTimeMillis() / speed + index) % 360L);
        var5 = (var5 > 180 ? 360 - var5 : var5) + 180;
        Color var6 = new Color(Color.HSBtoRGB(var4[0], var4[1], var5 / 360.0F));
        return new Color(var6.getRed(), var6.getGreen(), var6.getBlue(), Math.max(0, Math.min(255, (int) (alpha * 255.0F))));
    }

    public static float en() {
        mx.addon.module.ClickGui var0 = mx.addon.module.ClickGui.lH();
        boolean var1 = var0 != null && var0.mc() && (Bh.screen instanceof mx.addon.gui.ClickGuiScreen || var0.mD > 0.001);
        float var2 = var1 && var0.lW.u() ? 6.0F + (1.0F - (float) Math.clamp(var0.mD, 0.0, 1.0)) * 2.0F : 0.0F;
        float var3 = eP() && mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.av) ? mx.addon.module.HudEditor.rD.rM.P() * 0.3F : 0.0F;
        return Math.max(var2, var3);
    }

    public static void eN(PoseStack matrices, float left, float top, float right, float bottom, Color leftBottomColor, Color leftTopColor, Color rightBottomColor, Color rightTopColor) {
        Matrix4f var9 = matrices.last().pose();
        fl();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var10 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var10.addVertex(var9, right, top, 0.0F).setColor(rightTopColor.getRGB());
        var10.addVertex(var9, left, top, 0.0F).setColor(leftTopColor.getRGB());
        var10.addVertex(var9, left, bottom, 0.0F).setColor(leftBottomColor.getRGB());
        var10.addVertex(var9, right, bottom, 0.0F).setColor(rightBottomColor.getRGB());
        BufferUploader.drawWithShader(var10.buildOrThrow());
        fm();
    }

    public static void dS(PoseStack matrices, float x, float y, float width, float height, Color c) {
        if (!(width <= 0.0F) && !(height <= 0.0F)) {
            float var6 = height / 2.0F;
            float var7 = 1.25F;
            int var8 = c.getRGB();
            int var9 = ColorGradientUtils.d(c, 0).getRGB();
            Matrix4f var10 = matrices.last().pose();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            float var11 = Math.max(0.0F, var6 - var7);
            float var12 = x + var6;
            float var13 = x + width - var6;
            float var14 = y + var6;
            BufferBuilder var15 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
            var15.addVertex(var10, x + width / 2.0F, var14, 0.0F).setColor(var8);
            byte var16 = 48;
            var15.addVertex(var10, x + width / 2.0F, var14 - var11, 0.0F).setColor(var8);
            var15.addVertex(var10, var13, var14 - var11, 0.0F).setColor(var8);
            for (int var17 = 1; var17 <= var16; var17++) {
                double var18 = (-Math.PI / 2) + Math.PI * var17 / var16;
                var15.addVertex(var10, var13 + (float) (Math.cos(var18) * var11), var14 + (float) (Math.sin(var18) * var11), 0.0F).setColor(var8);
            }
            var15.addVertex(var10, var12, var14 + var11, 0.0F).setColor(var8);
            for (int var29 = 1; var29 <= var16; var29++) {
                double var31 = (Math.PI / 2) + Math.PI * var29 / var16;
                var15.addVertex(var10, var12 + (float) (Math.cos(var31) * var11), var14 + (float) (Math.sin(var31) * var11), 0.0F).setColor(var8);
            }
            var15.addVertex(var10, x + width / 2.0F, var14 - var11, 0.0F).setColor(var8);
            BufferUploader.drawWithShader(var15.buildOrThrow());
            var11 = Math.max(0.0F, var6 - var7);
            var12 = x + var6;
            var13 = x + width - var6;
            var14 = y + var6;
            byte var27 = 48;
            BufferBuilder var28 = Tesselator.getInstance().begin(Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
            final float f11 = var11, f12 = var12, f13 = var13, f14 = var14;
            BiConsumer<Float, Float> var30 = (ox, oy) -> {
                dT(var28, var10, ox, oy, var9);
                float var13x;
                float var14x;
                if (ox <= f12 + 1.0E-4F) {
                    float var10x = ox - f12;
                    float var11x = oy - f14;
                    float var12x = (float) Math.sqrt(var10x * var10x + var11x * var11x);
                    if (var12x < 1.0E-4F) {
                        var13x = f12;
                        var14x = f14;
                    } else {
                        var13x = f12 + var10x / var12x * f11;
                        var14x = f14 + var11x / var12x * f11;
                    }
                } else if (ox >= f13 - 1.0E-4F) {
                    float var15x = ox - f13;
                    float var16x = oy - f14;
                    float var17x = (float) Math.sqrt(var15x * var15x + var16x * var16x);
                    if (var17x < 1.0E-4F) {
                        var13x = f13;
                        var14x = f14;
                    } else {
                        var13x = f13 + var15x / var17x * f11;
                        var14x = f14 + var16x / var17x * f11;
                    }
                } else {
                    var13x = ox;
                    var14x = oy < f14 ? f14 - f11 : f14 + f11;
                }
                var28.addVertex(var10, var13x, var14x, 0.0F).setColor(var8);
            };
            var30.accept(var12, y);
            var30.accept(var13, y);
            for (int var20 = 1; var20 <= var27; var20++) {
                double var21 = (-Math.PI / 2) + Math.PI * var20 / var27;
                var30.accept(var13 + (float) (Math.cos(var21) * var6), var14 + (float) (Math.sin(var21) * var6));
            }
            var30.accept(var12, y + height);
            for (int var32 = 1; var32 <= var27; var32++) {
                double var33 = (Math.PI / 2) + Math.PI * var32 / var27;
                var30.accept(var12 + (float) (Math.cos(var33) * var6), var14 + (float) (Math.sin(var33) * var6));
            }
            BufferUploader.drawWithShader(var28.buildOrThrow());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
        }
    }

    public static void fx(PoseStack matrices, Color c, double fromX, double fromY, double toX, double toY, double radius, double samples) {
        fl();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        fy(matrices.last().pose(), c.getRed() / 255.0F, c.getGreen() / 255.0F, c.getBlue() / 255.0F, c.getAlpha() / 255.0F, fromX, fromY, toX, toY, radius, samples);
        fm();
    }

    public static Color ft(Color color1, Color color2, float amount) {
        amount = Math.min(1.0F, Math.max(0.0F, amount));
        return new Color(fr(color1.getRed(), color2.getRed(), amount), fr(color1.getGreen(), color2.getGreen(), amount), fr(color1.getBlue(), color2.getBlue(), amount), fr(color1.getAlpha(), color2.getAlpha(), amount));
    }

    public static void dA(PoseStack matrix, float x1, float y1, float x2, float y2, int color) {
        float var6 = (color >> 24 & 0xFF) / 255.0F;
        float var7 = (color >> 16 & 0xFF) / 255.0F;
        float var8 = (color >> 8 & 0xFF) / 255.0F;
        float var9 = (color & 0xFF) / 255.0F;
        if (!(var6 <= 0.01)) {
            if (x1 < x2) {
                float var10 = x1;
                x1 = x2;
                x2 = var10;
            }
            if (y1 < y2) {
                float var12 = y1;
                y1 = y2;
                y2 = var12;
            }
            RenderSystem.enableBlend();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            BufferBuilder var11 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            var11.addVertex(matrix.last().pose(), x1, y2, 0.0F).setColor(var7, var8, var9, var6);
            var11.addVertex(matrix.last().pose(), x2, y2, 0.0F).setColor(var7, var8, var9, var6);
            var11.addVertex(matrix.last().pose(), x2, y1, 0.0F).setColor(var7, var8, var9, var6);
            var11.addVertex(matrix.last().pose(), x1, y1, 0.0F).setColor(var7, var8, var9, var6);
            BufferUploader.drawWithShader(var11.buildOrThrow());
            RenderSystem.disableBlend();
        }
    }

    public static void dL(PoseStack matrices, float x, float y, float width, float height, ResourceLocation texture, int lutHeight, int alpha) {
        if (width != 0.0F && height != 0.0F && lutHeight > 0) {
            float var8 = x + width;
            float var9 = y + height;
            float var10 = Math.min(x, var8);
            float var11 = Math.max(x, var8);
            float var12 = Math.min(y, var9);
            float var13 = Math.max(y, var9);
            float var14 = Math.max(1, lutHeight - 1);
            float var15 = Math.max(0.0F, Math.min(1.0F, var12 / var14));
            float var16 = Math.max(0.0F, Math.min(1.0F, var13 / var14));
            float var17 = Math.max(0, Math.min(255, alpha)) / 255.0F;
            Matrix4f var18 = matrices.last().pose();
            RenderSystem.enableBlend();
            RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
            RenderSystem.setShaderTexture(0, texture);
            BufferBuilder var19 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            float var20 = 0.5F;
            var19.addVertex(var18, var10, var13, 0.0F).setUv(var20, var16).setColor(1.0F, 1.0F, 1.0F, var17);
            var19.addVertex(var18, var11, var13, 0.0F).setUv(var20, var16).setColor(1.0F, 1.0F, 1.0F, var17);
            var19.addVertex(var18, var11, var12, 0.0F).setUv(var20, var15).setColor(1.0F, 1.0F, 1.0F, var17);
            var19.addVertex(var18, var10, var12, 0.0F).setUv(var20, var15).setColor(1.0F, 1.0F, 1.0F, var17);
            BufferUploader.drawWithShader(var19.buildOrThrow());
            RenderSystem.disableBlend();
        }
    }

    public static void fw(PoseStack matrices, float x, float y, float width, float height, float radius, Color color) {
        fx(matrices, color, x, y, width + x, height + y, radius, 4.0);
    }

    public static Color fu(Color color, float opacity) {
        opacity = Math.min(1.0F, Math.max(0.0F, opacity));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * opacity));
    }

    public static void ff(BufferBuilder buffer, Matrix4f matrix, float x, float y, float x1, float y1) {
        buffer.addVertex(matrix, x, y, 0.0F);
        buffer.addVertex(matrix, x, y1, 0.0F);
        buffer.addVertex(matrix, x1, y1, 0.0F);
        buffer.addVertex(matrix, x1, y, 0.0F);
    }

    public static void fd(PoseStack matrices, float x, float y, float width, float height, int blurRadius, Color color1, Color color2, Color color3, Color color4) {
        if (mx.addon.module.HudEditor.rD.rG.u()) {
            width += blurRadius * 2;
            height += blurRadius * 2;
            x -= blurRadius;
            y -= blurRadius;
            int var10 = (int) (width * height + width * blurRadius);
            if (dw.containsKey(var10)) {
                ((DynamicFontTexture) dw.get(var10)).a();
                fl();
                fc(matrices, x, y, width, height, 0.0F, 0.0F, width, height, width, height, color1, color2, color3, color4);
                fm();
            } else {
                BufferedImage var11 = new BufferedImage((int) width, (int) height, 2);
                Graphics var12 = var11.getGraphics();
                var12.setColor(new Color(-1));
                var12.fillRect(blurRadius, blurRadius, (int) (width - blurRadius * 2), (int) (height - blurRadius * 2));
                var12.dispose();
                ImageBlurFilter var13 = new ImageBlurFilter(blurRadius);
                BufferedImage var14 = var13.e(var11, null);
                dw.put(var10, new DynamicFontTexture(var14));
            }
        }
    }

    private static native Object fD(char var0);
}
