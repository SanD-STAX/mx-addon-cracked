/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.jo
 * [去混淆] 新类: mx.addon.mixin.BlockEntityRenderDispatcherMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher
 */
package mx.addon.mixin;

import mx.addon.event.BlockEntityRenderEvent;
import mx.addon.MxAddon;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ BlockEntityRenderDispatcher.class })
public abstract class BlockEntityRenderDispatcherMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;render(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderEntity(BlockEntity blockEntity, float tickDelta, PoseStack matrix, MultiBufferSource vertexConsumerProvider, CallbackInfo info) {
        BlockEntityRenderEvent var6 = (BlockEntityRenderEvent) MxAddon.e.b(BlockEntityRenderEvent.i(blockEntity));
        if (var6.q()) {
            info.cancel();
        }
    }
}
