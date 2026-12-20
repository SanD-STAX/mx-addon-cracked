/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.tr
 * [去混淆] 新类: mx.addon.mixin.ParticleEngineMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/particle/ParticleEngine
 */
package mx.addon.mixin;

import mx.addon.event.ParticleAddEvent;
import mx.addon.MxAddon;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ParticleEngine.class })
public class ParticleEngineMixin {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V" }, cancellable = true)
    public void onAddParticle(Particle particle, CallbackInfo ci) {
        ParticleAddEvent var3 = ParticleAddEvent.I(particle);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }
}
