/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ug
 * [去混淆] 新类: mx.addon.accessor.ServerboundUseItemPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundUseItemPacket
 */
package mx.addon.accessor;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundUseItemPacket.class })
public interface ServerboundUseItemPacketAccessor {

    @Accessor("hand")
    InteractionHand getHand();
}
