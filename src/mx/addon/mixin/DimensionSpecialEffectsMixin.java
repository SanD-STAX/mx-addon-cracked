/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.tq
 * [去混淆] 新类: mx.addon.mixin.DimensionSpecialEffectsMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/DimensionSpecialEffects
 */
package mx.addon.mixin;

import mx.addon.module.Ambience;
import java.awt.Color;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ DimensionSpecialEffects.class })
public class DimensionSpecialEffectsMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/DimensionSpecialEffects;getSunriseColor(FF)[F" }, at = { @At("HEAD") }, cancellable = true)
    private void hookGetFogColorOverride(float skyAngle, float tickDelta, CallbackInfoReturnable cir) {
        if (Ambience.JC.bb() && Ambience.JC.dimensionColor.f) {
            Color var4 = Ambience.JC.dimensionColor.a();
            cir.setReturnValue(new float[] { var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, 1.0F });
        }
    }
}
