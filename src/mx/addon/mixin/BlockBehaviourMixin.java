/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.kq
 * [去混淆] 新类: mx.addon.mixin.BlockBehaviourMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/block/state/BlockBehaviour
 */
package mx.addon.mixin;

import mx.addon.event.BlockAmbientLightEvent;
import mx.addon.module.PacketMine;
import mx.addon.MxAddon;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ BlockBehaviour.class })
public abstract class BlockBehaviourMixin {

    @Inject(method = { "Lnet/minecraft/world/level/block/state/BlockBehaviour;getShadeBrightness(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F" }, at = { @At("HEAD") }, cancellable = true)
    private void onGetAmbientOcclusionLightLevel(BlockState state, BlockGetter world, BlockPos pos, CallbackInfoReturnable info) {
        BlockAmbientLightEvent var5 = (BlockAmbientLightEvent) MxAddon.e.b(BlockAmbientLightEvent.a());
        if (var5.b != -1.0F) {
            info.setReturnValue(var5.b);
        }
    }

    @Inject(method = { "Lnet/minecraft/world/level/block/state/BlockBehaviour;getCollisionShape(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;" }, at = { @At("HEAD") }, cancellable = true)
    private void onComputeNextCollisionBox(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context, CallbackInfoReturnable cir) {
        if (PacketMine.Eu != null && pos.equals(PacketMine.xg()) && PacketMine.Eu.noCollide.u() && PacketMine.Fu) {
            cir.setReturnValue(Shapes.empty());
        }
    }
}
