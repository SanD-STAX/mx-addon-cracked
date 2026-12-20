/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.pb
 * [去混淆] 新类: mx.addon.mixin.ToastComponentMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/components/toasts/ToastComponent
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ToastComponent.class })
public class ToastComponentMixin {

    @Inject(method = { "Lnet/minecraft/client/gui/components/toasts/ToastComponent;render(Lnet/minecraft/client/gui/GuiGraphics;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void hookDraw(GuiGraphics context, CallbackInfo ci) {
        if (NoRender.Nb.guiToast.u()) {
            ci.cancel();
        }
    }
}
