/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.go
 * [去混淆] 新类: mx.addon.accessor.ServerboundContainerClosePacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundContainerClosePacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundContainerClosePacket.class })
public interface ServerboundContainerClosePacketAccessor {

    @Accessor("containerId")
    int getSyncId();
}
