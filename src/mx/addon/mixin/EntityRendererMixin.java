/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.mo
 * [去混淆] 新类: mx.addon.mixin.EntityRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/EntityRenderer
 */
package mx.addon.mixin;

import mx.addon.module.NameTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ EntityRenderer.class })
public abstract class EntityRendererMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/EntityRenderer;renderNameTag(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderLabel(Entity entity, Component text, PoseStack matrices, MultiBufferSource vertexConsumers, int light, float tickDelta, CallbackInfo ci) {
        if (entity instanceof Player && NameTags.SC.bb()) {
            ci.cancel();
        }
    }
}
