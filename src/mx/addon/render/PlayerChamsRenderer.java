/*
 * [去混淆] 原类: a.a.a.a.b.b.m
 * [去混淆] 新类: mx.addon.render.PlayerChamsRenderer
 * [去混淆] 运行语义名: PlayerChamsRenderer（render；依据: extends PlayerModel and renders player model fill/outline with ColorSetting）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.accessor.PlayerModelAccessor;
import mx.addon.accessor.ModelPartCubeAccessor;
import mx.addon.accessor.ModelPartAccessor;
import mx.addon.accessor.LivingEntityAccessor;
import java.awt.Color;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Cube;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PlayerChamsRenderer extends PlayerModel {

    private static Vector4f c;

    private static Vector4f d;

    private static Vector4f b;

    public final Player a;

    private static Vector4f e;

    private static void h(Pose entry, VertexConsumer buffer, Vector4f p1, Vector4f p2, float r, float g, float b, float a) {
        float var8 = p2.x - p1.x;
        float var9 = p2.y - p1.y;
        float var10 = p2.z - p1.z;
        float var11 = (float) Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
        if (var11 != 0.0F) {
            var8 /= var11;
            var9 /= var11;
            var10 /= var11;
        }
        buffer.addVertex(p1.x, p1.y, p1.z).setColor(r, g, b, a).setNormal(entry, var8, var9, var10);
        buffer.addVertex(p2.x, p2.y, p2.z).setColor(r, g, b, a).setNormal(entry, var8, var9, var10);
    }

    public void b(PoseStack matrices, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, float lineWidth) {
        this.d(matrices, fill, line, 1.0, 0.0, 1.0, 0.0, false, false, lineWidth);
    }

    public PlayerChamsRenderer(Player player) {
        super(new Context(mx.addon.render.MinecraftHolder.Bh.getEntityRenderDispatcher(), mx.addon.render.MinecraftHolder.Bh.getItemRenderer(), mx.addon.render.MinecraftHolder.Bh.getBlockRenderer(), mx.addon.render.MinecraftHolder.Bh.getEntityRenderDispatcher().getItemInHandRenderer(), mx.addon.render.MinecraftHolder.Bh.getResourceManager(), mx.addon.render.MinecraftHolder.Bh.getEntityModels(), mx.addon.render.MinecraftHolder.Bh.font).bakeLayer(ModelLayers.PLAYER), false);
        this.a = player;
        ((PlayerModelAccessor) this).getLeftPants().visible = false;
        ((PlayerModelAccessor) this).getRightPants().visible = false;
        ((PlayerModelAccessor) this).getLeftSleeve().visible = false;
        ((PlayerModelAccessor) this).getRightSleeve().visible = false;
        ((PlayerModelAccessor) this).getJacket().visible = false;
        this.hat.visible = false;
        this.getHead().offsetScale(new Vector3f(-0.05F, -0.05F, -0.05F));
        this.crouching = player.isCrouching();
    }

    public void e(PoseStack matrices, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, float x, float y, float scale, double yaw, boolean noLimb, boolean forceSneaking, float lineWidth) {
        if (forceSneaking) {
            this.crouching = true;
        }
        matrices.pushPose();
        matrices.translate(x, y, 0.0F);
        matrices.mulPose(Axis.YP.rotation(mx.addon.math.GeometryUtils.g(180.0F - this.a.yBodyRot + (float) yaw)));
        this.attackTime = this.a.getAttackAnim(1.0F);
        float var12 = ((LivingEntityAccessor) this.a).getLeaningPitch();
        if (this.a.isFallFlying()) {
            float var13 = this.a.getXRot();
            float var14 = this.a.getFallFlyingTicks() + this.a.yBodyRot + (float) yaw;
            float var15 = Mth.clamp(var14 * var14 / 100.0F, 0.0F, 1.0F);
            if (!this.a.isAutoSpinAttack()) {
                matrices.mulPose(Axis.XP.rotationDegrees(var15 * (-90.0F - var13)));
            }
            Vec3 var16 = this.a.getViewVector(1.0F);
            Vec3 var17 = this.a.getDeltaMovement();
            double var18 = var17.horizontalDistanceSqr();
            double var20 = var16.horizontalDistanceSqr();
            if (var18 > 0.0 && var20 > 0.0) {
                double var22 = (var17.x * var16.x + var17.z * var16.z) / Math.sqrt(var18 * var20);
                double var24 = var17.x * var16.z - var17.z * var16.x;
                matrices.mulPose(Axis.YP.rotation((float) (Math.signum(var24) * Math.acos(var22))));
            }
        } else if (var12 > 0.0F) {
            float var26 = this.a.getXRot();
            float var27 = this.a.isInWater() ? -90.0F - var26 : -90.0F;
            float var28 = Mth.lerp(var12, 0.0F, var27);
            matrices.mulPose(Axis.XP.rotationDegrees(var28));
            if (this.a.isVisuallySwimming()) {
                matrices.translate(0.0F, -1.0F, 0.3F);
            }
        }
        matrices.scale(-1.0F, -1.0F, 1.0F);
        matrices.translate(0.0F, -1.401F, 0.0F);
        matrices.scale(scale, scale, scale);
        this.prepareMobModel(this.a, noLimb ? 0.0F : this.a.walkAnimation.position(), noLimb ? 0.0F : this.a.walkAnimation.speed(), mx.addon.render.MinecraftHolder.Bh.getTimer().getGameTimeDeltaPartialTick(true));
        this.setupAnim(this.a, noLimb ? 0.0F : this.a.walkAnimation.position(), noLimb ? 0.0F : this.a.walkAnimation.speed(), this.a.tickCount, this.a.yHeadRot - this.a.yBodyRot, this.a.getXRot());
        this.riding = this.a.isPassenger();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        this.headParts().forEach(modelPart -> f(matrices, (ModelPart) modelPart, fill, line, lineWidth, 1.0, false));
        this.bodyParts().forEach(modelPart -> f(matrices, (ModelPart) modelPart, fill, line, lineWidth, 1.0, false));
        matrices.popPose();
        RenderSystem.disableBlend();
        RenderSystem.disableDepthTest();
    }

    static {
        NativeLoader.___(277, PlayerChamsRenderer.class);
        NativeRegistration.___277_40(PlayerChamsRenderer.class);
    }

    public void d(PoseStack matrices, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, double alpha, double yOffset, double scale, double yaw, boolean noLimb, boolean forceSneaking, float lineWidth) {
        if (forceSneaking) {
            this.crouching = true;
        }
        double var15 = this.a.getX() - mx.addon.render.MinecraftHolder.Bh.getEntityRenderDispatcher().camera.getPosition().x();
        double var17 = this.a.getY() - mx.addon.render.MinecraftHolder.Bh.getEntityRenderDispatcher().camera.getPosition().y() + yOffset;
        double var19 = this.a.getZ() - mx.addon.render.MinecraftHolder.Bh.getEntityRenderDispatcher().camera.getPosition().z();
        matrices.pushPose();
        matrices.translate((float) var15, (float) var17, (float) var19);
        matrices.mulPose(Axis.YP.rotation(mx.addon.math.GeometryUtils.g(180.0F - this.a.yBodyRot + (float) yaw)));
        this.attackTime = this.a.getAttackAnim(1.0F);
        float var21 = ((LivingEntityAccessor) this.a).getLeaningPitch();
        if (this.a.isFallFlying()) {
            float var22 = this.a.getXRot();
            float var23 = this.a.getFallFlyingTicks() + this.a.yBodyRot + (float) yaw;
            float var24 = Mth.clamp(var23 * var23 / 100.0F, 0.0F, 1.0F);
            if (!this.a.isAutoSpinAttack()) {
                matrices.mulPose(Axis.XP.rotationDegrees(var24 * (-90.0F - var22)));
            }
            Vec3 var25 = this.a.getViewVector(1.0F);
            Vec3 var26 = this.a.getDeltaMovement();
            double var27 = var26.horizontalDistanceSqr();
            double var29 = var25.horizontalDistanceSqr();
            if (var27 > 0.0 && var29 > 0.0) {
                double var31 = (var26.x * var25.x + var26.z * var25.z) / Math.sqrt(var27 * var29);
                double var33 = var26.x * var25.z - var26.z * var25.x;
                matrices.mulPose(Axis.YP.rotation((float) (Math.signum(var33) * Math.acos(var31))));
            }
        } else if (var21 > 0.0F) {
            float var35 = this.a.getXRot();
            float var36 = this.a.isInWater() ? -90.0F - var35 : -90.0F;
            float var37 = Mth.lerp(var21, 0.0F, var36);
            matrices.mulPose(Axis.XP.rotationDegrees(var37));
            if (this.a.isVisuallySwimming()) {
                matrices.translate(0.0F, -1.0F, 0.3F);
            }
        }
        matrices.scale(-1.0F, -1.0F, 1.0F);
        matrices.translate(0.0F, -1.401F, 0.0F);
        matrices.scale((float) scale * 0.93F, (float) scale * 0.93F, (float) scale * 0.93F);
        this.prepareMobModel(this.a, noLimb ? 0.0F : this.a.walkAnimation.position(), noLimb ? 0.0F : this.a.walkAnimation.speed(), mx.addon.render.MinecraftHolder.Bh.getTimer().getGameTimeDeltaPartialTick(true));
        this.setupAnim(this.a, noLimb ? 0.0F : this.a.walkAnimation.position(), noLimb ? 0.0F : this.a.walkAnimation.speed(), this.a.tickCount, this.a.yHeadRot - this.a.yBodyRot, this.a.getXRot());
        this.riding = this.a.isPassenger();
        RenderSystem.enableBlend();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        this.headParts().forEach(modelPart -> f(matrices, (ModelPart) modelPart, fill, line, lineWidth, alpha, false));
        this.bodyParts().forEach(modelPart -> f(matrices, (ModelPart) modelPart, fill, line, lineWidth, alpha, false));
        matrices.popPose();
        RenderSystem.disableBlend();
        RenderSystem.enableDepthTest();
    }

    public void c(PoseStack matrices, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, double alpha, double yOffset, double scale, double yaw, boolean noLimb, boolean forceSneaking) {
        this.d(matrices, fill, line, alpha, yOffset, scale, yaw, noLimb, forceSneaking, 1.0F);
    }

    public static void f(PoseStack matrices, ModelPart part, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, float lineWidth, double alpha, boolean texture) {
        if (part.visible && (!((ModelPartAccessor)(Object) part).getCuboids().isEmpty() || !((ModelPartAccessor)(Object) part).getChildren().isEmpty())) {
            matrices.pushPose();
            part.translateAndRotate(matrices);
            for (Cube var9 : (java.lang.Iterable<Cube>) (((ModelPartAccessor)(Object) part).getCuboids())) {
                g(matrices, var9, fill, line, lineWidth, alpha, texture);
            }
            for (ModelPart var11 : (java.lang.Iterable<ModelPart>) (((ModelPartAccessor)(Object) part).getChildren().values())) {
                f(matrices, var11, fill, line, lineWidth, alpha, texture);
            }
            matrices.popPose();
        }
    }

    public void a(PoseStack matrices, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line) {
        this.b(matrices, fill, line, 1.0F);
    }

    public static void g(PoseStack matrices, Cube cuboid, mx.addon.setting.ColorSetting fill, mx.addon.setting.ColorSetting line, float lineWidth, double alpha, boolean texture) {
        Matrix4f var8 = matrices.last().pose();
        Pose var9 = matrices.last();
        for (Polygon var13 : ((ModelPartCubeAccessor) cuboid).getSides()) {
            b.set(var13.vertices[0].pos.x / 16.0F, var13.vertices[0].pos.y / 16.0F, var13.vertices[0].pos.z / 16.0F, 1.0F);
            b.mul(var8);
            c.set(var13.vertices[1].pos.x / 16.0F, var13.vertices[1].pos.y / 16.0F, var13.vertices[1].pos.z / 16.0F, 1.0F);
            c.mul(var8);
            d.set(var13.vertices[2].pos.x / 16.0F, var13.vertices[2].pos.y / 16.0F, var13.vertices[2].pos.z / 16.0F, 1.0F);
            d.mul(var8);
            e.set(var13.vertices[3].pos.x / 16.0F, var13.vertices[3].pos.y / 16.0F, var13.vertices[3].pos.z / 16.0F, 1.0F);
            e.mul(var8);
            if (fill.f) {
                Color var14 = fill.a();
                float var15 = (float) (var14.getAlpha() / 255.0F * alpha);
                float var16 = var14.getRed() / 255.0F;
                float var17 = var14.getGreen() / 255.0F;
                float var18 = var14.getBlue() / 255.0F;
                BufferBuilder var19 = Tesselator.getInstance().begin(Mode.QUADS, texture ? DefaultVertexFormat.POSITION_TEX_COLOR : DefaultVertexFormat.POSITION_COLOR);
                var19.addVertex(b.x, b.y, b.z).setUv(var13.vertices[0].u, var13.vertices[0].v).setColor(var16, var17, var18, var15);
                var19.addVertex(c.x, c.y, c.z).setUv(var13.vertices[1].u, var13.vertices[1].v).setColor(var16, var17, var18, var15);
                var19.addVertex(d.x, d.y, d.z).setUv(var13.vertices[2].u, var13.vertices[2].v).setColor(var16, var17, var18, var15);
                var19.addVertex(e.x, e.y, e.z).setUv(var13.vertices[3].u, var13.vertices[3].v).setColor(var16, var17, var18, var15);
                WorldRenderHelper.fn(var19);
            }
            if (line.f) {
                Color var20 = line.a();
                float var21 = (float) (var20.getAlpha() / 255.0F * alpha);
                float var22 = var20.getRed() / 255.0F;
                float var23 = var20.getGreen() / 255.0F;
                float var24 = var20.getBlue() / 255.0F;
                RenderSystem.enableBlend();
                RenderSystem.disableCull();
                RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);
                RenderSystem.lineWidth(lineWidth);
                BufferBuilder var25 = Tesselator.getInstance().begin(Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);
                h(var9, var25, b, c, var22, var23, var24, var21);
                h(var9, var25, c, d, var22, var23, var24, var21);
                h(var9, var25, d, e, var22, var23, var24, var21);
                h(var9, var25, e, b, var22, var23, var24, var21);
                WorldRenderHelper.fn(var25);
                RenderSystem.lineWidth(1.0F);
                RenderSystem.enableCull();
            }
        }
    }
}
