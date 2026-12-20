/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.my
 * [去混淆] 新类: mx.addon.accessor.ServerboundMovePlayerPacketAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/network/protocol/game/ServerboundMovePlayerPacket
 */
package mx.addon.accessor;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ServerboundMovePlayerPacket.class })
public interface ServerboundMovePlayerPacketAccessor {

    @Mutable
    @Accessor("onGround")
    void setOnGround(boolean var1);

    @Mutable
    @Accessor("xRot")
    void setPitch(float var1);

    @Mutable
    @Accessor("yRot")
    void setYaw(float var1);

    @Mutable
    @Accessor("x")
    void setX(double var1);

    @Mutable
    @Accessor("z")
    void setZ(double var1);

    @Mutable
    @Accessor("y")
    void setY(double var1);
}
