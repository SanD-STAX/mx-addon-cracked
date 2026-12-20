/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.se
 * [去混淆] 新类: mx.addon.mixin.LivingEntityMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/entity/LivingEntity
 */
package mx.addon.mixin;

import mx.addon.event.PlayerSprintEvent;
import mx.addon.event.EntityPositionEvent;
import mx.addon.module.AntiEffects;
import mx.addon.module.ViewModel;
import mx.addon.module.ElytraFly;
import mx.addon.module.NoSlow;
import mx.addon.MxAddon;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity.RemovalReason;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ LivingEntity.class })
public abstract class LivingEntityMixin extends Entity {

    @Final
    @Shadow
    private static AttributeModifier SPEED_MODIFIER_SPRINTING;

    @Unique
    private boolean previousElytra = false;

    @Unique
    private long lastLerp = 0L;

    public LivingEntityMixin(EntityType type, Level world) {
        super(type, world);
    }

    @Shadow
    @Nullable
    public AttributeInstance getAttribute(Holder attribute) {
        return this.getAttributes().getInstance(attribute);
    }

    @Shadow
    public AttributeMap getAttributes() {
        return null;
    }

    @Shadow
    public abstract void remove(RemovalReason var1);

    @Inject(method = { "Lnet/minecraft/world/entity/LivingEntity;getCurrentSwingDuration()I" }, at = { @At("HEAD") }, cancellable = true)
    private void getArmSwingAnimationEnd(CallbackInfoReturnable info) {
        if (ViewModel.th.bb() && ViewModel.th.swingSpeed.u()) {
            info.setReturnValue(ViewModel.th.value.Q());
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/LivingEntity;isFallFlying()Z" }, at = { @At("TAIL") }, cancellable = true)
    public void recastOnLand(CallbackInfoReturnable cir) {
        boolean var2 = (Boolean) cir.getReturnValue();
        if (this.previousElytra && !var2) {
            cir.setReturnValue(ElytraFly.wu(Minecraft.getInstance().player));
        }
        this.previousElytra = var2;
    }

    @Redirect(method = { "Lnet/minecraft/world/entity/LivingEntity;travel(Lnet/minecraft/world/phys/Vec3;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"), require = 0)
    private boolean travelEffectHook(LivingEntity instance, Holder effect) {
        if (AntiEffects.bh.bb()) {
            if (effect == MobEffects.SLOW_FALLING && AntiEffects.bh.bj.u()) {
                return false;
            }
            if (effect == MobEffects.LEVITATION && AntiEffects.bh.bi.u()) {
                return false;
            }
        }
        return instance.hasEffect(effect);
    }

    @Redirect(method = { "Lnet/minecraft/world/entity/LivingEntity;handleRelativeFrictionAndCalculateMovement(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;onClimbable()Z"), require = 0)
    public boolean climbingHook(LivingEntity instance) {
        return instance.onClimbable();
    }

    @Redirect(method = { "Lnet/minecraft/world/entity/LivingEntity;handleOnClimbable(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;onClimbable()Z"), require = 0)
    public boolean climbingHook2(LivingEntity instance) {
        NoSlow.Od.DG();
        return instance.onClimbable();
    }

    @Inject(method = { "Lnet/minecraft/world/entity/LivingEntity;lerpTo(DDDFFI)V" }, at = { @At("HEAD") })
    private void lerpToHook(double x, double y, double z, float yRot, float xRot, int steps, CallbackInfo ci) {
        MxAddon.e.b(EntityPositionEvent.a((LivingEntity)(Object) this, x, y, z, yRot, xRot, this.lastLerp));
        this.lastLerp = System.currentTimeMillis();
    }

    @Inject(method = { "Lnet/minecraft/world/entity/LivingEntity;setSprinting(Z)V" }, at = { @At("HEAD") }, cancellable = true)
    public void setSprintingHook(CallbackInfo ci) {
        if ((Object) this == Minecraft.getInstance().player) {
            PlayerSprintEvent var2 = PlayerSprintEvent.U();
            MxAddon.e.b(var2);
            if (var2.q()) {
                ci.cancel();
                boolean var3 = var2.V();
                super.setSprinting(var3);
                AttributeInstance var4 = this.getAttribute(Attributes.MOVEMENT_SPEED);
                var4.removeModifier(SPEED_MODIFIER_SPRINTING.id());
                if (var3) {
                    var4.addTransientModifier(SPEED_MODIFIER_SPRINTING);
                }
            }
        }
    }
}
