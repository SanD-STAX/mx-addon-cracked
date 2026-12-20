/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.hh
 * [去混淆] 新类: mx.addon.mixin.BiomeMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/biome/Biome
 */
package mx.addon.mixin;

import mx.addon.module.Ambience;
import java.awt.Color;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Biome.class })
public class BiomeMixin {

    @Inject(method = { "Lnet/minecraft/world/level/biome/Biome;getFogColor()I" }, at = { @At("HEAD") }, cancellable = true)
    private void hookGetFogColor(CallbackInfoReturnable cir) {
        if (Ambience.JC.bb() && Ambience.JC.dimensionColor.f) {
            Color var2 = Ambience.JC.dimensionColor.a();
            cir.setReturnValue(var2.getRGB());
        }
    }
}
