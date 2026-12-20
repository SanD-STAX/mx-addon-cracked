/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.cz
 * [去混淆] 新类: mx.addon.mixin.WebBlockMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/block/WebBlock
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.FastWebMode;
import mx.addon.module.FastWeb;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ WebBlock.class })
public class WebBlockMixin {

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/world/level/block/WebBlock;entityInside(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)V" }, cancellable = true)
    private void onGetVelocityMultiplier(BlockState state, Level world, BlockPos pos, Entity entity, CallbackInfo ci) {
        if (FastWeb.Ku.bb() && (MinecraftHolder.Bh.options.keyShift.isDown() || !FastWeb.Ku.onlySneak.u())) {
            if (FastWeb.Ku.j.aq(FastWebMode.jk)) {
                ci.cancel();
                entity.resetFallDistance();
            } else if (FastWeb.Ku.j.aq(FastWebMode.jj)) {
                ci.cancel();
                entity.makeStuckInBlock(state, new Vec3(FastWeb.Ku.xzSpeed.O() / 100.0, FastWeb.Ku.ySpeed.O() / 100.0, FastWeb.Ku.xzSpeed.O() / 100.0));
            }
        }
    }
}
