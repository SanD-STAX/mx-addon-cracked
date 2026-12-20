/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.xb
 * [去混淆] 新类: mx.addon.mixin.BlockItemMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/item/BlockItem
 */
package mx.addon.mixin;

import mx.addon.event.BlockPlaceEvent;
import mx.addon.module.Module;
import mx.addon.MxAddon;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ BlockItem.class })
public class BlockItemMixin {

    @Inject(method = { "Lnet/minecraft/world/item/BlockItem;placeBlock(Lnet/minecraft/world/item/context/BlockPlaceContext;Lnet/minecraft/world/level/block/state/BlockState;)Z" }, at = { @At("RETURN") })
    private void onPlace(@NotNull BlockPlaceContext context, BlockState state, CallbackInfoReturnable info) {
        if (!Module.bG()) {
            if (context.getLevel().isClientSide) {
                MxAddon.e.b(BlockPlaceEvent.a(context.getClickedPos(), state.getBlock()));
            }
        }
    }
}
