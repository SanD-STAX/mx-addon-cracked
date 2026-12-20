/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.xz
 * [去混淆] 新类: mx.addon.mixin.TotemParticleMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/particle/TotemParticle
 */
package mx.addon.mixin;

import mx.addon.event.TotemParticleEvent;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.TotemParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ TotemParticle.class })
public abstract class TotemParticleMixin extends ParticleMixin {

    @Inject(method = { "Lnet/minecraft/client/particle/TotemParticle;<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDDDDLnet/minecraft/client/particle/SpriteSet;)V" }, at = { @At("TAIL") })
    private void hookInit(ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider, CallbackInfo ci) {
        TotemParticleEvent var16 = TotemParticleEvent.an(velocityX, velocityY, velocityZ);
        MxAddon.e.b(var16);
        if (var16.q()) {
            this.xd = var16.aj;
            this.yd = var16.ak;
            this.zd = var16.al;
            Color var17 = var16.am;
            if (var17 != null) {
                this.setColor(var17.getRed() / 255.0F, var17.getGreen() / 255.0F, var17.getBlue() / 255.0F);
                this.setAlpha(var17.getAlpha() / 255.0F);
            }
        }
    }
}
