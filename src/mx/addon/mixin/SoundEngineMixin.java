/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.zc
 * [去混淆] 新类: mx.addon.mixin.SoundEngineMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/sounds/SoundEngine
 */
package mx.addon.mixin;

import mx.addon.event.SoundPlayEvent;
import mx.addon.MxAddon;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ SoundEngine.class })
public class SoundEngineMixin {

    @Inject(method = { "Lnet/minecraft/client/sounds/SoundEngine;play(Lnet/minecraft/client/resources/sounds/SoundInstance;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onPlay(SoundInstance soundInstance, CallbackInfo info) {
        SoundPlayEvent var3 = SoundPlayEvent.ak(soundInstance);
        MxAddon.e.b(var3);
        if (var3.q()) {
            info.cancel();
        }
    }
}
