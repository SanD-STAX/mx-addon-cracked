/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.he
 * [去混淆] 新类: mx.addon.mixin.TitleScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/TitleScreen
 */
package mx.addon.mixin;

import mx.addon.gui.MainMenuScreen;
import mx.addon.gui.LoadingScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.SplashRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ TitleScreen.class })
public class TitleScreenMixin {

    @Inject(method = { "Lnet/minecraft/client/gui/screens/TitleScreen;init()V" }, at = { @At("HEAD") }, cancellable = true)
    private void replaceTitleScreen(CallbackInfo ci) {
        if (!((Object) this instanceof MainMenuScreen) && !((Object) this instanceof LoadingScreen)) {
            mx.addon.gui.video.VideoBackground var2 = mx.addon.gui.video.VideoBackground.a("mainmenu");
            if (!var2.g() && !var2.i()) {
                Minecraft.getInstance().setScreen(new LoadingScreen());
            } else {
                Minecraft.getInstance().setScreen(new MainMenuScreen());
            }
            ci.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/screens/TitleScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/LogoRenderer;renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IF)V"))
    private void disableLogo(LogoRenderer instance, GuiGraphics context, int i, float f) {
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/screens/TitleScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)I"))
    private int disableVersionText(GuiGraphics instance, Font textRenderer, String text, int x, int y, int color) {
        return 0;
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/screens/TitleScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/SplashRenderer;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/client/gui/Font;I)V"))
    private void disableSplash(SplashRenderer instance, GuiGraphics context, int i, Font textRenderer, int alpha) {
    }
}
