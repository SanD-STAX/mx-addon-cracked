/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.qq
 * [去混淆] 新类: mx.addon.mixin.BiomeSpecialEffectsMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/biome/BiomeSpecialEffects
 */
package mx.addon.mixin;

import mx.addon.module.Ambience;
import java.awt.Color;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ BiomeSpecialEffects.class })
public class BiomeSpecialEffectsMixin {

    @Inject(method = { "Lnet/minecraft/world/level/biome/BiomeSpecialEffects;getSkyColor()I" }, at = { @At("HEAD") }, cancellable = true)
    private void hookGetSkyColor(CallbackInfoReturnable cir) {
        if (Ambience.JC.bb() && Ambience.JC.skyColor.f) {
            Color var2 = Ambience.JC.skyColor.a();
            cir.setReturnValue(var2.getRGB());
        }
    }
}
