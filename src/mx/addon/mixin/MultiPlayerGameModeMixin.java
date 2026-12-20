/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.jg
 * [去混淆] 新类: mx.addon.mixin.MultiPlayerGameModeMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/multiplayer/MultiPlayerGameMode
 */
package mx.addon.mixin;

import mx.addon.event.HandSwingEvent;
import mx.addon.event.ItemUseEvent;
import mx.addon.event.BlockDestroyEvent;
import mx.addon.module.InteractTweaks;
import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ MultiPlayerGameMode.class })
public class MultiPlayerGameModeMixin {

    @Shadow
    private ItemStack destroyingItem;

    @ModifyVariable(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;sameDestroyTarget(Lnet/minecraft/core/BlockPos;)Z" }, at = @At("STORE"))
    private ItemStack stack(ItemStack stack) {
        return InteractTweaks.kn.ld() ? this.destroyingItem : stack;
    }

    @ModifyConstant(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;continueDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z" }, constant = { @Constant(intValue = 5) })
    private int MiningCooldownFix(int value) {
        return InteractTweaks.kn.le() ? 0 : value;
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;" }, at = { @At("HEAD") }, cancellable = true)
    private void hookInteractItem(Player player, InteractionHand hand, CallbackInfoReturnable cir) {
        ItemUseEvent var4 = ItemUseEvent.m(hand);
        MxAddon.e.b(var4);
        if (var4.q()) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;" }, at = { @At("RETURN") })
    private void hookInteractItemReturn(Player player, InteractionHand hand, CallbackInfoReturnable cir) {
        MxAddon.e.b(ItemUseEvent.n(hand));
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;" }, at = { @At("HEAD") }, cancellable = true)
    private void hookInteractBlock(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable cir) {
        HandSwingEvent var5 = HandSwingEvent.ae(hand);
        MxAddon.e.b(var5);
        if (var5.q()) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;" }, at = { @At("RETURN") })
    private void hookInteractBlockReturn(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable cir) {
        MxAddon.e.b(HandSwingEvent.af(hand));
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;stopDestroyBlock()V" }, at = { @At("HEAD") }, cancellable = true)
    private void hookCancelBlockBreaking(CallbackInfo callbackInfo) {
        if (InteractTweaks.kn.lc()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;startDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z" }, at = { @At("HEAD") }, cancellable = true)
    private void onAttackBlock(BlockPos pos, Direction direction, CallbackInfoReturnable cir) {
        BlockDestroyEvent var4 = BlockDestroyEvent.F(pos, direction);
        MxAddon.e.b(var4);
        if (var4.q()) {
            cir.setReturnValue(false);
        }
    }
}
