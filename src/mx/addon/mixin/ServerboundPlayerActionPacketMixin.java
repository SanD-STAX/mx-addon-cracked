/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ie
 * [去混淆] 新类: mx.addon.mixin.ServerboundPlayerActionPacketMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/network/protocol/game/ServerboundPlayerActionPacket
 */
package mx.addon.mixin;

import mx.addon.module.ClientsideSpear;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ServerboundPlayerActionPacket.class })
public class ServerboundPlayerActionPacketMixin {

    @Shadow
    @Final
    private BlockPos pos;

    @Shadow
    @Final
    private Direction direction;

    @Shadow
    @Final
    private int sequence;

    @Inject(method = { "Lnet/minecraft/network/protocol/game/ServerboundPlayerActionPacket;write(Lnet/minecraft/network/FriendlyByteBuf;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void write(FriendlyByteBuf buf, CallbackInfo ci) {
        if ((Object) this == ClientsideSpear.Ab) {
            ci.cancel();
            buf.writeVarInt(7);
            buf.writeBlockPos(this.pos);
            buf.writeByte(this.direction.get3DDataValue());
            buf.writeVarInt(this.sequence);
        }
    }
}
