/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.mx
 * [去混淆] 新类: mx.addon.accessor.LocalPlayerAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/player/LocalPlayer
 */
package mx.addon.accessor;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ LocalPlayer.class })
public interface LocalPlayerAccessor {

    @Accessor("positionReminder")
    void setTicksSinceLastPositionPacketSent(int var1);

    @Accessor("yRotLast")
    float getLastYaw();

    @Accessor("yRotLast")
    void setLastYaw(float var1);

    @Accessor("xRotLast")
    float getLastPitch();

    @Accessor("xRotLast")
    void setLastPitch(float var1);
}
