/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.bk
 * [去混淆] 新类: mx.addon.mixin.ItemEntityRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/ItemEntityRenderer
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ItemEntityRenderer.class })
public abstract class ItemEntityRendererMixin extends EntityRenderer {

    @Final
    @Shadow
    private ItemRenderer itemRenderer;

    @Final
    @Shadow
    private RandomSource random;

    protected ItemEntityRendererMixin(Context ctx) {
        super(ctx);
    }

    @Unique
    private static int getRenderedAmount(ItemStack stackSize) {
        int var1 = stackSize.getCount();
        if (var1 <= 1) {
            return 1;
        } else if (var1 <= 16) {
            return 2;
        } else if (var1 <= 32) {
            return 3;
        } else {
            return var1 <= 48 ? 4 : 5;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/ItemEntityRenderer;render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("HEAD") }, cancellable = true)
    public void render(ItemEntity itemEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.setting2DItem.u()) {
            matrixStack.pushPose();
            ItemStack var8 = itemEntity.getItem();
            long var9 = var8.isEmpty() ? 187L : Item.getId(var8.getItem()) + var8.getDamageValue();
            this.random.setSeed(var9);
            BakedModel var11 = this.itemRenderer.getModel(var8, itemEntity.level(), null, itemEntity.getId());
            boolean var12 = var11.isGui3d();
            this.shadowRadius = NoRender.Nb.castShadow.u() ? 0.15F : 0.0F;
            float var13 = Mth.sin((itemEntity.getAge() + g) / 10.0F + itemEntity.bobOffs) * 0.1F + 0.1F;
            float var14 = var11.getTransforms().getTransform(ItemDisplayContext.GROUND).scale.y();
            matrixStack.translate(0.0F, var13 + 0.25F * var14, 0.0F);
            matrixStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
            float var15 = var11.getTransforms().ground.scale.x();
            float var16 = var11.getTransforms().ground.scale.y();
            float var17 = var11.getTransforms().ground.scale.z();
            int var18 = getRenderedAmount(var8);
            if (!var12) {
                float var19 = -0.0F * (var18 - 1) * 0.5F * var15;
                float var20 = -0.0F * (var18 - 1) * 0.5F * var16;
                float var21 = -0.09375F * (var18 - 1) * 0.5F * var17;
                matrixStack.translate(var19, var20, var21);
            }
            for (int var23 = 0; var23 < var18; var23++) {
                matrixStack.pushPose();
                if (var23 > 0) {
                    if (var12) {
                        float var24 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                        float var26 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                        float var22 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                        matrixStack.translate(var24, var26, var22);
                    } else {
                        float var25 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                        float var27 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                        matrixStack.translate(var25, var27, 0.0F);
                    }
                }
                this.itemRenderer.render(var8, ItemDisplayContext.GROUND, false, matrixStack, vertexConsumerProvider, i, OverlayTexture.NO_OVERLAY, var11);
                matrixStack.popPose();
                if (!var12) {
                    matrixStack.translate(0.0F * var15, 0.0F * var16, 0.0425F * var17);
                }
            }
            matrixStack.popPose();
            super.render(itemEntity, f, g, matrixStack, vertexConsumerProvider, i);
            ci.cancel();
        }
    }
}
