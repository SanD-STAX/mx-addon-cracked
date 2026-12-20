/*
 * [去混淆] 原类: a.a.a.a.b.b.o
 * [去混淆] 新类: mx.addon.render.WorldRenderHelper
 * [去混淆] 运行语义名: WorldRenderHelper（render；依据: 3D line/box/text rendering helpers around Vec3/AABB/PoseStack）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.util.Mth;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.gui.Font.DisplayMode;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WorldRenderHelper implements mx.addon.render.MinecraftHolder {

    public static Vec3 Dm(double x, double y, double z) {
        Camera var6 = Bh.gameRenderer.getMainCamera();
        PoseStack var7 = new PoseStack();
        var7.mulPose(Axis.XP.rotationDegrees(var6.getXRot()));
        var7.mulPose(Axis.YP.rotationDegrees(var6.getYRot() + 180.0F));
        var7.translate(x - var6.getPosition().x, y - var6.getPosition().y, z - var6.getPosition().z);
        Vector4f var8 = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
        var7.last().pose().transform(var8);
        if (var8.z >= 0.0F) {
            return null;
        } else {
            Matrix4f var9 = Bh.gameRenderer.getProjectionMatrix(((Integer) Bh.options.fov().get()).intValue());
            var9.transform(var8);
            if (var8.w == 0.0F) {
                return null;
            } else {
                float var10 = var8.x / var8.w;
                float var11 = var8.y / var8.w;
                double var12 = Bh.getWindow().getGuiScaledWidth();
                double var14 = Bh.getWindow().getGuiScaledHeight();
                double var16 = var12 / 2.0 * (1.0 + var10);
                double var18 = var14 / 2.0 * (1.0 - var11);
                return new Vec3(var16, var18, -var8.z);
            }
        }
    }

    public static Vector3f Dx(float x1, float y1, float z1, float x2, float y2, float z2) {
        float var6 = x2 - x1;
        float var7 = y2 - y1;
        float var8 = z2 - z1;
        float var9 = Mth.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
        return new Vector3f(var6 / var9, var7 / var9, var8 / var9);
    }

    public static void Dw(PoseStack matrices, VertexConsumer buffer, double x1, double y1, double z1, double x2, double y2, double z2, Color lineColor) {
        Matrix4f var15 = matrices.last().pose();
        Pose var16 = matrices.last();
        Vector3f var17 = Dx((float) x1, (float) y1, (float) z1, (float) x2, (float) y2, (float) z2);
        buffer.addVertex(var15, (float) x1, (float) y1, (float) z1).setColor(lineColor.getRed(), lineColor.getGreen(), lineColor.getBlue(), lineColor.getAlpha()).setNormal(var16, var17.x(), var17.y(), var17.z());
        buffer.addVertex(var15, (float) x2, (float) y2, (float) z2).setColor(lineColor.getRed(), lineColor.getGreen(), lineColor.getBlue(), lineColor.getAlpha()).setNormal(var16, var17.x(), var17.y(), var17.z());
    }

    public static void Du(Vec3 start, Vec3 end, Color color) {
        Dv(start.x, start.y(), start.z, end.x(), end.y(), end.z(), color, 1.0F);
    }

    public static void Dk(Component text, Vec3 vec3d, double offX, double offY, double scale, Color color) {
        Dl(text, vec3d.x, vec3d.y, vec3d.z, offX, offY, scale, color.getRGB());
    }

    public static void Di(String text, Vec3 vec3d, Color color) {
        Dl(Component.nullToEmpty(text), vec3d.x, vec3d.y, vec3d.z, 0.0, 0.0, 1.0, color.getRGB());
    }

    public static void Dq(PoseStack matrixStack, AABB box, Color fillColor, Color outlineColor) {
        Dr(matrixStack, box, fillColor, outlineColor, true, true);
    }

    public static void Dj(String text, Vec3 vec3d, int color) {
        Dl(Component.nullToEmpty(text), vec3d.x, vec3d.y, vec3d.z, 0.0, 0.0, 1.0, color);
    }

    public static void Dt(PoseStack stack, AABB box, Color c, Color c1) {
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var4 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        Matrix4f var5 = stack.last().pose();
        float var6 = (float) (box.minX - Bh.getEntityRenderDispatcher().camera.getPosition().x());
        float var7 = (float) (box.minY - Bh.getEntityRenderDispatcher().camera.getPosition().y());
        float var8 = (float) (box.minZ - Bh.getEntityRenderDispatcher().camera.getPosition().z());
        float var9 = (float) (box.maxX - Bh.getEntityRenderDispatcher().camera.getPosition().x());
        float var10 = (float) (box.maxY - Bh.getEntityRenderDispatcher().camera.getPosition().y());
        float var11 = (float) (box.maxZ - Bh.getEntityRenderDispatcher().camera.getPosition().z());
        var4.addVertex(var5, var6, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var9, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var9, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var6, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var6, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var6, var10, var8).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var10, var8).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var9, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var9, var10, var8).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var6, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var9, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var9, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var6, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var6, var7, var8).setColor(c.getRGB());
        var4.addVertex(var5, var6, var7, var11).setColor(c.getRGB());
        var4.addVertex(var5, var6, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var6, var10, var8).setColor(c1.getRGB());
        var4.addVertex(var5, var6, var10, var8).setColor(c1.getRGB());
        var4.addVertex(var5, var6, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var10, var11).setColor(c1.getRGB());
        var4.addVertex(var5, var9, var10, var8).setColor(c1.getRGB());
        BufferUploader.drawWithShader(var4.buildOrThrow());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void Ds(PoseStack matrixStack, AABB box, Color fillColor, Color outlineColor, boolean outline, boolean fill, float lineWidth) {
        box = box.move(Bh.gameRenderer.getMainCamera().getPosition().reverse());
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        Matrix4f var7 = matrixStack.last().pose();
        if (outline) {
            float var8 = outlineColor.getAlpha() / 255.0F;
            float var9 = outlineColor.getRed() / 255.0F;
            float var10 = outlineColor.getGreen() / 255.0F;
            float var11 = outlineColor.getBlue() / 255.0F;
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            RenderSystem.lineWidth(lineWidth);
            BufferBuilder var12 = Tesselator.getInstance().begin(Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var9, var10, var11, var8);
            var12.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var9, var10, var11, var8);
            BufferUploader.drawWithShader(var12.buildOrThrow());
        }
        if (fill) {
            float var14 = fillColor.getAlpha() / 255.0F;
            float var15 = fillColor.getRed() / 255.0F;
            float var16 = fillColor.getGreen() / 255.0F;
            float var17 = fillColor.getBlue() / 255.0F;
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            BufferBuilder var18 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(var15, var16, var17, var14);
            var18.addVertex(var7, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(var15, var16, var17, var14);
            BufferUploader.drawWithShader(var18.buildOrThrow());
        }
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    public static void Dp(PoseStack matrixStack, AABB bb, Color outlineColor, float lineWidth) {
        Ds(matrixStack, bb, new Color(0, 0, 0, 0), outlineColor, true, false, lineWidth);
    }

    public static void Dn(PoseStack matrixStack, AABB bb, Color fillColor) {
        Dr(matrixStack, bb, fillColor, new Color(0, 0, 0, 0), false, true);
    }

    public static void Dr(PoseStack matrixStack, AABB box, Color fillColor, Color outlineColor, boolean outline, boolean fill) {
        Ds(matrixStack, box, fillColor, outlineColor, outline, fill, 1.5F);
    }

    public static void Dl(Component text, double x, double y, double z, double offX, double offY, double scale, int color) {
        RenderSystem.disableDepthTest();
        PoseStack var14 = Dh(x, y, z);
        Camera var15 = Bh.gameRenderer.getMainCamera();
        var14.mulPose(Axis.YP.rotationDegrees(-var15.getYRot()));
        var14.mulPose(Axis.XP.rotationDegrees(var15.getXRot()));
        RenderSystem.enableBlend();
        var14.translate(offX, offY, 0.0);
        var14.scale(-0.025F * (float) scale, -0.025F * (float) scale, 1.0F);
        int var16 = Bh.font.width(text) / 2;
        BufferSource var17 = MultiBufferSource.immediate(new ByteBufferBuilder(1536));
        Bh.font.drawInBatch(text.getString(), -var16, 0.0F, -1, true, var14.last().pose(), var17, DisplayMode.SEE_THROUGH, 0, 15728880);
        var17.endBatch();
        Bh.font.drawInBatch(text.copy(), -var16, 0.0F, color, false, var14.last().pose(), var17, DisplayMode.SEE_THROUGH, 0, 15728880);
        var17.endBatch();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    public static float Dz() {
        return Bh.getTimer().getGameTimeDeltaPartialTick(true);
    }

    public static void Do(PoseStack matrixStack, AABB bb, Color outlineColor) {
        Dr(matrixStack, bb, new Color(0, 0, 0, 0), outlineColor, true, false);
    }

    public static void Dy(PoseStack stack, @NotNull Entity target, Color color) {
        ArrayList var3 = new ArrayList();
        ArrayList var4 = new ArrayList();
        ArrayList var5 = new ArrayList();
        double var6 = target.xo + (target.getX() - target.xo) * Dz() - Bh.getEntityRenderDispatcher().camera.getPosition().x();
        double var8 = target.yo + (target.getY() - target.yo) * Dz() - Bh.getEntityRenderDispatcher().camera.getPosition().y();
        double var10 = target.zo + (target.getZ() - target.zo) * Dz() - Bh.getEntityRenderDispatcher().camera.getPosition().z();
        double var12 = target.getBbHeight();
        for (int var14 = 0; var14 <= 361; var14++) {
            double var15 = Math.sin(Math.toRadians(var14));
            double var17 = Math.cos(Math.toRadians(var14));
            Vec3 var19 = new Vec3((float) (var17 * 0.5), var12, (float) (var15 * 0.5));
            var3.add(var19);
            double var20 = Math.sin(Math.toRadians((var14 + 120) % 360));
            double var22 = Math.cos(Math.toRadians(var14 + 120) % 360.0);
            Vec3 var24 = new Vec3((float) (var22 * 0.5), var12, (float) (var20 * 0.5));
            var4.add(var24);
            double var25 = Math.sin(Math.toRadians((var14 + 240) % 360));
            double var27 = Math.cos(Math.toRadians((var14 + 240) % 360));
            Vec3 var29 = new Vec3((float) (var27 * 0.5), var12, (float) (var25 * 0.5));
            var5.add(var29);
            var12 -= 0.004F;
        }
        stack.pushPose();
        stack.translate(var6, var8, var10);
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var33 = Tesselator.getInstance().begin(Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        Matrix4f var30 = stack.last().pose();
        for (int var31 = 0; var31 < var3.size() - 1; var31++) {
            float var32 = 1.0F - (var31 + (float) (System.currentTimeMillis() - MxAddon.C) / 5.0F) % 360.0F / 60.0F;
            var33.addVertex(var30, (float) ((Vec3) var3.get(var31)).x, (float) ((Vec3) var3.get(var31)).y, (float) ((Vec3) var3.get(var31)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var31 / 20.0F), 10, 1.0), (int) (var32 * 255.0F)).getRGB());
            var33.addVertex(var30, (float) ((Vec3) var3.get(var31 + 1)).x, (float) ((Vec3) var3.get(var31 + 1)).y + 0.1F, (float) ((Vec3) var3.get(var31 + 1)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var31 / 20.0F), 10, 1.0), (int) (var32 * 255.0F)).getRGB());
        }
        fn(var33);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        var33 = Tesselator.getInstance().begin(Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        for (int var36 = 0; var36 < var4.size() - 1; var36++) {
            float var38 = 1.0F - (var36 + (float) (System.currentTimeMillis() - MxAddon.C) / 5.0F) % 360.0F / 60.0F;
            var33.addVertex(var30, (float) ((Vec3) var4.get(var36)).x, (float) ((Vec3) var4.get(var36)).y, (float) ((Vec3) var4.get(var36)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var36 / 20.0F), 10, 1.0), (int) (var38 * 255.0F)).getRGB());
            var33.addVertex(var30, (float) ((Vec3) var4.get(var36 + 1)).x, (float) ((Vec3) var4.get(var36 + 1)).y + 0.1F, (float) ((Vec3) var4.get(var36 + 1)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var36 / 20.0F), 10, 1.0), (int) (var38 * 255.0F)).getRGB());
        }
        fn(var33);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        var33 = Tesselator.getInstance().begin(Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        for (int var37 = 0; var37 < var5.size() - 1; var37++) {
            float var39 = 1.0F - (var37 + (float) (System.currentTimeMillis() - MxAddon.C) / 5.0F) % 360.0F / 60.0F;
            var33.addVertex(var30, (float) ((Vec3) var5.get(var37)).x, (float) ((Vec3) var5.get(var37)).y, (float) ((Vec3) var5.get(var37)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var37 / 20.0F), 10, 1.0), (int) (var39 * 255.0F)).getRGB());
            var33.addVertex(var30, (float) ((Vec3) var5.get(var37 + 1)).x, (float) ((Vec3) var5.get(var37 + 1)).y + 0.1F, (float) ((Vec3) var5.get(var37 + 1)).z).setColor(ColorGradientUtils.d(ColorGradientUtils.g(color, (int) (var37 / 20.0F), 10, 1.0), (int) (var39 * 255.0F)).getRGB());
        }
        fn(var33);
        RenderSystem.enableCull();
        stack.translate(-var6, -var8, -var10);
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        stack.popPose();
    }

    public static void Dv(double x1, double y1, double z1, double x2, double y2, double z2, Color color, float width) {
        RenderSystem.enableBlend();
        PoseStack var14 = Dh(x1, y1, z1);
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);
        RenderSystem.lineWidth(width);
        BufferBuilder var15 = Tesselator.getInstance().begin(Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);
        Dw(var14, var15, 0.0, 0.0, 0.0, (float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1), color);
        BufferUploader.drawWithShader(var15.buildOrThrow());
        RenderSystem.enableCull();
        RenderSystem.lineWidth(1.0F);
        RenderSystem.disableBlend();
    }

    public static void fn(BufferBuilder bb) {
        MeshData var1 = bb.buildOrThrow();
        if (var1 != null) {
            BufferUploader.drawWithShader(var1);
        }
    }

    static {
        NativeLoader.___(343, WorldRenderHelper.class);
        NativeRegistration.___343_200(WorldRenderHelper.class);
    }

    public static PoseStack Dh(double x, double y, double z) {
        PoseStack var6 = new PoseStack();
        Camera var7 = Bh.gameRenderer.getMainCamera();
        var6.mulPose(Axis.XP.rotationDegrees(var7.getXRot()));
        var6.mulPose(Axis.YP.rotationDegrees(var7.getYRot() + 180.0F));
        var6.translate(x - var7.getPosition().x, y - var7.getPosition().y, z - var7.getPosition().z);
        return var6;
    }
}
