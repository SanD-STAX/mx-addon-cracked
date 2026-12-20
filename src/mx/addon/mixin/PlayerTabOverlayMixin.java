/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.fp
 * [去混淆] 新类: mx.addon.mixin.PlayerTabOverlayMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/components/PlayerTabOverlay
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.ExtraTab;
import mx.addon.module.IRC;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import java.util.Comparator;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.gui.components.PlayerFaceRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ PlayerTabOverlay.class })
public abstract class PlayerTabOverlayMixin {

    @Final
    @Shadow
    private static Comparator PLAYER_COMPARATOR;

    private int mxLastColumns = 1;

    @Shadow
    protected abstract List getPlayerInfos();

    @Inject(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getPlayerInfos()Ljava/util/List;" }, at = { @At("HEAD") }, cancellable = true)
    private void collectPlayerEntriesHook(CallbackInfoReturnable cir) {
        if (ExtraTab.Tv.bb()) {
            cir.setReturnValue(MinecraftHolder.Bh.player.connection.getListedOnlinePlayers().stream().sorted(PLAYER_COMPARATOR).limit(ExtraTab.Tv.lh.Q()).toList());
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;getNameForDisplay(Lnet/minecraft/client/multiplayer/PlayerInfo;)Lnet/minecraft/network/chat/Component;" }, at = { @At("RETURN") }, cancellable = true)
    private void mxUserPlayerName(PlayerInfo entry, CallbackInfoReturnable cir) {
        Component var3 = (Component) cir.getReturnValue();
        if (var3 != null && entry != null) {
            if (IRC.Rv != null) {
                String var4 = IRC.Rv.Gk(entry.getProfile().getName());
                if (!var4.isEmpty()) {
                    cir.setReturnValue(Component.literal(var4).append(var3));
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, at = { @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I", shift = Shift.BEFORE) })
    private void hookRender(CallbackInfo ci, @Local(ordinal = 5) LocalIntRef o, @Local(ordinal = 6) LocalIntRef p) {
        int var4 = this.getPlayerInfos().size();
        int var5 = 1;
        int var6;
        for (var6 = (var4 + var5 - 1) / var5; var6 > ExtraTab.Tv.columns.Q(); var6 = (var4 + var5 - 1) / var5) {
            var5++;
        }
        o.set(var6);
        p.set(var5);
        this.mxLastColumns = Math.max(1, var5);
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))
    private int redirectLayoutWidth(int a, int b) {
        int var3 = Math.min(a, b);
        if (ExtraTab.Tv != null && ExtraTab.Tv.bb()) {
            int var4 = this.mxLastColumns;
            if (var4 <= 0) {
                return var3;
            } else {
                int var5 = var3 / var4;
                int var6 = b / var4 - 13;
                int var7 = var6 + ExtraTab.Tv.entryWidth.Q();
                var7 += this.mxPingTextReserve();
                int var8 = a / var4;
                if (var7 > var8) {
                    var7 = var8;
                }
                if (var7 < 1) {
                    var7 = 1;
                }
                return var7 * var4;
            }
        } else {
            return var3;
        }
    }

    private int mxPingTextReserve() {
        if (ExtraTab.Tv != null && ExtraTab.Tv.bb() && ExtraTab.Tv.pingMs.u()) {
            Font var1 = MinecraftHolder.Bh != null ? MinecraftHolder.Bh.font : null;
            return var1 == null ? 0 : var1.width("9999ms") + 5;
        } else {
            return 0;
        }
    }

    @ModifyConstant(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, slice = { @Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I")) }, constant = { @Constant(intValue = 9, ordinal = 3) })
    private int modifyRowHeight(int original) {
        return ExtraTab.Tv != null && ExtraTab.Tv.bb() ? ExtraTab.Tv.entryHeight.Q() : original;
    }

    @ModifyConstant(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, slice = { @Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I")) }, constant = { @Constant(intValue = 8, ordinal = 0) })
    private int modifyEntryBoxHeight(int original) {
        return this.mxEntryHeight(original);
    }

    @ModifyConstant(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, slice = { @Slice(from = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I")) }, constant = { @Constant(intValue = 8, ordinal = 1) })
    private int modifyAvatarSize(int original) {
        return this.mxEntryHeight(original);
    }

    private int mxEntryHeight(int original) {
        if (ExtraTab.Tv != null && ExtraTab.Tv.bb()) {
            int var2 = ExtraTab.Tv.entryHeight.Q();
            return Math.max(4, Math.round(original * (var2 / 9.0F)));
        } else {
            return original;
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerFaceRenderer;draw(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/resources/ResourceLocation;IIIZZ)V"))
    private void redirectSkinHead(GuiGraphics context, ResourceLocation texture, int x, int y, int size, boolean hatVisible, boolean flip) {
        if (ExtraTab.Tv != null && ExtraTab.Tv.bb() && ExtraTab.Tv.skinHead.u()) {
            float var8 = (float) ExtraTab.Tv.headScale.O();
            if (var8 <= 1.0F) {
                PlayerFaceRenderer.draw(context, texture, x, y, size, true, flip);
            } else {
                float var9 = x + size / 2.0F;
                float var10 = y + size / 2.0F;
                PoseStack var11 = context.pose();
                var11.pushPose();
                var11.translate(var9, var10, 0.0F);
                var11.scale(var8, var8, 1.0F);
                var11.translate(-var9, -var10, 0.0F);
                PlayerFaceRenderer.draw(context, texture, x, y, size, true, flip);
                var11.popPose();
            }
        } else {
            PlayerFaceRenderer.draw(context, texture, x, y, size, hatVisible, flip);
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;renderPingIcon(Lnet/minecraft/client/gui/GuiGraphics;IIILnet/minecraft/client/multiplayer/PlayerInfo;)V"))
    private void redirectLatencyIcon(PlayerTabOverlay self, GuiGraphics context, int width, int x, int y, PlayerInfo entry) {
        if (ExtraTab.Tv != null && ExtraTab.Tv.bb() && ExtraTab.Tv.pingMs.u() && entry != null) {
            int var7 = entry.getLatency();
            if (var7 < 0) {
                this.renderPingIcon(context, width, x, y, entry);
            } else {
                String var8 = var7 + "ms";
                Font var9 = MinecraftHolder.Bh.font;
                int var10 = var9.width(var8);
                int var11 = x - 9;
                int var12 = var11 + width - var10 - 2;
                int var14 = x + 2;
                if (var12 < var14) {
                    var12 = var14;
                }
                int var15;
                if (var7 < 150) {
                    var15 = -11141291;
                } else if (var7 < 300) {
                    var15 = -171;
                } else if (var7 < 600) {
                    var15 = -22016;
                } else {
                    var15 = -43691;
                }
                context.drawString(var9, var8, var12, y, var15);
            }
        } else {
            this.renderPingIcon(context, width, x, y, entry);
        }
    }

    @Shadow
    protected abstract void renderPingIcon(GuiGraphics var1, int var2, int var3, int var4, PlayerInfo var5);
}
