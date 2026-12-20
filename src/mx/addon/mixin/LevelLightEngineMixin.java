/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.tg
 * [去混淆] 新类: mx.addon.mixin.LevelLightEngineMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/lighting/LevelLightEngine
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ LevelLightEngine.class })
public class LevelLightEngineMixin {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/world/level/lighting/LevelLightEngine;checkBlock(Lnet/minecraft/core/BlockPos;)V" }, cancellable = true)
    public void checkBlock(BlockPos pos, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.lightsUpdate.u()) {
            ci.cancel();
        }
    }

    @Inject(at = { @At("RETURN") }, method = { "Lnet/minecraft/world/level/lighting/LevelLightEngine;runLightUpdates()I" }, cancellable = true)
    public void doLightUpdates(CallbackInfoReturnable cir) {
        if (NoRender.Nb.bb() && NoRender.Nb.lightsUpdate.u()) {
            cir.setReturnValue(0);
        }
    }
}
