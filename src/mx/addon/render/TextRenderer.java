/*
 * [去混淆] 原类: a.a.a.a.b.b.n
 * [去混淆] 新类: mx.addon.render.TextRenderer
 * [去混淆] 运行语义名: TextRenderer（render；依据: static text drawing helpers with GuiGraphics/String/position/color/scale）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import java.awt.Color;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TextRenderer implements mx.addon.render.MinecraftHolder {

    public static Matrix4f Kk;

    public static Matrix4f Kl;

    public static Matrix4f Kj;

    public static void zI(GuiGraphics drawContext, String text, float x, float y, int color, float scale) {
        PoseStack var6 = drawContext.pose();
        if (scale != 1.0F) {
            var6.pushPose();
            var6.scale(scale, scale, 1.0F);
            if (scale > 1.0F) {
                var6.translate(-x / scale, -y / scale, 0.0F);
            } else {
                var6.translate(x / scale / 2.0F, y / scale / 2.0F, 0.0F);
            }
        }
        zK(drawContext, text, x, y, color);
        if (scale != 1.0F) {
            var6.popPose();
        }
    }

    public static void zN(GuiGraphics drawContext, String text, double x, double y, Color startColor, Color endColor, double speed, int counter, boolean customFont) {
        char[] var12 = text.toCharArray();
        int var13 = 0;
        boolean var14 = false;
        String var15 = null;
        for (char var19 : var12) {
            if (var19 == 167) {
                var14 = true;
            } else if (var14) {
                var15 = var19 == 'r' ? null : "§" + var19;
                var14 = false;
            } else {
                var13++;
                if (var15 != null) {
                    zL(drawContext, var15 + var19, x, y, startColor.getRGB(), customFont);
                } else {
                    zL(drawContext, String.valueOf(var19), x, y, ColorGradientUtils.f(startColor, endColor, var13, counter, speed).getRGB(), customFont);
                }
                x += customFont ? mx.addon.render.text.FontRegistry.a.k(String.valueOf(var19)) : Bh.font.width(String.valueOf(var19));
            }
        }
    }

    public static Vec3 zP(Vec3 pos) {
        Camera var1 = Bh.getEntityRenderDispatcher().camera;
        int var2 = Bh.getWindow().getScreenHeight();
        int[] var3 = new int[4];
        GL11.glGetIntegerv(2978, var3);
        Vector3f var4 = new Vector3f();
        double var5 = pos.x - var1.getPosition().x;
        double var7 = pos.y - var1.getPosition().y;
        double var9 = pos.z - var1.getPosition().z;
        Vector4f var11 = new Vector4f((float) var5, (float) var7, (float) var9, 1.0F).mul(Kl);
        Matrix4f var12 = new Matrix4f(Kj);
        Matrix4f var13 = new Matrix4f(Kk);
        var12.mul(var13).project(var11.x(), var11.y(), var11.z(), var3, var4);
        return new Vec3(var4.x / Bh.getWindow().getGuiScale(), (var2 - var4.y) / Bh.getWindow().getGuiScale(), var4.z);
    }

    public static void zJ(GuiGraphics drawContext, String text, float x, float y, int color, float scale, boolean shadow) {
        PoseStack var7 = drawContext.pose();
        if (scale != 1.0F) {
            var7.pushPose();
            var7.scale(scale, scale, 1.0F);
            if (scale > 1.0F) {
                var7.translate(-x / scale, -y / scale, 0.0F);
            } else {
                var7.translate(x / scale / 2.0F, y / scale / 2.0F, 0.0F);
            }
        }
        drawContext.drawString(Bh.font, text, (int) x, (int) y, color, shadow);
        if (scale != 1.0F) {
            var7.popPose();
        }
    }

    public static void zL(GuiGraphics drawContext, String text, double x, double y, int color, boolean customFont) {
        zM(drawContext, text, x, y, color, customFont, true);
    }

    static {
        NativeLoader.___(310, TextRenderer.class);
        NativeRegistration.___310_50(TextRenderer.class);
    }

    public static void zO(GuiGraphics drawContext, String text, double x, double y, Color startColor, Color endColor, double speed, int counter, boolean customFont, boolean shadow) {
        char[] var13 = text.toCharArray();
        int var14 = 0;
        boolean var15 = false;
        String var16 = null;
        for (char var20 : var13) {
            if (var20 == 167) {
                var15 = true;
            } else if (var15) {
                var16 = var20 == 'r' ? null : "§" + var20;
                var15 = false;
            } else {
                var14++;
                if (var16 != null) {
                    zM(drawContext, var16 + var20, x, y, startColor.getRGB(), customFont, shadow);
                } else {
                    zM(drawContext, String.valueOf(var20), x, y, ColorGradientUtils.f(startColor, endColor, var14, counter, speed).getRGB(), customFont, shadow);
                }
                x += customFont ? mx.addon.render.text.FontRegistry.a.k(String.valueOf(var20)) : Bh.font.width(String.valueOf(var20));
            }
        }
    }

    public static void zK(GuiGraphics drawContext, String text, double x, double y, int color) {
        zL(drawContext, text, x, y, color, false);
    }

    public static void zM(GuiGraphics drawContext, String text, double x, double y, int color, boolean customFont, boolean shadow) {
        if (customFont) {
            mx.addon.render.text.FontRegistry.a.o(drawContext.pose(), text, (int) x, (int) y, color, shadow);
        } else {
            drawContext.drawString(Bh.font, text, (int) x, (int) y, color, shadow);
        }
    }

    public static float zG(String s) {
        return Bh.font.width(s);
    }

    public static float zH() {
        return 9.0F;
    }
}
