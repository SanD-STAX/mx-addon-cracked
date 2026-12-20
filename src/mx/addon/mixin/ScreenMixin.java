/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ct
 * [去混淆] 新类: mx.addon.mixin.ScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/Screen
 */
package mx.addon.mixin;

import mx.addon.module.ClientSetting;
import mx.addon.module.ClickGui;
import mx.addon.gui.video.VideoBackground;
import mx.addon.gui.video.GradientShaderBackground;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ Screen.class })
public class ScreenMixin {

    @Shadow
    public int width;

    @Shadow
    public int height;

    @Shadow
    protected Minecraft minecraft;

    @Inject(method = { "Lnet/minecraft/client/gui/screens/Screen;renderBackground(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = { @At("HEAD") }, cancellable = true)
    public void renderInGameBackgroundHook(GuiGraphics context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();
        if (this.minecraft.level == null) {
            VideoBackground var6 = VideoBackground.a("submenu");
            if (!var6.g() && !var6.h() && !var6.i()) {
                var6.b("/assets/mx-addon/videos/submenu.mp4");
            }
            if (var6.i() || !var6.g() && !var6.h()) {
                GradientShaderBackground var7 = GradientShaderBackground.a();
                var7.b();
                var7.c(0);
            } else {
                var6.d(context, this.width, this.height);
            }
            mx.addon.render.RenderUtils.dD(context.pose(), 0.0F, 0.0F, this.width, this.height, new Color(0, 0, 0, 80), new Color(0, 0, 0, 40));
        } else {
            if (ClientSetting.Xp.darkening.u()) {
                this.renderMenuBackground(context);
            }
            if (this.minecraft.level != null && ClickGui.lH().mA.f) {
                context.fillGradient(0, 0, this.width, this.height, ClickGui.lH().mA.a().getRGB(), ClickGui.lH().mB.a().getRGB());
            }
        }
    }

    @Shadow
    protected void renderPanorama(GuiGraphics context, float delta) {
    }

    @Shadow
    protected void renderMenuBackground(GuiGraphics context) {
    }

    @Shadow
    public void onClose() {
    }

    @Shadow
    public ScreenRectangle getRectangle() {
        return null;
    }

    @Shadow
    protected GuiEventListener addRenderableWidget(GuiEventListener drawableElement) {
        return null;
    }
}
