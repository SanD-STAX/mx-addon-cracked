/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.jh
 * [去混淆] 新类: mx.addon.accessor.ServerboundPongPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/common/ServerboundPongPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.common.ServerboundPongPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundPongPacket.class })
public interface ServerboundPongPacketAccessor {

    @Accessor("id")
    int getParameter();
}
