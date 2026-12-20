/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.vl
 * [去混淆] 新类: mx.addon.accessor.MultiPlayerGameModeAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/multiplayer/MultiPlayerGameMode
 */
package mx.addon.accessor;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ MultiPlayerGameMode.class })
public interface MultiPlayerGameModeAccessor {

    @Accessor("carriedIndex")
    int getLastSelectedSlot();

    @Accessor("carriedIndex")
    void setLastSelectedSlot(int var1);
}
