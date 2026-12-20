/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.mn
 * [去混淆] 新类: mx.addon.mixin.MinecraftMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/Minecraft
 */
package mx.addon.mixin;

import mx.addon.event.EventPhase;
import mx.addon.event.AttackEvent;
import mx.addon.event.ScreenChangeEvent;
import mx.addon.event.WindowResizeEvent;
import mx.addon.event.WorldChangeEvent;
import mx.addon.event.MinecraftTickEvent;
import mx.addon.render.RenderUtils;
import mx.addon.render.WindowTitleBuilder;
import mx.addon.render.text.FontRegistry;
import mx.addon.module.InteractTweaks;
import mx.addon.module.ClientsideSpear;
import mx.addon.module.AutoSpear;
import mx.addon.module.ClientSetting;
import mx.addon.manager.CommandManager;
import mx.addon.manager.ShaderStyle;
import mx.addon.manager.FontManager;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.util.thread.ReentrantBlockableEventLoop;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Minecraft.class })
public abstract class MinecraftMixin extends ReentrantBlockableEventLoop {

    @Shadow
    @Final
    public Gui gui;

    @Shadow
    public int missTime;

    @Shadow
    public LocalPlayer player;

    @Shadow
    public HitResult hitResult;

    @Shadow
    public MultiPlayerGameMode gameMode;

    @Final
    @Shadow
    public ParticleEngine particleEngine;

    @Shadow
    public ClientLevel level;

    @Shadow
    private IntegratedServer singleplayerServer;

    @Shadow
    public Screen screen;

    @Shadow
    @Final
    private Window window;

    @Unique
    private static long MXStartTs = 0L;

    public MinecraftMixin(String string) {
        super(string);
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;resizeDisplay()V" }, at = { @At("TAIL") })
    private void captureResize(CallbackInfo ci) {
        MxAddon.e.b(new WindowResizeEvent(this.window));
    }

    @Redirect(method = { "Lnet/minecraft/client/Minecraft;runTick(Z)V" }, at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;limitDisplayFPS(I)V"), require = 0)
    public void fpsHook(int fps) {
        if (!ClientSetting.Xp.fuckFpsLimit.u()) {
            RenderSystem.limitDisplayFPS(fps);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;<init>(Lnet/minecraft/client/main/GameConfig;)V" }, at = { @At("TAIL") })
    void postWindowInit(GameConfig args, CallbackInfo ci) {
        FontManager.c();
        try {
            FontRegistry.b(8.0F);
            FontRegistry.f = FontRegistry.c("calibri", 1, 11.0F);
        } catch (Exception var4) {
            var4.printStackTrace();
        }
        MXStartTs = System.currentTimeMillis();
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onSetScreen(Screen screen, CallbackInfo info) {
        ScreenChangeEvent var3 = ScreenChangeEvent.ad(screen);
        MxAddon.e.b(var3);
        if (var3.q()) {
            info.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;runTick(Z)V" }, at = { @At("TAIL") })
    private void mxMagentaOverlay(CallbackInfo ci) {
        Screen var2 = this.screen;
        if (var2 != null) {
            boolean var3 = var2 instanceof TitleScreen;
            boolean var4 = var2 instanceof ProgressScreen || var2 instanceof ReceivingLevelScreen || var2 instanceof ConnectScreen;
            if (var3 || var4) {
                if (!MxAddon.t.pR()) {
                    float var6 = this.window.getGuiScaledWidth();
                    float var7 = this.window.getGuiScaledHeight();
                    float var8 = (float) (System.currentTimeMillis() % 100000L) / 1000.0F;
                    ManagedShaderEffect var9 = MxAddon.t.pM(ShaderStyle.aW);
                    var9.setUniformValue("alpha2", 0.85F);
                    var9.setUniformValue("rgb", 0.78F, 0.05F, 0.59F);
                    var9.setUniformValue("rgb1", 0.56F, 0.06F, 0.68F);
                    var9.setUniformValue("rgb2", 0.93F, 0.12F, 0.63F);
                    var9.setUniformValue("rgb3", 0.64F, 0.0F, 0.64F);
                    var9.setUniformValue("step", 180.0F);
                    var9.setUniformValue("radius", 2.0F);
                    var9.setUniformValue("quality", 1.0F);
                    var9.setUniformValue("divider", 150.0F);
                    var9.setUniformValue("maxSample", 10.0F);
                    var9.setUniformValue("resolution", var6, var7);
                    var9.setUniformValue("time", var8 * 300.0F);
                    var9.render(((Minecraft)(Object) this).getTimer().getGameTimeDeltaPartialTick(true));
                    PoseStack var10 = new PoseStack();
                    var6 = this.window.getGuiScaledWidth();
                    var7 = this.window.getGuiScaledHeight();
                    long var11 = System.currentTimeMillis();
                    long var13 = var11 - MXStartTs;
                    if (var13 < 2400L) {
                        float var30 = Math.max(0.0F, Math.min(1.0F, (float) var13 / 2400.0F));
                        int var31 = (int) (180.0 * Math.sin(var30 * Math.PI));
                        Color var32 = new Color(28, 60, 110, var31);
                        Color var33 = new Color(190, 50, 160, var31);
                        RenderUtils.dD(var10, 0.0F, 0.0F, var6, var7, var32, var33);
                        float var34 = Math.min(var6, var7) * (0.12F + 0.18F * var30);
                        RenderUtils.dO(var10, var6 / 2.0F, var7 / 2.0F, var34, new Color(255, 255, 255, (int) (70.0F * var30)), 80);
                        RenderUtils.dO(var10, var6 / 2.0F, var7 / 2.0F, var34 * 1.2F, new Color(120, 220, 255, (int) (50.0F * var30)), 80);
                    } else {
                        float var15 = (float) (var11 % 6000L) / 6000.0F;
                        float var16 = 0.523599F;
                        float var17 = (float) Math.tan(var16) * var7;
                        float var18 = -var7;
                        float var19 = 28.0F;
                        float var20 = var15 * var19 * 5.2F;
                        int var21 = new Color(230, 60, 170, 64).getRGB();
                        int var22 = new Color(160, 40, 130, 48).getRGB();
                        int var23 = new Color(255, 255, 255, 42).getRGB();
                        for (float var24 = var18; var24 < var6; var24 += var19) {
                            float var25 = var24 + var20;
                            RenderUtils.dF(var10, var25, 0.0F, var25 + var17, var7, var21);
                            float var26 = var25 + var17 * 0.25F;
                            float var27 = var7 * 0.25F;
                            RenderUtils.dO(var10, var26, var27, 2.5F, new Color(var23, true), 32);
                        }
                        for (float var35 = var18 + var19 / 2.0F; var35 < var6; var35 += var19) {
                            float var36 = var35 + var20 * 0.85F;
                            RenderUtils.dF(var10, var36, 0.0F, var36 + var17, var7, var22);
                            float var37 = var36 + var17 * 0.65F;
                            float var38 = var7 * 0.6F;
                            RenderUtils.dO(var10, var37, var38, 2.0F, new Color(var23, true), 28);
                        }
                    }
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startAttack()Z" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/HitResult;getType()Lnet/minecraft/world/phys/HitResult$Type;", shift = Shift.BEFORE) })
    public void onAttack(CallbackInfoReturnable cir) {
        MxAddon.e.b(AttackEvent.S());
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startAttack()Z" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;swing(Lnet/minecraft/world/InteractionHand;)V", shift = Shift.AFTER) })
    public void onAttackPost(CallbackInfoReturnable cir) {
        MxAddon.e.b(AttackEvent.T());
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startAttack()Z" }, at = { @At("HEAD") }, cancellable = true)
    public void doAttackSpearJab(CallbackInfoReturnable cir) {
        if (this.player != null && mx.addon.world.WorldUtils04.a(this.player.getMainHandItem())) {
            cir.setReturnValue(false);
            ClientsideSpear.tx();
            this.player.swing(InteractionHand.MAIN_HAND);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startAttack()Z" }, at = { @At("HEAD") }, cancellable = true)
    public void doAttackHook(CallbackInfoReturnable cir) {
        AttackEvent var2 = new AttackEvent();
        MxAddon.e.b(var2);
        if (var2.q()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startAttack()Z" }, at = { @At("HEAD") }, cancellable = true)
    public void friendlyDoAttack(CallbackInfoReturnable cir) {
        if (this.hitResult instanceof EntityHitResult var3 && mx.addon.compat.InteractPacketFilter.a(var3.getEntity())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;startUseItem()V" }, at = { @At("HEAD") }, cancellable = true)
    private void onDoItemUse(CallbackInfo ci) {
        if (this.player != null && mx.addon.world.WorldUtils04.a(this.player.getMainHandItem())) {
            if (AutoSpear.Bo()) {
                ci.cancel();
                if (AutoSpear.Bp()) {
                    this.gameMode.useItem(this.player, InteractionHand.MAIN_HAND);
                }
            } else if (this.hitResult != null && this.hitResult.getType() == Type.BLOCK) {
                ci.cancel();
                this.gameMode.useItem(this.player, InteractionHand.MAIN_HAND);
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;disconnect(Lnet/minecraft/client/gui/screens/Screen;)V" }, at = { @At("HEAD") })
    private void onDisconnect(Screen screen, CallbackInfo info) {
        MxAddon.e.b(WorldChangeEvent.a);
        if (MxAddon.j != null) {
            MxAddon.j.bt();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;disconnect(Lnet/minecraft/client/gui/screens/Screen;)V" }, at = { @At("HEAD") })
    private void clearTitleMixin(Screen screen, CallbackInfo info) {
        if (ClientSetting.Xp.titleFix.u()) {
            this.gui.clear();
            this.gui.resetTitleTimes();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Minecraft;continueAttack(Z)V" }, at = { @At("HEAD") }, cancellable = true)
    private void handleBlockBreaking(boolean breaking, CallbackInfo ci) {
        if (this.missTime <= 0 && this.player.isUsingItem() && InteractTweaks.kn.lf()) {
            if (breaking && this.hitResult != null && this.hitResult.getType() == Type.BLOCK) {
                BlockHitResult var3 = (BlockHitResult) this.hitResult;
                BlockPos var4 = var3.getBlockPos();
                Direction var5;
                if (!this.level.getBlockState(var4).isAir() && this.gameMode.continueDestroyBlock(var4, var5 = var3.getDirection())) {
                    this.particleEngine.crack(var4, var5);
                    this.player.swing(InteractionHand.MAIN_HAND);
                }
            } else {
                this.gameMode.stopDestroyBlock();
            }
            ci.cancel();
        }
    }

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/Minecraft;tick()V" })
    public void tickHead(CallbackInfo info) {
        try {
            MxAddon.e.b(MinecraftTickEvent.G(EventPhase.ev));
        } catch (Exception var3) {
            var3.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred (MinecraftClient.tick() [HEAD]) Message: [" + var3.getMessage() + "]");
            }
        }
    }

    @Inject(at = { @At("TAIL") }, method = { "Lnet/minecraft/client/Minecraft;tick()V" })
    public void tickTail(CallbackInfo info) {
        try {
            MxAddon.e.b(MinecraftTickEvent.G(EventPhase.ew));
        } catch (Exception var3) {
            var3.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred (MinecraftClient.tick() [TAIL]) Message: [" + var3.getMessage() + "]");
            }
        }
    }

    @Overwrite
    private String createTitle() {
        return WindowTitleBuilder.a((Minecraft)(Object) this);
    }

    @Shadow
    public ClientPacketListener getConnection() {
        return null;
    }

    @Shadow
    public ServerData getCurrentServer() {
        return null;
    }
}
