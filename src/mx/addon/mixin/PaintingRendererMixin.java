/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ho
 * [去混淆] 新类: mx.addon.mixin.PaintingRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/PaintingRenderer
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.world.entity.decoration.Painting;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.PaintingRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ PaintingRenderer.class })
public class PaintingRendererMixin {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/renderer/entity/PaintingRenderer;render(Lnet/minecraft/world/entity/decoration/Painting;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, cancellable = true)
    public void render(Painting paintingEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.lightsUpdate.u()) {
            ci.cancel();
        }
    }
}
