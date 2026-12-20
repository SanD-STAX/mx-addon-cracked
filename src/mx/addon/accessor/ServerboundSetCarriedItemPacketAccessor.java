/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.vw
 * [去混淆] 新类: mx.addon.accessor.ServerboundSetCarriedItemPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundSetCarriedItemPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundSetCarriedItemPacket.class })
public interface ServerboundSetCarriedItemPacketAccessor {

    @Accessor("slot")
    int getSelectedSlot();
}
