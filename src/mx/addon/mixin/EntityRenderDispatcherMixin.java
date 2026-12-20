/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.uk
 * [去混淆] 新类: mx.addon.mixin.EntityRenderDispatcherMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/EntityRenderDispatcher
 */
package mx.addon.mixin;

import mx.addon.event.EntityRenderEvent;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ EntityRenderDispatcher.class })
public class EntityRenderDispatcherMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;render(Lnet/minecraft/world/entity/Entity;DDDFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("HEAD") }, cancellable = true)
    public void onRender(Entity entity, double x, double y, double z, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, int light, CallbackInfo ci) {
        EntityRenderEvent var14 = EntityRenderEvent.g(entity);
        MxAddon.e.b(var14);
        if (var14.q()) {
            ci.cancel();
        }
    }
}
