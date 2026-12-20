/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.qk
 * [去混淆] 新类: mx.addon.mixin.ItemInHandRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/ItemInHandRenderer
 */
package mx.addon.mixin;

import mx.addon.event.RenderHandEvent;
import mx.addon.world.WorldUtils04;
import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ItemInHandRenderer.class })
public abstract class ItemInHandRendererMixin {

    @ModifyVariable(method = { "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = @At("HEAD"), index = 5, argsOnly = true, require = 0)
    private float addon$zeroSwing(float swing, AbstractClientPlayer p, float a, float b, InteractionHand c, float d, ItemStack item, float e, PoseStack f, MultiBufferSource g, int h) {
        return WorldUtils04.a(item) ? 0.0F : swing;
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V") })
    private void onRenderItem(AbstractClientPlayer player, float tickDelta, float pitch, InteractionHand hand, float swingProgress, ItemStack item, float equipProgress, PoseStack matrices, MultiBufferSource vertexConsumers, int light, CallbackInfo ci) {
        RenderHandEvent var12 = RenderHandEvent.a(hand, item, equipProgress, tickDelta, matrices);
        MxAddon.e.b(var12);
    }
}
