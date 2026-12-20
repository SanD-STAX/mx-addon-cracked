/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.vn
 * [去混淆] 新类: mx.addon.mixin.KeyboardHandlerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/KeyboardHandler
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.ClientSetting;
import mx.addon.manager.CommandManager;
import mx.addon.MxAddon;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.GameNarrator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ KeyboardHandler.class })
public class KeyboardHandlerMixin implements MinecraftHolder {

    @Inject(method = { "Lnet/minecraft/client/KeyboardHandler;keyPress(JIIII)V" }, at = { @At("HEAD") })
    private void onKey(long windowPointer, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
        try {
            if (action == 1) {
                MxAddon.j.ok(key);
            }
            if (action == 0) {
                MxAddon.j.AV(key);
            }
        } catch (Exception var9) {
            var9.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm(ChatFormatting.DARK_RED + "[ERROR] onKey " + var9.getMessage());
            }
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/KeyboardHandler;keyPress(JIIII)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/GameNarrator;isActive()Z"), require = 0)
    public boolean hook(GameNarrator instance) {
        return false;
    }
}
