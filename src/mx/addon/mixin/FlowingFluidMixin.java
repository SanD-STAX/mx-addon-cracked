/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.yz
 * [去混淆] 新类: mx.addon.mixin.FlowingFluidMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/material/FlowingFluid
 */
package mx.addon.mixin;

import mx.addon.module.Velocity;
import java.util.Iterator;
import net.minecraft.world.level.material.FlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({ FlowingFluid.class })
public class FlowingFluidMixin {

    @Redirect(method = { "Lnet/minecraft/world/level/material/FlowingFluid;getFlow(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/material/FluidState;)Lnet/minecraft/world/phys/Vec3;" }, at = @At(value = "INVOKE", target = "Ljava/util/Iterator;hasNext()Z", ordinal = 0), require = 0)
    private boolean getVelocity_hasNext(Iterator var9) {
        return Velocity.jE.bb() && Velocity.jE.jR.u() ? false : var9.hasNext();
    }
}
