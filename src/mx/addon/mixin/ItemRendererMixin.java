/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.bw
 * [去混淆] 新类: mx.addon.mixin.ItemRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/ItemRenderer
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.render.CustomBakedModel;
import mx.addon.world.WorldUtils04;
import mx.addon.module.ClientsideSpear;
import mx.addon.module.NoRender;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.entity.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ItemRenderer.class })
public class ItemRendererMixin implements MinecraftHolder {

    @Unique
    private final CustomBakedModel flattenedModel = new CustomBakedModel();

    @Unique
    private ItemDisplayContext renderMode;

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/ItemRenderer;render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V" }, at = { @At("HEAD") })
    private void getRenderType(ItemStack itemStack, ItemDisplayContext transformationMode, boolean leftHand, PoseStack matrices, MultiBufferSource vertexConsumers, int light, int overlay, BakedModel model, CallbackInfo ci) {
        this.renderMode = transformationMode;
    }

    @ModifyVariable(method = { "Lnet/minecraft/client/renderer/entity/ItemRenderer;render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V" }, at = @At("HEAD"), index = 8, argsOnly = true, require = 0)
    private BakedModel replaceSpearModel(BakedModel model, ItemStack stack, ItemDisplayContext mode, boolean leftHand, PoseStack matrices, MultiBufferSource vertexConsumers, int light, int overlay, BakedModel arg) {
        if (ClientsideSpear.Aa.bb() && WorldUtils04.a(stack)) {
            String var10 = WorldUtils04.b(stack);
            if (var10 != null) {
                boolean var11 = mode == ItemDisplayContext.GUI || mode == ItemDisplayContext.GROUND || mode == ItemDisplayContext.FIXED;
                String var12 = var11 ? "_spear" : "_spear_in_hand";
                ModelResourceLocation var13 = new ModelResourceLocation(ResourceLocation.withDefaultNamespace(var10 + var12), "inventory");
                BakedModel var14 = Bh.getModelManager().getModel(var13);
                if (var14 != null) {
                    return var14;
                }
            }
        }
        return model;
    }

    @ModifyVariable(method = { "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderModelLists(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;IILcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V" }, at = @At("HEAD"), index = 1, argsOnly = true, require = 0)
    private BakedModel replaceItemModelClass(BakedModel model, BakedModel arg, ItemStack stack, int light, int overlay, PoseStack matrices, VertexConsumer vertices) {
        if (NoRender.Nb.bb() && NoRender.Nb.setting2DItem.u() && !NoRender.Nb.renderSidesOfItems.u() && !stack.isEmpty() && !model.isGui3d() && this.renderMode == ItemDisplayContext.GROUND) {
            this.flattenedModel.a(model);
            return this.flattenedModel;
        } else {
            return model;
        }
    }
}
