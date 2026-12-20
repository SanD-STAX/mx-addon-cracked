/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.zm
 * [去混淆] 新类: mx.addon.accessor.ServerboundInteractPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundInteractPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundInteractPacket.class })
public interface ServerboundInteractPacketAccessor {

    @Accessor("entityId")
    int getEntityId();

    @Mutable
    @Accessor("entityId")
    void setEntityId(int var1);
}
