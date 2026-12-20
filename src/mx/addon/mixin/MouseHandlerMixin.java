/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.hj
 * [去混淆] 新类: mx.addon.mixin.MouseHandlerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/MouseHandler
 */
package mx.addon.mixin;

import mx.addon.bridge.MixinBridge02;
import mx.addon.module.AutoRegearLala;
import mx.addon.MxAddon;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import com.mojang.blaze3d.platform.InputConstants;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ MouseHandler.class })
public class MouseHandlerMixin implements MixinBridge02 {

    @Shadow
    private boolean mouseGrabbed;

    @Final
    @Shadow
    private Minecraft minecraft;

    @Shadow
    private double xpos;

    @Shadow
    private double ypos;

    @Inject(method = { "Lnet/minecraft/client/MouseHandler;onPress(JIII)V" }, at = { @At("HEAD") })
    private void onMouse(long window, int button, int action, int mods, CallbackInfo ci) {
        int var7 = -(button + 2);
        if (action == 1) {
            MxAddon.j.ok(var7);
        }
        if (action == 0) {
            MxAddon.j.AV(var7);
        }
    }

    @Override
    public void mxClient$lock() {
        if (this.minecraft.isWindowActive() && !this.mouseGrabbed) {
            if (!Minecraft.ON_OSX) {
                KeyMapping.setAll();
            }
            this.mouseGrabbed = true;
            this.xpos = this.minecraft.getWindow().getScreenWidth() / 2.0;
            this.ypos = this.minecraft.getWindow().getScreenHeight() / 2.0;
            InputConstants.grabOrReleaseMouse(this.minecraft.getWindow().getWindow(), 212995, this.xpos, this.ypos);
        }
    }

    private static boolean lalaSilent() {
        AutoRegearLala var0 = AutoRegearLala.ez;
        return var0 != null && var0.bb() && var0.eQ;
    }

    @Inject(method = { "Lnet/minecraft/client/MouseHandler;onMove(JDD)V" }, at = { @At("HEAD") })
    private void mxClient$keepCursorLocked(long window, double mouseX, double mouseY, CallbackInfo ci) {
        boolean var8 = AutoRegearLala.ez != null && AutoRegearLala.ez.bb() && AutoRegearLala.ez.eQ;
        if (var8 || lalaSilent()) {
            if (this.minecraft.player != null && this.minecraft.isWindowActive()) {
                if (!this.mouseGrabbed) {
                    this.mouseGrabbed = true;
                    this.xpos = this.minecraft.getWindow().getScreenWidth() / 2.0;
                    this.ypos = this.minecraft.getWindow().getScreenHeight() / 2.0;
                    InputConstants.grabOrReleaseMouse(this.minecraft.getWindow().getWindow(), 212995, this.xpos, this.ypos);
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/MouseHandler;releaseMouse()V" }, at = { @At("HEAD") }, cancellable = true)
    private void mxClient$blockUnlockCursor(CallbackInfo ci) {
        boolean var2 = AutoRegearLala.ez != null && AutoRegearLala.ez.bb() && AutoRegearLala.ez.eQ;
        if (var2 || lalaSilent()) {
            if (!this.mouseGrabbed && this.minecraft.isWindowActive()) {
                this.mouseGrabbed = true;
                this.xpos = this.minecraft.getWindow().getScreenWidth() / 2.0;
                this.ypos = this.minecraft.getWindow().getScreenHeight() / 2.0;
                InputConstants.grabOrReleaseMouse(this.minecraft.getWindow().getWindow(), 212995, this.xpos, this.ypos);
            }
            ci.cancel();
        }
    }
}
