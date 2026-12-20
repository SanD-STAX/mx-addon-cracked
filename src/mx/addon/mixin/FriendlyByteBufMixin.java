/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.wt
 * [去混淆] 新类: mx.addon.mixin.FriendlyByteBufMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/network/FriendlyByteBuf
 */
package mx.addon.mixin;

import mx.addon.module.AntiPacket;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({ FriendlyByteBuf.class })
public abstract class FriendlyByteBufMixin {

    @ModifyArg(method = { "Lnet/minecraft/network/FriendlyByteBuf;readNbt(Lio/netty/buffer/ByteBuf;)Lnet/minecraft/nbt/CompoundTag;" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/network/FriendlyByteBuf;readNbt(Lio/netty/buffer/ByteBuf;Lnet/minecraft/nbt/NbtAccounter;)Lnet/minecraft/nbt/Tag;"))
    private static NbtAccounter xlPackets(NbtAccounter sizeTracker) {
        return AntiPacket.ze.bb() && AntiPacket.ze.decode.u() ? NbtAccounter.unlimitedHeap() : sizeTracker;
    }
}
