/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.gs
 * [去混淆] 新类: mx.addon.accessor.ServerboundSwingPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundSwingPacket
 */
package mx.addon.accessor;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundSwingPacket.class })
public interface ServerboundSwingPacketAccessor {

    @Accessor("hand")
    InteractionHand getHand();
}
