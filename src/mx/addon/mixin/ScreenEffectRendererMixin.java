/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.zv
 * [去混淆] 新类: mx.addon.mixin.ScreenEffectRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/ScreenEffectRenderer
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ScreenEffectRenderer.class })
public class ScreenEffectRendererMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/ScreenEffectRenderer;renderFire(Lnet/minecraft/client/Minecraft;Lcom/mojang/blaze3d/vertex/PoseStack;)V" }, at = { @At("HEAD") }, cancellable = true)
    private static void onRenderFireOverlay(Minecraft minecraftClient, PoseStack matrixStack, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.fireOverlay.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/ScreenEffectRenderer;renderWater(Lnet/minecraft/client/Minecraft;Lcom/mojang/blaze3d/vertex/PoseStack;)V" }, at = { @At("HEAD") }, cancellable = true)
    private static void onRenderUnderwaterOverlay(Minecraft minecraftClient, PoseStack matrixStack, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.waterOverlay.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/ScreenEffectRenderer;renderTex(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lcom/mojang/blaze3d/vertex/PoseStack;)V" }, at = { @At("HEAD") }, cancellable = true)
    private static void onrenderInWallOverlay(TextureAtlasSprite sprite, PoseStack matrices, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.blockOverlay.u()) {
            ci.cancel();
        }
    }
}
