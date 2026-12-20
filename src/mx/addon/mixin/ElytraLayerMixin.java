/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ey
 * [去混淆] 新类: mx.addon.mixin.ElytraLayerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/layers/ElytraLayer
 */
package mx.addon.mixin;

import mx.addon.module.JiaFei;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.renderer.entity.layers.ElytraLayer;
import net.minecraft.client.resources.PlayerSkin.Model;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ElytraLayer.class })
public abstract class ElytraLayerMixin {

    @Unique
    private static final ResourceLocation JIAFEI_NETHERITE_ARMOR = ResourceLocation.withDefaultNamespace("textures/models/armor/netherite_layer_1.png");

    @Unique
    private HumanoidArmorModel jiafei$armorModel;

    @Unique
    private ModelPart jiafei$armorPart;

    @Unique
    private ModelLayerLocation jiafei$armorLayer;

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/layers/ElytraLayer;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V" }, at = { @At("HEAD") }, cancellable = true)
    private void jiafei$renderNetheriteChestplate(PoseStack matrices, MultiBufferSource vertexConsumers, int light, LivingEntity entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        Minecraft var12 = Minecraft.getInstance();
        if (var12.player != null && entity == var12.player) {
            if (JiaFei.JB != null && JiaFei.JB.bb()) {
                if (entity.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                    HumanoidModel var13 = this.jiafei$playerModel();
                    if (var13 != null) {
                        HumanoidArmorModel var14 = this.jiafei$getArmorModel(var12, entity);
                        if (var14 != null) {
                            var13.copyPropertiesTo(var14);
                            var14.setAllVisible(false);
                            var14.body.visible = true;
                            var14.rightArm.visible = true;
                            var14.leftArm.visible = true;
                            VertexConsumer var15 = vertexConsumers.getBuffer(RenderType.armorCutoutNoCull(JIAFEI_NETHERITE_ARMOR));
                            var14.renderToBuffer(matrices, var15, light, OverlayTexture.NO_OVERLAY, -1);
                            VertexConsumer var16 = vertexConsumers.getBuffer(RenderType.armorEntityGlint());
                            var14.renderToBuffer(matrices, var16, light, OverlayTexture.NO_OVERLAY);
                            ci.cancel();
                        }
                    }
                }
            }
        }
    }

    @Unique
    private HumanoidModel jiafei$playerModel() {
        try {
            RenderLayer var1 = (RenderLayer)(Object) this;
            EntityModel var2 = var1.getParentModel();
            return var2 instanceof HumanoidModel ? (HumanoidModel) var2 : null;
        } catch (Throwable var3) {
            return null;
        }
    }

    @Unique
    private HumanoidArmorModel jiafei$getArmorModel(Minecraft client, LivingEntity entity) {
        try {
            boolean var4 = entity instanceof AbstractClientPlayer var3 && var3.getSkin().model() == Model.SLIM;
            ModelLayerLocation var7 = var4 ? ModelLayers.PLAYER_SLIM_OUTER_ARMOR : ModelLayers.PLAYER_OUTER_ARMOR;
            ModelPart var5 = client.getEntityModels().bakeLayer(var7);
            if (var5 == null) {
                return null;
            } else {
                if (this.jiafei$armorModel == null || this.jiafei$armorPart != var5 || this.jiafei$armorLayer != var7) {
                    this.jiafei$armorLayer = var7;
                    this.jiafei$armorPart = var5;
                    this.jiafei$armorModel = new HumanoidArmorModel(var5);
                }
                return this.jiafei$armorModel;
            }
        } catch (Throwable var6) {
            return null;
        }
    }
}
