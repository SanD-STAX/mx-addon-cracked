/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ur
 * [去混淆] 新类: mx.addon.accessor.ServerboundPlayerActionPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundPlayerActionPacket
 */
package mx.addon.accessor;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundPlayerActionPacket.class })
public interface ServerboundPlayerActionPacketAccessor {

    @Accessor("pos")
    BlockPos getPos();

    @Accessor("direction")
    Direction getDirection();

    @Accessor("action")
    Action getAction();
}
