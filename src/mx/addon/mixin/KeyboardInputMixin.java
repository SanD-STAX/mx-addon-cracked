/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.eb
 * [去混淆] 新类: mx.addon.mixin.KeyboardInputMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/player/KeyboardInput
 */
package mx.addon.mixin;

import mx.addon.event.KeyboardInputEvent;
import mx.addon.MxAddon;
import net.minecraft.client.player.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ KeyboardInput.class })
public class KeyboardInputMixin {

    @Inject(method = { "Lnet/minecraft/client/player/Input;tick(ZF)V" }, at = { @At(value = "FIELD", target = "Lnet/minecraft/client/player/KeyboardInput;shiftKeyDown:Z", shift = Shift.AFTER) }, cancellable = true)
    private void keyInput(boolean slowDown, float slowDownFactor, CallbackInfo ci) {
        KeyboardInputEvent var4 = KeyboardInputEvent.y();
        MxAddon.e.b(var4);
        if (var4.q()) {
            ci.cancel();
        }
    }
}
