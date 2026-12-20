/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.yd
 * [去混淆] 新类: mx.addon.accessor.ClientboundSetEntityMotionPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ClientboundSetEntityMotionPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ClientboundSetEntityMotionPacket.class })
public interface ClientboundSetEntityMotionPacketAccessor {

    @Mutable
    @Accessor("xa")
    void setX(int var1);

    @Mutable
    @Accessor("ya")
    void setY(int var1);

    @Mutable
    @Accessor("za")
    void setZ(int var1);

    @Accessor("xa")
    int getX();

    @Accessor("ya")
    int getY();

    @Accessor("za")
    int getZ();
}
