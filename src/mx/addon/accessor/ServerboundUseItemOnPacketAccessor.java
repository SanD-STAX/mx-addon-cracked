/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.qw
 * [去混淆] 新类: mx.addon.accessor.ServerboundUseItemOnPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundUseItemOnPacket
 */
package mx.addon.accessor;

import net.minecraft.world.InteractionHand;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundUseItemOnPacket.class })
public interface ServerboundUseItemOnPacketAccessor {

    @Accessor("blockHit")
    BlockHitResult getBlockHitResult();

    @Accessor("hand")
    InteractionHand getHand();
}
