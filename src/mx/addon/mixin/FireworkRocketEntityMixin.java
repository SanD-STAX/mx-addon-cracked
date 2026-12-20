/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.fc
 * [去混淆] 新类: mx.addon.mixin.FireworkRocketEntityMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/entity/projectile/FireworkRocketEntity
 */
package mx.addon.mixin;

import mx.addon.event.FireworkRotationEvent;
import mx.addon.event.ItemEntityEvent;
import mx.addon.render.MinecraftHolder;
import mx.addon.MxAddon;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ FireworkRocketEntity.class })
public class FireworkRocketEntityMixin implements MinecraftHolder {

    @Shadow
    private int life;

    @Inject(method = { "Lnet/minecraft/world/entity/projectile/FireworkRocketEntity;tick()V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/FireworkRocketEntity;updateRotation()V", shift = Shift.AFTER) }, cancellable = true)
    private void hookTickPre(CallbackInfo ci) {
        FireworkRocketEntity var2 = FireworkRocketEntity.class.cast(this);
        ItemEntityEvent var3 = ItemEntityEvent.ab(var2);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
            if (this.life == 0 && !var2.isSilent()) {
                Bh.level.playSound(null, var2.getX(), var2.getY(), var2.getZ(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.AMBIENT, 3.0F, 1.0F);
            }
            this.life++;
            if (Bh.level.isClientSide) {
                Bh.level.addParticle(ParticleTypes.FIREWORK, var2.getX(), var2.getY(), var2.getZ(), Bh.level.random.nextGaussian() * 0.05, -var2.getDeltaMovement().y * 0.5, Bh.level.random.nextGaussian() * 0.05);
            }
        }
    }

    @Redirect(method = { "Lnet/minecraft/world/entity/projectile/FireworkRocketEntity;tick()V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;"), require = 0)
    public Vec3 hook(LivingEntity instance) {
        FireworkRotationEvent var2 = FireworkRotationEvent.Y(instance, instance.getYRot(), instance.getXRot());
        MxAddon.e.b(var2);
        return var2.q() ? var2.Z() : instance.getLookAngle();
    }
}
