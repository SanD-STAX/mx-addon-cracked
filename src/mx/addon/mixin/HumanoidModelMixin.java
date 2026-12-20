/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.af
 * [去混淆] 新类: mx.addon.mixin.HumanoidModelMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/model/HumanoidModel
 */
package mx.addon.mixin;

import mx.addon.render.ElytraRenderHelper;
import mx.addon.world.WorldUtils04;
import mx.addon.module.ClientsideSpear;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ HumanoidModel.class })
public abstract class HumanoidModelMixin {

    @Final
    @Shadow
    public ModelPart rightArm;

    @Final
    @Shadow
    public ModelPart leftArm;

    @Final
    @Shadow
    public ModelPart head;

    @Final
    @Shadow
    public ModelPart body;

    @Redirect(method = { "Lnet/minecraft/client/model/HumanoidModel;prepareMobModel(Lnet/minecraft/world/entity/LivingEntity;FFF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getSwimAmount(F)F"), require = 1)
    private float addon$jiafeiUprightLeaningPitch(LivingEntity entity, float tickDelta) {
        return ElytraRenderHelper.b(entity) ? 0.0F : entity.getSwimAmount(tickDelta);
    }

    @Redirect(method = { "Lnet/minecraft/client/model/HumanoidModel;setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getFallFlyingTicks()I"), require = 1)
    private int addon$jiafeiUprightFallFlyingTicks(LivingEntity entity) {
        return ElytraRenderHelper.b(entity) ? 0 : entity.getFallFlyingTicks();
    }

    @Inject(method = { "Lnet/minecraft/client/model/HumanoidModel;setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V" }, at = { @At("TAIL") })
    private void addon$spearArmAngles(LivingEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch, CallbackInfo ci) {
        if (ClientsideSpear.Aa.bb()) {
            ItemStack var8 = entity.getMainHandItem();
            if (WorldUtils04.a(var8)) {
                ClientsideSpear.tA(this.rightArm, this.head, true, var8, entity);
            }
            ItemStack var9 = entity.getOffhandItem();
            if (WorldUtils04.a(var9)) {
                ClientsideSpear.tA(this.leftArm, this.head, false, var9, entity);
            }
            if (entity.attackAnim > 0.0F && WorldUtils04.a(var8)) {
                ClientsideSpear.tB(this.rightArm, this.leftArm, this.body, entity);
            }
        }
    }
}
