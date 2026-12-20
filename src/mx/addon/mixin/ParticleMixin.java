/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.tm
 * [去混淆] 新类: mx.addon.mixin.ParticleMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/particle/Particle
 */
package mx.addon.mixin;

import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ Particle.class })
public abstract class ParticleMixin {

    @Shadow
    protected double xd;

    @Shadow
    protected double yd;

    @Shadow
    protected double zd;

    @Shadow
    public abstract void setColor(float var1, float var2, float var3);

    @Shadow
    protected void setAlpha(float alpha) {
    }
}
