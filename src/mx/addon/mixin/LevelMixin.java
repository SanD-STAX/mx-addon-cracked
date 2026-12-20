/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.wz
 * [去混淆] 新类: mx.addon.mixin.LevelMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/Level
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.support.CombatTargetUtils;
import mx.addon.module.InteractTweaks;
import mx.addon.module.SelfTrap;
import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Level.class })
public abstract class LevelMixin {

    @Inject(method = { "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;" }, at = { @At("HEAD") }, cancellable = true)
    public void blockStateHook(BlockPos pos, CallbackInfoReturnable cir) {
        if (MinecraftHolder.Bh.level != null && MinecraftHolder.Bh.level.isInWorldBounds(pos)) {
            if (SelfTrap.gf.contains(pos)) {
                cir.setReturnValue(Blocks.AIR.defaultBlockState());
                return;
            }
            if (!ClientSetting.Xp.mioCompatible.u()) {
                boolean var3 = CombatTargetUtils.Ot;
                mx.addon.support.BlockStatePos var4 = CombatTargetUtils.DS();
                if (var3 || var4 != null) {
                    LevelChunk var5 = MinecraftHolder.Bh.level.getChunk(pos.getX() >> 4, pos.getZ() >> 4);
                    BlockState var6 = var5.getBlockState(pos);
                    if (var4 != null && var4.H() != null && pos.equals(var4.n())) {
                        cir.setReturnValue(var4.H());
                        return;
                    }
                    if (var3) {
                        if (MxAddon.f.hf(var6.getBlock())) {
                            return;
                        }
                        cir.setReturnValue(Blocks.AIR.defaultBlockState());
                    }
                } else if (InteractTweaks.kn.kL && MinecraftHolder.Bh.level.getChunk(pos.getX() >> 4, pos.getZ() >> 4).getBlockState(pos).getBlock() == Blocks.BEDROCK) {
                    cir.setReturnValue(Blocks.AIR.defaultBlockState());
                }
            }
        }
    }
}
