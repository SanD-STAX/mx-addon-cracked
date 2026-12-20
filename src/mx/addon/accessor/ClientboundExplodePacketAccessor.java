/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.nq
 * [去混淆] 新类: mx.addon.accessor.ClientboundExplodePacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ClientboundExplodePacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ClientboundExplodePacket.class })
public interface ClientboundExplodePacketAccessor {

    @Mutable
    @Accessor("knockbackX")
    void setVelocityX(float var1);

    @Mutable
    @Accessor("knockbackY")
    void setVelocityY(float var1);

    @Mutable
    @Accessor("knockbackZ")
    void setVelocityZ(float var1);

    @Accessor("knockbackX")
    float getX();

    @Accessor("knockbackY")
    float getY();

    @Accessor("knockbackZ")
    float getZ();
}
