/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.bq
 * [去混淆] 新类: mx.addon.mixin.LivingEntityRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/LivingEntityRenderer
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.NoRender;
import mx.addon.module.ClientSetting;
import mx.addon.manager.RotationMathManager;
import java.awt.Color;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({ LivingEntityRenderer.class })
public abstract class LivingEntityRendererMixin {

    @Unique
    private LivingEntity lastEntity;

    @Unique
    private float originalYaw;

    @Unique
    private float originalHeadYaw;

    @Unique
    private float originalBodyYaw;

    @Unique
    private float originalPitch;

    @Unique
    private float originalPrevYaw;

    @Unique
    private float originalPrevHeadYaw;

    @Unique
    private float originalPrevBodyYaw;

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("HEAD") })
    public void onRenderPre(LivingEntity livingEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i, CallbackInfo ci) {
        if (Minecraft.getInstance().player != null && livingEntity == Minecraft.getInstance().player && ClientSetting.Xp.showRotations.u()) {
            this.originalYaw = livingEntity.getYRot();
            this.originalHeadYaw = livingEntity.yHeadRot;
            this.originalBodyYaw = livingEntity.yBodyRot;
            this.originalPitch = livingEntity.getXRot();
            this.originalPrevYaw = livingEntity.yRotO;
            this.originalPrevHeadYaw = livingEntity.yHeadRotO;
            this.originalPrevBodyYaw = livingEntity.yBodyRotO;
            livingEntity.setYRot(RotationMathManager.CI());
            livingEntity.yHeadRot = RotationMathManager.CH();
            livingEntity.yBodyRot = RotationMathManager.CI();
            livingEntity.setXRot(RotationMathManager.CG());
            livingEntity.yRotO = RotationMathManager.CL();
            livingEntity.yHeadRotO = RotationMathManager.CK();
            livingEntity.yBodyRotO = RotationMathManager.CL();
            livingEntity.xRotO = RotationMathManager.CJ();
        }
        this.lastEntity = livingEntity;
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("TAIL") })
    public void onRenderPost(LivingEntity livingEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i, CallbackInfo ci) {
        if (Minecraft.getInstance().player != null && livingEntity == Minecraft.getInstance().player && ClientSetting.Xp.showRotations.u()) {
            livingEntity.setYRot(this.originalYaw);
            livingEntity.yHeadRot = this.originalHeadYaw;
            livingEntity.yBodyRot = this.originalBodyYaw;
            livingEntity.setXRot(this.originalPitch);
            livingEntity.yRotO = this.originalPrevYaw;
            livingEntity.yHeadRotO = this.originalPrevHeadYaw;
            livingEntity.yBodyRotO = this.originalPrevBodyYaw;
            livingEntity.xRotO = this.originalPitch;
        }
    }

    @ModifyArgs(method = { "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"))
    private void renderHook(Args args) {
        float var2 = -1.0F;
        if (NoRender.Nb.bb() && NoRender.Nb.playerCollision.u() && this.lastEntity != MinecraftHolder.Bh.player) {
            LivingEntity var3 = this.lastEntity;
            if (this.lastEntity instanceof Player && !var3.isInvisible()) {
                var2 = mx.addon.math.GeometryUtils.a((float) (MinecraftHolder.Bh.player.distanceToSqr(this.lastEntity.position()) / 3.0) + 0.2F, 0.0F, 1.0F);
            }
        }
        if (var2 != -1.0F) {
            args.set(4, this.applyOpacity(var2));
        }
    }

    @Unique
    int applyOpacity(float opacity) {
        opacity = Math.min(1.0F, Math.max(0.0F, opacity));
        Color var2 = new Color(654311423);
        return new Color(var2.getRed(), var2.getGreen(), var2.getBlue(), (int) (var2.getAlpha() * opacity)).getRGB();
    }
}
