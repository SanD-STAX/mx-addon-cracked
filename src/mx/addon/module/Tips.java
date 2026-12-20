/*
 * [去混淆] 原类: a.a.a.b.a.a.b.e
 * [去混淆] 新类: mx.addon.module.Tips
 * [去混淆] 真实模块名: Tips
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Tips）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.Holder;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Tips extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer dV;

    private final mx.addon.math.CooldownTimer dW;

    public static Tips dC;

    final DecimalFormat dT;

    private final mx.addon.setting.DoubleSetting pyOffset;

    public final mx.addon.setting.BooleanSetting dQ;

    private final mx.addon.setting.EnumSetting resistanceRemainColor;

    public final mx.addon.setting.EnumSetting totemColor;

    public final mx.addon.setting.BooleanSetting popCounter;

    public final mx.addon.setting.BooleanSetting bE;

    public final mx.addon.setting.BooleanSetting dD = this.bA(new mx.addon.setting.BooleanSetting((String) "VisualRange", false).B());

    public final mx.addon.setting.BooleanSetting dI;

    int dX;

    int dY;

    public final mx.addon.setting.BooleanSetting resistance;

    private final mx.addon.setting.EnumSetting strengthTimerColor;

    final int dU;

    private final mx.addon.setting.EnumSetting resistanceTimerColor;

    public final mx.addon.setting.BooleanSetting dH;

    public final mx.addon.setting.BooleanSetting dJ;

    public final mx.addon.setting.BooleanSetting resistanceLevelCheck;

    public final mx.addon.setting.DoubleSetting tyOffset2;

    public final mx.addon.setting.BooleanSetting dE = this.bA(new mx.addon.setting.BooleanSetting((String) "Friends", false, this.dD::y));

    private final mx.addon.setting.EnumSetting strengthRemainColor;

    public final mx.addon.setting.BooleanSetting dG;

    public static boolean $skidonion$699167418;

    @EventSubscribe
    public void fE(mx.addon.event.EntityRemoveEvent event) {
        if (this.dD.u() && event.b() instanceof Player && event.b().getDisplayName() != null) {
            Object var2 = event.b().getDisplayName().getString();
            boolean var3 = MxAddon.p.at((String) var2);
            if ((!var3 || this.dE.u()) && event.b() != Bh.player) {
                mx.addon.manager.CommandManager.HP((var3 ? ChatFormatting.AQUA.toString() + var2 : ChatFormatting.WHITE.toString() + var2) + "§f left your visual range.", event.b().getId() + 777);
                Bh.level.playSound(Bh.player, Bh.player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 100.0F, 1.9F);
            }
        }
    }

    public native void fJ(String message, int id);

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.dH.u() && this.dV.d(1.4)) {
            String var3 = "Server not responding (" + this.dT.format(this.dV.b() / 1000.0) + "s)";
            Font var4 = Bh.font;
            int var5 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var3) / 2;
            Objects.requireNonNull(Bh.font);
            drawContext.drawString(var4, var3, var5, 19, this.dU, true);
        }
        if (this.dI.u() && !this.dW.d(1.5)) {
            String var9 = "Lagback (" + this.dT.format((1500L - this.dW.b()) / 1000.0) + "s)";
            Font var10 = Bh.font;
            int var13 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var9) / 2;
            Objects.requireNonNull(Bh.font);
            drawContext.drawString(var10, var9, var13, 28, this.dU, true);
        }
        if (this.dJ.u()) {
            StringBuilder var11 = new StringBuilder();
            if (this.resistance.u()) {
                this.fG(var11, MobEffects.DAMAGE_RESISTANCE, this.dX, this.resistanceLevelCheck.u(), (ChatFormatting) this.resistanceRemainColor.al(), (ChatFormatting) this.resistanceTimerColor.al());
            }
            if (this.bE.u()) {
                this.fG(var11, MobEffects.DAMAGE_BOOST, this.dY, false, (ChatFormatting) this.strengthRemainColor.al(), (ChatFormatting) this.strengthTimerColor.al());
            }
            Font var14 = Bh.font;
            String var6 = var11.toString();
            int var7 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var11.toString()) / 2;
            int var8 = Bh.getWindow().getGuiScaledHeight() / 2;
            Objects.requireNonNull(Bh.font);
            drawContext.drawString(var14, var6, var7, var8 + 9 - this.pyOffset.Q(), -1, true);
        }
        if (this.dQ.u()) {
            Font var12 = Bh.font;
            String var15 = ((ChatFormatting) this.totemColor.al()).toString() + mx.addon.nativebridge.NativeBridge03.yV(Items.TOTEM_OF_UNDYING);
            int var16 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var15) / 2;
            int var17 = Bh.getWindow().getGuiScaledHeight() / 2;
            Objects.requireNonNull(Bh.font);
            drawContext.drawString(var12, var15, var16, var17 + 9 - this.tyOffset2.Q(), -1, true);
        }
    }

    @EventSubscribe
    public void fD(mx.addon.event.EntityAddEvent event) {
        if (this.dD.u() && event.h() instanceof Player && event.h().getDisplayName() != null) {
            Object var2 = event.h().getDisplayName().getString();
            boolean var3 = MxAddon.p.at((String) var2);
            if ((!var3 || this.dE.u()) && event.h() != Bh.player) {
                mx.addon.manager.CommandManager.HP((var3 ? ChatFormatting.AQUA.toString() + var2 : ChatFormatting.WHITE.toString() + var2) + "§f entered your visual range.", event.h().getId() + 777);
                Bh.level.playSound(Bh.player, Bh.player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 100.0F, 1.9F);
            }
        }
    }

    static {
        NativeLoader.___(48, Tips.class);
        NativeRegistration.___48_40(Tips.class);
    }

    public Tips() {
        super((String) "Tips", mx.addon.module.Category.Misc);
        this.popCounter = this.bA(new mx.addon.setting.BooleanSetting((String) "PopCounter", true));
        this.dG = this.bA(new mx.addon.setting.BooleanSetting((String) "DeathCoords", true));
        this.dH = this.bA(new mx.addon.setting.BooleanSetting((String) "ServerLag", true));
        this.dI = this.bA(new mx.addon.setting.BooleanSetting((String) "LagBack", true));
        this.dJ = this.bA(new mx.addon.setting.BooleanSetting((String) "Potion", true).B());
        this.pyOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "PYOffset", 0, -200, 200, this.dJ::y)).Z((String) "Y偏移");
        this.resistance = this.bA(new mx.addon.setting.BooleanSetting((String) "Resistance", true, this.dJ::y).B()).D((String) "抗性");
        this.resistanceLevelCheck = this.bA(new mx.addon.setting.BooleanSetting((String) "ResistanceLevelCheck", true, () -> this.dJ.y() && this.resistance.y()));
        this.resistanceRemainColor = this.bB(new mx.addon.setting.EnumSetting((String) "ResistanceRemainColor", ChatFormatting.YELLOW, () -> this.dJ.y() && this.resistance.y())).ap((String) "抗性数量颜色");
        this.resistanceTimerColor = this.bB(new mx.addon.setting.EnumSetting((String) "ResistanceTimerColor", ChatFormatting.BLUE, () -> this.dJ.y() && this.resistance.y())).ap((String) "抗性计时器颜色");
        this.bE = this.bA(new mx.addon.setting.BooleanSetting((String) "Strength", true, this.dJ::y).B()).D((String) "力量");
        this.strengthRemainColor = this.bB(new mx.addon.setting.EnumSetting((String) "StrengthRemainColor", ChatFormatting.RED, () -> this.dJ.y() && this.bE.y())).ap((String) "力量数量颜色");
        this.strengthTimerColor = this.bB(new mx.addon.setting.EnumSetting((String) "StrengthTimerColor", ChatFormatting.DARK_RED, () -> this.dJ.y() && this.bE.y())).ap((String) "力量计时器颜色");
        this.dQ = this.bA(new mx.addon.setting.BooleanSetting((String) "Totem", true)).B().D((String) "图腾");
        this.tyOffset2 = this.bz(new mx.addon.setting.DoubleSetting((String) "TYOffset2", -11.5, -200.0, 200.0, this.dQ::y)).Z((String) "Y偏移");
        this.totemColor = this.bB(new mx.addon.setting.EnumSetting((String) "TotemColor", ChatFormatting.WHITE, this.dQ::y)).ap((String) "颜色");
        this.dT = new DecimalFormat((String) "0.0");
        this.dU = new Color(190, 0, 0).getRGB();
        this.dV = new mx.addon.math.CooldownTimer();
        this.dW = new mx.addon.math.CooldownTimer();
        this.dX = 0;
        this.dY = 0;
        this.aU((String) "提示");
        dC = this;
    }

    private native void fG(StringBuilder stringBuilder, Holder effect, int potionCount, boolean levelCheck, ChatFormatting remainColor, ChatFormatting timerColor);

    @EventSubscribe
    public void fI(mx.addon.event.PlayerKillEvent event) {
        if (this.popCounter.u()) {
            Player var2 = event.b();
            int var3 = 1;
            if (MxAddon.o.sG.containsKey(var2.getName().getString())) {
                var3 = (Integer) MxAddon.o.sG.get(var2.getName().getString());
            }
            if (var3 == 1) {
                if (var2.equals(Bh.player)) {
                    this.fJ("§fYou§r popped §f" + var3 + "§r totem.", var2.getId());
                } else {
                    this.fJ("§f" + var2.getName().getString() + " §rpopped §f" + var3 + "§r totems.", var2.getId());
                }
            } else if (var2.equals(Bh.player)) {
                this.fJ("§fYou§r popped §f" + var3 + "§r totem.", var2.getId());
            } else {
                this.fJ("§f" + var2.getName().getString() + " §rhas popped §f" + var3 + "§r totems.", var2.getId());
            }
        }
    }

    @EventSubscribe
    public void fF(mx.addon.event.PacketReceiveEvent event) {
        this.dV.a();
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.dW.a();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.dJ.u()) {
            if (this.resistance.u()) {
                this.dX = mx.addon.nativebridge.NativeBridge03.Ah((MobEffect) MobEffects.DAMAGE_RESISTANCE.value());
            }
            if (this.bE.u()) {
                this.dY = mx.addon.nativebridge.NativeBridge03.Ah((MobEffect) MobEffects.DAMAGE_BOOST.value());
            }
        }
    }

    @EventSubscribe
    public void fH(mx.addon.event.PlayerDeathEvent event) {
        Player var2 = event.b();
        if (this.popCounter.u()) {
            if (MxAddon.o.sG.containsKey(var2.getName().getString())) {
                int var3 = (Integer) MxAddon.o.sG.get(var2.getName().getString());
                if (var3 == 1) {
                    if (var2.equals(Bh.player)) {
                        this.fJ("§fYou§r died after popping §f" + var3 + "§r totem.", var2.getId());
                    } else {
                        this.fJ("§f" + var2.getName().getString() + "§r died after popping §f" + var3 + "§r totem.", var2.getId());
                    }
                } else if (var2.equals(Bh.player)) {
                    this.fJ("§fYou§r died after popping §f" + var3 + "§r totems.", var2.getId());
                } else {
                    this.fJ("§f" + var2.getName().getString() + "§r died after popping §f" + var3 + "§r totems.", var2.getId());
                }
            } else if (var2.equals(Bh.player)) {
                this.fJ((String) "§fYou§r died.", var2.getId());
            } else {
                this.fJ("§f" + var2.getName().getString() + "§r died.", var2.getId());
            }
        }
        if (this.dG.u() && var2 == Bh.player) {
            this.bm("§4You died at " + var2.getBlockX() + ", " + var2.getBlockY() + ", " + var2.getBlockZ());
        }
    }

    private static native Object fK(char var0);
}
