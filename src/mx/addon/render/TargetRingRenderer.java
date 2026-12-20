/*
 * [去混淆] 原类: a.a.a.a.b.b.g
 * [去混淆] 新类: mx.addon.render.TargetRingRenderer
 * [去混淆] 运行语义名: TargetRingRenderer（helper；依据: on(PoseStack, Entity, Color) draws animated target ring; called by Aura/AutoCrystal）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TargetRingRenderer implements mx.addon.render.MinecraftHolder {

    private static float qE;

    private static float qF;

    public static void oo() {
        qE = qF;
        qF += 0.15F;
    }

    private static double op(double input) {
        return Math.abs(1.0 + Math.sin(input)) / 2.0;
    }

    public static void on(PoseStack matrix, Entity target, Color color) {
        double var3 = qE + (qF - qE) * Bh.getTimer().getGameTimeDeltaPartialTick(true);
        double var5 = op(var3 - 0.45F);
        double var7 = op(var3);
        double var9 = target.xo + (target.getX() - target.xo) * Bh.getTimer().getGameTimeDeltaPartialTick(true) - Bh.getEntityRenderDispatcher().camera.getPosition().x();
        double var11 = target.yo + (target.getY() - target.yo) * Bh.getTimer().getGameTimeDeltaPartialTick(true) - Bh.getEntityRenderDispatcher().camera.getPosition().y() + var5 * target.getBbHeight();
        double var13 = target.zo + (target.getZ() - target.zo) * Bh.getTimer().getGameTimeDeltaPartialTick(true) - Bh.getEntityRenderDispatcher().camera.getPosition().z();
        double var15 = target.yo + (target.getY() - target.yo) * Bh.getTimer().getGameTimeDeltaPartialTick(true) - Bh.getEntityRenderDispatcher().camera.getPosition().y() + var7 * target.getBbHeight();
        matrix.pushPose();
        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        Tesselator var17 = Tesselator.getInstance();
        BufferBuilder var18 = var17.begin(Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        for (int var19 = 0; var19 <= 30; var19++) {
            float var20 = (float) (var9 + Math.cos(var19 * 6.28 / 30.0) * (target.getBoundingBox().maxX - target.getBoundingBox().minX + (target.getBoundingBox().maxZ - target.getBoundingBox().minZ)) * 0.5);
            float var21 = (float) (var13 + Math.sin(var19 * 6.28 / 30.0) * (target.getBoundingBox().maxX - target.getBoundingBox().minX + (target.getBoundingBox().maxZ - target.getBoundingBox().minZ)) * 0.5);
            var18.addVertex(matrix.last().pose(), var20, (float) var15, var21).setColor(color.getRGB());
            var18.addVertex(matrix.last().pose(), var20, (float) var11, var21).setColor(ColorGradientUtils.d(color, 0).getRGB());
        }
        BufferUploader.drawWithShader(var18.buildOrThrow());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
        matrix.popPose();
    }

    static {
        NativeLoader.___(141, TargetRingRenderer.class);
        NativeRegistration.___141_40(TargetRingRenderer.class);
    }
}
