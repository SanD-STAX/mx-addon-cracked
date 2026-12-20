/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ci
 * [去混淆] 新类: mx.addon.mixin.HumanoidArmorLayerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/layers/HumanoidArmorLayer
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Holder;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ HumanoidArmorLayer.class })
public class HumanoidArmorLayerMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;renderModel(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/HumanoidModel;ILnet/minecraft/resources/ResourceLocation;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderArmorParts(PoseStack matrices, MultiBufferSource vertexConsumers, int light, HumanoidModel model, int i, ResourceLocation identifier, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.armorParts.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;renderTrim(Lnet/minecraft/core/Holder;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/armortrim/ArmorTrim;Lnet/minecraft/client/model/HumanoidModel;Z)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderArmorTrim(Holder armorMaterial, PoseStack matrices, MultiBufferSource vertexConsumers, int light, ArmorTrim trim, HumanoidModel model, boolean leggings, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.armorTrim.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/layers/HumanoidArmorLayer;renderGlint(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/model/HumanoidModel;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderArmorGlint(PoseStack matrices, MultiBufferSource vertexConsumers, int light, HumanoidModel model, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.armorGlint.u()) {
            ci.cancel();
        }
    }
}
