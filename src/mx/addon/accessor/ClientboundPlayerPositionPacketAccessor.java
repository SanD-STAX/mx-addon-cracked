/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.po
 * [去混淆] 新类: mx.addon.accessor.ClientboundPlayerPositionPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ClientboundPlayerPositionPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ClientboundPlayerPositionPacket.class })
public interface ClientboundPlayerPositionPacketAccessor {

    @Mutable
    @Accessor("yRot")
    void setYaw(float var1);

    @Mutable
    @Accessor("xRot")
    void setPitch(float var1);
}
