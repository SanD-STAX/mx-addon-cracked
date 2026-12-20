/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.os
 * [去混淆] 新类: mx.addon.mixin.BlockStateMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/block/state/BlockState
 */
package mx.addon.mixin;

import mx.addon.event.BlockStateEvent;
import com.mojang.serialization.MapCodec;
import mx.addon.MxAddon;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ BlockState.class })
public abstract class BlockStateMixin extends BlockStateBase {

    public BlockStateMixin(Block block, Reference2ObjectArrayMap propertyMap, MapCodec mapCodec) {
        super(block, propertyMap, mapCodec);
    }

    public InteractionResult useWithoutItem(Level world, Player player, BlockHitResult hit) {
        MxAddon.e.b(BlockStateEvent.a((BlockState)(Object) this));
        return super.useWithoutItem(world, player, hit);
    }
}
