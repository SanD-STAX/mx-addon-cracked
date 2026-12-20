/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.uq
 * [去混淆] 新类: mx.addon.mixin.EndCrystalRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/EndCrystalRenderer
 */
package mx.addon.mixin;

import mx.addon.module.Chams;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.EnderDragonRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ EndCrystalRenderer.class })
public abstract class EndCrystalRendererMixin extends EntityRenderer {

    @Mutable
    @Final
    @Shadow
    private static RenderType RENDER_TYPE;

    @Shadow
    @Final
    private static ResourceLocation END_CRYSTAL_LOCATION;

    @Unique
    private static final ResourceLocation BLANK = ResourceLocation.parse("textures/blank.png");

    @Unique
    private static final RenderType END_CRYSTAL_BLANK = RenderType.entityTranslucent(BLANK);

    @Unique
    private static final RenderType END_CRYSTAL_CUSTOM = RenderType.entityTranslucent(END_CRYSTAL_LOCATION);

    @Final
    @Shadow
    private static float SIN_45;

    @Final
    @Shadow
    private ModelPart cube;

    @Final
    @Shadow
    private ModelPart glass;

    @Final
    @Shadow
    private ModelPart base;

    protected EndCrystalRendererMixin(Context ctx) {
        super(ctx);
    }

    @Unique
    private float yOffset(int age, float tickDelta, Chams module) {
        float var4 = (age + tickDelta) * module.tU.P();
        float var5 = Mth.sin(var4 * 0.2F) / 2.0F + 0.5F;
        var5 = (var5 * var5 + var5) * 0.4F * module.tT.P();
        return var5 - 1.4F + module.tV.P();
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/EndCrystalRenderer;render(Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("HEAD") }, cancellable = true)
    public void render(EndCrystal endCrystalEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i, CallbackInfo ci) {
        Chams var8 = Chams.tE;
        if (var8.pA()) {
            ci.cancel();
            int var9 = var8.tR.u() ? var8.ue : endCrystalEntity.time;
            float var10 = this.yOffset(var9, g, var8);
            float var11 = (var9 + g) * 3.0F * var8.tS.P();
            matrixStack.pushPose();
            if (var8.tG.u()) {
                ShaderInstance var12 = RenderSystem.getShader();
                boolean var13 = var8.tH.u();
                if (var13) {
                    RenderSystem.enableDepthTest();
                }
                RenderSystem.enableBlend();
                if (var8.tI.u()) {
                    RenderSystem.setShaderTexture(0, END_CRYSTAL_LOCATION);
                    RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
                } else {
                    RenderSystem.setShader(GameRenderer::getPositionColorShader);
                }
                matrixStack.pushPose();
                matrixStack.scale(2.0F * var8.aY.P(), 2.0F * var8.aY.P(), 2.0F * var8.aY.P());
                matrixStack.translate(0.0F, -0.5F, 0.0F);
                matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
                matrixStack.translate(0.0F, 1.5F + var10 / 2.0F, 0.0F);
                matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
                if (var8.tN.f) {
                    mx.addon.render.PlayerChamsRenderer.f(matrixStack, this.glass, var8.iq, var8.tJ, var8.sz.P(), 1.0, var8.tI.u());
                }
                matrixStack.scale(0.875F, 0.875F, 0.875F);
                matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
                matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
                if (var8.tO.f) {
                    mx.addon.render.PlayerChamsRenderer.f(matrixStack, this.glass, var8.iq, var8.tJ, var8.sz.P(), 1.0, var8.tI.u());
                }
                matrixStack.scale(0.875F, 0.875F, 0.875F);
                matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
                matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
                if (var8.tK.f) {
                    matrixStack.pushPose();
                    float var14 = var8.tM.P();
                    matrixStack.scale(var14, var14, var14);
                    mx.addon.render.PlayerChamsRenderer.f(matrixStack, this.cube, var8.tK, var8.tL, var8.sz.P(), 1.0, var8.tI.u());
                    matrixStack.popPose();
                }
                matrixStack.popPose();
                RenderSystem.setShader(() -> var12);
                RenderSystem.disableBlend();
                if (var13) {
                    RenderSystem.disableDepthTest();
                }
            }
            VertexConsumer var21 = ItemRenderer.getFoilBuffer(vertexConsumerProvider, var8.tQ.u() ? END_CRYSTAL_CUSTOM : END_CRYSTAL_BLANK, false, var8.tP.u());
            matrixStack.pushPose();
            matrixStack.scale(2.0F * var8.aY.P(), 2.0F * var8.aY.P(), 2.0F * var8.aY.P());
            matrixStack.translate(0.0F, -0.5F, 0.0F);
            int var22 = OverlayTexture.NO_OVERLAY;
            if (endCrystalEntity.showsBottom()) {
                this.base.render(matrixStack, var21, i, var22);
            }
            matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
            matrixStack.translate(0.0F, 1.5F + var10 / 2.0F, 0.0F);
            matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
            if (var8.tN.f) {
                this.glass.render(matrixStack, var21, i, var22, var8.tN.a().getRGB());
            }
            matrixStack.scale(0.875F, 0.875F, 0.875F);
            matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
            matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
            if (var8.tO.f) {
                this.glass.render(matrixStack, var21, i, var22, var8.tO.a().getRGB());
            }
            matrixStack.scale(0.875F, 0.875F, 0.875F);
            matrixStack.mulPose(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SIN_45, 0.0F, SIN_45));
            matrixStack.mulPose(Axis.YP.rotationDegrees(var11));
            if (var8.tK.f) {
                this.cube.render(matrixStack, var21, i, var22, var8.tK.a().getRGB());
            }
            matrixStack.popPose();
            matrixStack.popPose();
            BlockPos var23 = endCrystalEntity.getBeamTarget();
            if (var23 != null) {
                float var15 = var23.getX() + 0.5F;
                float var16 = var23.getY() + 0.5F;
                float var17 = var23.getZ() + 0.5F;
                float var18 = (float) (var15 - endCrystalEntity.getX());
                float var19 = (float) (var16 - endCrystalEntity.getY());
                float var20 = (float) (var17 - endCrystalEntity.getZ());
                matrixStack.translate(var18, var19, var20);
                EnderDragonRenderer.renderCrystalBeams(-var18, -var19 + var10, -var20, g, endCrystalEntity.time, matrixStack, vertexConsumerProvider, i);
            }
            super.render(endCrystalEntity, f, g, matrixStack, vertexConsumerProvider, i);
        }
    }
}
