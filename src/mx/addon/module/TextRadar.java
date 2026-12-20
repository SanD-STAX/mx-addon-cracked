/*
 * [去混淆] 原类: a.a.a.b.a.a.i.h
 * [去混淆] 新类: mx.addon.module.TextRadar
 * [去混淆] 真实模块名: TextRadar
 * [去混淆] 角色: Client 分类模块类（真实模块名: TextRadar）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.ChatFormatting;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TextRadar extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting doubleSetting;

    private final mx.addon.setting.BooleanSetting font;

    public static TextRadar jY;

    private final mx.addon.setting.DoubleSetting y;

    private final mx.addon.setting.BooleanSetting effects;

    private final mx.addon.setting.DoubleSetting x;

    private final mx.addon.setting.BooleanSetting pops;

    public final mx.addon.setting.BooleanSetting red;

    private final mx.addon.setting.BooleanSetting shadow;

    private final mx.addon.setting.BooleanSetting health;

    private final mx.addon.setting.ColorSetting color;

    private final DecimalFormat dT = new DecimalFormat((String) "0.0");

    private final mx.addon.setting.ColorSetting friend;

    private final mx.addon.setting.BooleanSetting distance;

    public static boolean $skidonion$1106080906;

    static {
        NativeLoader.___(91, TextRadar.class);
        NativeRegistration.___91_00(TextRadar.class);
    }

    public static ChatFormatting kR(Player player) {
        double var1 = player.getHealth() + player.getAbsorptionAmount();
        if (var1 > 18.0) {
            return ChatFormatting.GREEN;
        } else if (var1 > 16.0) {
            return ChatFormatting.DARK_GREEN;
        } else if (var1 > 12.0) {
            return ChatFormatting.YELLOW;
        } else if (var1 > 8.0) {
            return ChatFormatting.GOLD;
        } else {
            return var1 > 4.0 ? ChatFormatting.RED : ChatFormatting.DARK_RED;
        }
    }

    public static ChatFormatting kS(int totems) {
        if (jY.red.u()) {
            return ChatFormatting.RED;
        } else if (totems > 10) {
            return ChatFormatting.DARK_RED;
        } else if (totems > 8) {
            return ChatFormatting.RED;
        } else if (totems > 6) {
            return ChatFormatting.GOLD;
        } else if (totems > 4) {
            return ChatFormatting.YELLOW;
        } else {
            return totems > 2 ? ChatFormatting.DARK_GREEN : ChatFormatting.GREEN;
        }
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        int var3 = this.y.Q();
        ArrayList var4 = new ArrayList(Bh.level.players());
        var4.sort(Comparator.comparingDouble(player -> Bh.player.distanceTo((Entity) player)));
        for (Player var6 : (java.lang.Iterable<Player>) (var4)) {
            if (var6 != Bh.player) {
                StringBuilder var7 = new StringBuilder();
                String var8 = this.doubleSetting.u() ? (String) "  " : (String) " ";
                if (this.health.u()) {
                    var7.append(kR(var6));
                    var7.append(this.dT.format(var6.getHealth() + var6.getAbsorptionAmount()));
                    var7.append(var8);
                }
                var7.append(ChatFormatting.RESET);
                var7.append(var6.getName().getString());
                if (this.distance.u()) {
                    var7.append(var8);
                    var7.append(ChatFormatting.WHITE);
                    var7.append(this.dT.format(Bh.player.distanceTo(var6)));
                    var7.append((String) "m");
                }
                if (this.effects.u()) {
                    if (var6.hasEffect(MobEffects.MOVEMENT_SLOWDOWN)) {
                        var7.append(var8);
                        var7.append(ChatFormatting.GRAY);
                        var7.append((String) "Lv.");
                        var7.append(var6.getEffect(MobEffects.MOVEMENT_SLOWDOWN).getAmplifier() + 1);
                        var7.append(var8);
                        var7.append(var6.getEffect(MobEffects.MOVEMENT_SLOWDOWN).getDuration() / 20 + 1);
                        var7.append((String) "s");
                    }
                    if (var6.hasEffect(MobEffects.MOVEMENT_SPEED)) {
                        var7.append(var8);
                        var7.append(ChatFormatting.AQUA);
                        var7.append((String) "Lv.");
                        var7.append(var6.getEffect(MobEffects.MOVEMENT_SPEED).getAmplifier() + 1);
                        var7.append(var8);
                        var7.append(var6.getEffect(MobEffects.MOVEMENT_SPEED).getDuration() / 20 + 1);
                        var7.append((String) "s");
                    }
                    if (var6.hasEffect(MobEffects.DAMAGE_BOOST)) {
                        var7.append(var8);
                        var7.append(ChatFormatting.DARK_RED);
                        var7.append((String) "Lv.");
                        var7.append(var6.getEffect(MobEffects.DAMAGE_BOOST).getAmplifier() + 1);
                        var7.append(var8);
                        var7.append(var6.getEffect(MobEffects.DAMAGE_BOOST).getDuration() / 20 + 1);
                        var7.append((String) "s");
                    }
                    if (var6.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
                        var7.append(var8);
                        var7.append(ChatFormatting.BLUE);
                        var7.append((String) "Lv.");
                        var7.append(var6.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier() + 1);
                        var7.append(var8);
                        var7.append(var6.getEffect(MobEffects.DAMAGE_RESISTANCE).getDuration() / 20 + 1);
                        var7.append((String) "s");
                    }
                }
                int var10;
                if (this.pops.u() && (var10 = MxAddon.o.pe(var6)) > 0) {
                    var7.append(var8);
                    var7.append(kS(var10));
                    var7.append((String) "-");
                    var7.append(var10);
                }
                boolean var11;
                if (!(var11 = MxAddon.p.au(var6)) || this.friend.f) {
                    int var12 = var11 ? this.friend.a().getRGB() : this.color.a().getRGB();
                    if (this.font.u()) {
                        mx.addon.manager.FontManager.a.R(drawContext.pose(), var7.toString(), this.x.Q(), var3, var12, this.shadow.u());
                    } else {
                        drawContext.drawString(Bh.font, var7.toString(), this.x.Q(), var3, var12, this.shadow.u());
                    }
                    int var14;
                    if (this.font.u()) {
                        var14 = (int) mx.addon.manager.FontManager.a.aa();
                    } else {
                        var14 = 9;
                    }
                    var3 += var14;
                }
            }
        }
    }

    public TextRadar() {
        super((String) "TextRadar", mx.addon.module.Category.Client);
        this.font = this.bA(new mx.addon.setting.BooleanSetting((String) "Font", true));
        this.shadow = this.bA(new mx.addon.setting.BooleanSetting((String) "Shadow", true));
        this.x = this.bz(new mx.addon.setting.DoubleSetting((String) "X", 0, 0, 1500));
        this.y = this.bz(new mx.addon.setting.DoubleSetting((String) "Y", 100, 0, 1000));
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255)));
        this.friend = this.by(new mx.addon.setting.ColorSetting((String) "Friend").f(true));
        this.doubleSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Double", false));
        this.health = this.bA(new mx.addon.setting.BooleanSetting((String) "Health", true));
        this.pops = this.bA(new mx.addon.setting.BooleanSetting((String) "Pops", true));
        this.red = this.bA(new mx.addon.setting.BooleanSetting((String) "Red", false));
        this.distance = this.bA(new mx.addon.setting.BooleanSetting((String) "Distance", true));
        this.effects = this.bA(new mx.addon.setting.BooleanSetting((String) "Effects", true));
        this.aU((String) "文字雷达");
        jY = this;
    }

    private static native Object kU(char var0);
}
