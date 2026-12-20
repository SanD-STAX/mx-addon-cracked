/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.uu
 * [去混淆] 新类: mx.addon.mixin.GuiMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/Gui
 */
package mx.addon.mixin;

import mx.addon.event.GuiRenderEvent;
import mx.addon.math.EasingFunction;
import mx.addon.render.RenderUtils;
import mx.addon.render.ElytraRenderHelper;
import mx.addon.render.TextRenderer;
import mx.addon.nativebridge.NativeBridge02;
import mx.addon.module.Hotbar;
import mx.addon.module.NoRender;
import mx.addon.module.Crosshair;
import mx.addon.module.ClientSetting;
import mx.addon.module.HUD;
import mx.addon.manager.FontManager;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.tags.FluidTags;
import net.minecraft.client.DeltaTracker;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ Gui.class })
public abstract class GuiMixin {

    @Final
    @Shadow
    private Minecraft minecraft;

    @Unique
    final Color minColor = new Color(196, 0, 0);

    @Unique
    final Color maxColor = new Color(0, 227, 0);

    @Shadow
    @Final
    private static ResourceLocation PUMPKIN_BLUR_LOCATION;

    @Redirect(method = { "Lnet/minecraft/client/gui/Gui;renderArmor(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;IIII)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getArmorValue()I"), require = 1)
    private static int addon$jiafeiArmorValue(Player player) {
        return ElytraRenderHelper.d(player);
    }

    @Shadow
    private void renderTextureOverlay(GuiGraphics context, ResourceLocation identifier, float alpha) {
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderPortalOverlay(Lnet/minecraft/client/gui/GuiGraphics;F)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderPortalOverlay(GuiGraphics context, float nauseaStrength, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.portal.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderEffects(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderStatusEffectOverlay(CallbackInfo info) {
        if (NoRender.Nb.bb() && NoRender.Nb.potionsIcon.u()) {
            info.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/Gui;renderCameraOverlays(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderTextureOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/resources/ResourceLocation;F)V"))
    private void onRenderOverlay(Gui instance, GuiGraphics context, ResourceLocation identifier, float alpha) {
        if (!NoRender.Nb.bb() || !NoRender.Nb.pumpkin.u() || identifier != PUMPKIN_BLUR_LOCATION) {
            this.renderTextureOverlay(context, identifier, alpha);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderHotbarAndDecorations(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = { @At("TAIL") })
    private void onRenderMainHud(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        Player var4;
        if (HUD.rV.bb() && HUD.rV.armor.u() && (var4 = this.getCameraPlayer()) != null) {
            int var5 = context.guiWidth() / 2 + 91;
            int var6 = context.guiHeight() - 28 - HUD.rV.armorOffset.Q();
            if (this.minecraft.gameMode.canHurtPlayer()) {
                var6 -= 16;
            }
            int var7;
            if ((var7 = this.getVehicleMaxHearts(this.getPlayerVehicleWithHealth())) == 0) {
                var6 -= 10;
            }
            int var8 = var4.getMaxAirSupply();
            int var9 = Math.min(var4.getAirSupply(), var8);
            if (var4.isEyeInFluid(FluidTags.WATER) || var9 < var8) {
                int var10 = this.getVisibleVehicleHeartRows(var7) - 1;
                var6 += var10 * 10;
            }
            for (ItemStack var11 : this.minecraft.player.getInventory().armor) {
                var5 -= 20;
                if (!var11.isEmpty()) {
                    context.pose().pushPose();
                    int var12 = NativeBridge02.zo(var11);
                    ItemStack var13 = ElytraRenderHelper.e(var11);
                    context.renderItem(var13, var5, var6);
                    context.renderItemDecorations(this.minecraft.font, var13, var5, var6);
                    if (HUD.rV.durability.u()) {
                        if (HUD.rV.jZ.u()) {
                            FontManager.b.R(context.pose(), var12 + "%", var5 + 1, var6 - FontManager.b.aa() / 2.0F, mx.addon.render.ColorGradientUtils.a(this.minColor, this.maxColor, var12 / 100.0F).getRGB(), HUD.rV.aZ.u());
                        } else {
                            String var14 = var12 + "%";
                            float var15 = var5 + 2;
                            Objects.requireNonNull(this.minecraft.font);
                            TextRenderer.zJ(context, var14, var15, var6 - 2.25F, mx.addon.render.ColorGradientUtils.a(this.minColor, this.maxColor, var12 / 100.0F).getRGB(), 0.5F, HUD.rV.aZ.u());
                        }
                    }
                    context.pose().popPose();
                }
            }
        }
    }

    @Shadow
    private int getVisibleVehicleHeartRows(int t) {
        return 0;
    }

    @Shadow
    private int getVehicleMaxHearts(LivingEntity livingEntity) {
        return 0;
    }

    @Shadow
    private Player getCameraPlayer() {
        return null;
    }

    @Shadow
    private LivingEntity getPlayerVehicleWithHealth() {
        return null;
    }

    @Shadow
    public abstract void render(GuiGraphics var1, DeltaTracker var2);

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" })
    public void renderStart(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        MxAddon.e.b(GuiRenderEvent.a(context));
        if (RenderUtils.em()) {
            RenderUtils.eo(context, 1.0F, RenderUtils.en());
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderItemHotbar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = { @At("HEAD") }, cancellable = true)
    public void renderHotbarCustom(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        if (Hotbar.bS.bb()) {
            ci.cancel();
            Hotbar.bU(tickCounter.getGameTimeDeltaPartialTick(true), context);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderExperienceBar(Lnet/minecraft/client/gui/GuiGraphics;I)V" }, at = { @At("HEAD") }, cancellable = true)
    public void renderXpBarCustom(GuiGraphics context, int x, CallbackInfo ci) {
        if (Hotbar.bS.bb()) {
            ci.cancel();
            Hotbar.bW(x, context.pose());
        }
    }

    @Inject(at = { @At("TAIL") }, method = { "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" })
    public void renderHook(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        try {
            MxAddon.j.AX(context);
        } finally {
            RenderUtils.ep();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;onDisconnected()V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/ChatComponent;clearMessages(Z)V") }, cancellable = true)
    private void onClear(CallbackInfo info) {
        if (ClientSetting.Xp.bb() && ClientSetting.Xp.keepHistory.u()) {
            info.cancel();
        }
    }

    @ModifyArg(method = { "Lnet/minecraft/client/gui/Gui;renderItemHotbar(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V", ordinal = 1), index = 1)
    private int selectedSlotX(int x) {
        if (ClientSetting.Xp.KQ()) {
            double var2 = ClientSetting.mG.a(x, ClientSetting.Xp.hotbarTime.Q(), (EasingFunction) ClientSetting.Xp.XE.al());
            return (int) var2;
        } else {
            return x;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/Gui;renderCrosshair(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderCrosshairBegin(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        if (Crosshair.IZ.bb()) {
            Crosshair.IZ.yX(context);
            ci.cancel();
        }
    }
}
