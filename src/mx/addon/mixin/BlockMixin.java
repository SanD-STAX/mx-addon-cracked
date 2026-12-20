/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.bp
 * [去混淆] 新类: mx.addon.mixin.BlockMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/block/Block
 */
package mx.addon.mixin;

import mx.addon.module.NoSlow;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Block.class })
public abstract class BlockMixin implements ItemLike {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/world/level/block/Block;getSpeedFactor()F" }, cancellable = true)
    private void onGetVelocityMultiplier(CallbackInfoReturnable cir) {
        if (NoSlow.Od.DF() && cir.getReturnValueF() < 1.0F) {
            cir.setReturnValue(1.0F);
        }
    }
}
