/*
 * [去混淆] 原类: a.a.a.b.a.a.i.o
 * [去混淆] 新类: mx.addon.module.HUD
 * [去混淆] 真实模块名: HUD
 * [去混淆] 角色: Client 分类模块类（真实模块名: HUD）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.accessor.MappedRegistryAccessor;
import java.awt.Color;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HUD extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting counter;

    public final mx.addon.setting.ColorSetting secondColor;

    public final mx.addon.setting.ColorSetting H;

    public final mx.addon.setting.BooleanSetting sk;

    public final mx.addon.setting.BooleanSetting aZ;

    public final mx.addon.setting.BooleanSetting renderingUp;

    public final mx.addon.setting.ColorSetting sl;

    public final mx.addon.setting.DoubleSetting pulseSpeed;

    public final mx.addon.setting.BooleanSetting lW;

    public final mx.addon.setting.DoubleSetting saturation;

    public final mx.addon.setting.DoubleSetting rZ;

    public final mx.addon.setting.DoubleSetting sd;

    public final mx.addon.setting.BooleanSetting so;

    public final mx.addon.setting.BooleanSetting durability;

    public final mx.addon.setting.BooleanSetting arrayList;

    public final mx.addon.setting.BooleanSetting ping;

    public final mx.addon.setting.DoubleSetting offset;

    public final mx.addon.setting.BooleanSetting rX;

    public final mx.addon.setting.DoubleSetting sc;

    public final mx.addon.setting.DoubleSetting lD;

    public final mx.addon.setting.BooleanSetting tps;

    public final mx.addon.setting.BooleanSetting armor;

    public final mx.addon.setting.BooleanSetting onlyDebuff;

    public final mx.addon.setting.BooleanSetting backGround;

    public final mx.addon.setting.BooleanSetting jZ;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", HUDPage.jL));

    public final mx.addon.setting.BooleanSetting brand;

    public final mx.addon.setting.ColorSetting bgColor;

    public final mx.addon.setting.EnumSetting lK;

    public final ArrayList sE;

    public final mx.addon.setting.DoubleSetting sa;

    public final mx.addon.setting.DoubleSetting sb;

    public final mx.addon.setting.ColorSetting glow;

    public final mx.addon.setting.ColorSetting rect;

    public final mx.addon.setting.DoubleSetting delay;

    public final mx.addon.setting.StringSetting sm;

    public final mx.addon.setting.BooleanSetting sort;

    public final mx.addon.setting.DoubleSetting lY;

    public final mx.addon.setting.BooleanSetting listSort;

    public final ArrayList sF;

    public final DecimalFormat sD;

    public final mx.addon.setting.DoubleSetting armorOffset;

    public final mx.addon.setting.BooleanSetting speed;

    public final mx.addon.setting.BooleanSetting coords;

    public final mx.addon.setting.BooleanSetting time;

    public static HUD rV;

    public final mx.addon.setting.DoubleSetting se;

    public final mx.addon.setting.BooleanSetting ip;

    public final mx.addon.setting.BooleanSetting su;

    public final mx.addon.setting.EnumSetting colorMode;

    public final mx.addon.setting.DoubleSetting rainbowSpeed;

    public final mx.addon.setting.DoubleSetting sz;

    public final mx.addon.setting.BooleanSetting sx;

    public static boolean $skidonion$100320340;

    public int oO(String s) {
        if (this.rX.u()) {
            s = s.toLowerCase();
        }
        return this.jZ.u() ? (int) mx.addon.manager.FontManager.a.Y(s) : Bh.font.width(s);
    }

    public int lj() {
        return this.jZ.u() ? (int) mx.addon.manager.FontManager.a.aa() : 9;
    }

    public static String oN() {
        if (FakeCoords.uf != null && FakeCoords.uf.bb()) {
            return FakeCoords.uf.pC();
        } else {
            boolean var0 = Bh.level.dimension().equals(Level.NETHER);
            int var1 = Bh.player.getBlockX();
            int var2 = Bh.player.getBlockY();
            int var3 = Bh.player.getBlockZ();
            float var4 = !var0 ? 0.125F : 8.0F;
            int var5 = (int) (Bh.player.getX() * var4);
            int var6 = (int) (Bh.player.getZ() * var4);
            return "XYZ §f" + (var0 ? var1 + ", " + var2 + ", " + var3 + " §7[§f" + var5 + ", " + var6 + "§7]§f" : var1 + ", " + var2 + ", " + var3 + "§7 [§f" + var5 + ", " + var6 + "§7]");
        }
    }

    public int oQ(double counter) {
        return this.colorMode.al() != ColorMode.ln ? this.oR(counter).getRGB() : this.H.a().getRGB();
    }

    public void oP(GuiGraphics drawContext, String s, int y) {
        if (this.sx.u()) {
            if (this.rX.u()) {
                s = s.toLowerCase();
            }
            mx.addon.render.TextRenderer.zM(drawContext, s, 2.0, y, this.oQ(20.0), this.jZ.u(), this.aZ.u());
        } else if (this.sl.f) {
            mx.addon.render.TextRenderer.zO(drawContext, s, 2.0, y, this.H.a(), this.sl.a(), this.pulseSpeed.O(), this.counter.Q(), this.jZ.u(), this.aZ.u());
        } else {
            mx.addon.render.TextRenderer.zM(drawContext, s, 2.0, y, this.H.a().getRGB(), this.jZ.u(), this.aZ.u());
        }
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.sk.u()) {
            if (this.sl.f) {
                mx.addon.render.TextRenderer.zO(drawContext, this.sm.ab().replaceAll((String) "%version%", (String) "2.1.4").replaceAll((String) "%hackname%", (String) "MXTOP"), this.offset.Q(), this.offset.Q(), this.H.a(), this.sl.a(), this.pulseSpeed.O(), this.counter.Q(), this.jZ.u(), this.aZ.u());
            } else {
                mx.addon.render.TextRenderer.zM(drawContext, this.sm.ab().replaceAll((String) "%version%", (String) "2.1.4").replaceAll((String) "%hackname%", (String) "MXTOP"), this.offset.Q(), this.offset.Q(), this.H.a().getRGB(), this.jZ.u(), this.aZ.u());
            }
        }
        int var3 = this.lj();
        if (this.coords.u()) {
            String var4 = oN();
            this.oP(drawContext, var4, Bh.getWindow().getGuiScaledHeight() - var3 - (Bh.screen instanceof ChatScreen ? 15 : 0));
        }
        HudArrayListEntry.a(drawContext, this.sE, this.renderingUp.u());
        if (this.arrayList.u()) {
            HudArrayListEntry.a(drawContext, this.sF, !this.renderingUp.u());
        }
    }

    @EventSubscribe(c = -999)
    public void nE(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (event.s()) {
                HudArrayListEntry.b(this.sE, this.sort.u());
                if (this.arrayList.u()) {
                    HudArrayListEntry.b(this.sF, this.listSort.u());
                }
            }
        }
    }

    static {
        NativeLoader.___(152, HUD.class);
        NativeRegistration.___152_470(HUD.class);
    }

    public int oS() {
        return this.jZ.u() ? (int) mx.addon.manager.FontManager.a.aa() : 9;
    }

    public Color oR(double delay) {
        if (this.colorMode.al() == ColorMode.lo) {
            return this.secondColor.f ? mx.addon.render.ColorGradientUtils.f(this.H.a(), this.secondColor.a(), delay, this.counter.Q(), this.pulseSpeed.O()) : mx.addon.render.ColorGradientUtils.g(this.H.a(), delay, this.counter.Q(), this.pulseSpeed.O());
        } else if (this.colorMode.al() == ColorMode.lp) {
            double var3 = Math.ceil((System.currentTimeMillis() * this.rainbowSpeed.O() + delay * this.delay.O()) / 20.0);
            return Color.getHSBColor((float) (var3 % 360.0 / 360.0), this.saturation.P() / 255.0F, 1.0F);
        } else {
            return this.H.a();
        }
    }

    public static String ap(MobEffectInstance pe) {
        if (pe.isInfiniteDuration()) {
            return (String) "∞";
        } else {
            int var1 = pe.getDuration();
            int var2 = var1 / 1200;
            int var3 = var1 % 1200 / 20;
            return String.format((String) "%d:%02d", var2, var3);
        }
    }

    public HUD() {
        super((String) "HUD", mx.addon.module.Category.Client);
        this.renderingUp = this.bA(new mx.addon.setting.BooleanSetting((String) "RenderingUp", false, () -> this.ec.aq(HUDPage.jL)));
        this.jZ = this.bA(new mx.addon.setting.BooleanSetting((String) "Font", true, () -> this.ec.aq(HUDPage.jL)));
        this.aZ = this.bA(new mx.addon.setting.BooleanSetting((String) "Shadow", true, () -> this.ec.aq(HUDPage.jL)));
        this.rX = this.bA(new mx.addon.setting.BooleanSetting((String) "LowerCase", false, () -> this.ec.aq(HUDPage.jL)));
        this.sort = this.bA(new mx.addon.setting.BooleanSetting((String) "Sort", false, () -> this.ec.aq(HUDPage.jL)));
        this.rZ = this.bz(new mx.addon.setting.DoubleSetting((String) "XOffset", 0.0, 0.0, 50.0, 0.1, () -> this.ec.aq(HUDPage.jL)));
        this.sa = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.0, 0.0, 50.0, 0.1, () -> this.ec.aq(HUDPage.jL)));
        this.lD = this.bz(new mx.addon.setting.DoubleSetting((String) "TextOffset", 0.0, -10.0, 10.0, 0.1, () -> this.ec.aq(HUDPage.jL)));
        this.sb = this.bz(new mx.addon.setting.DoubleSetting((String) "Interval", 0.0, 0.0, 15.0, 0.1, () -> this.ec.aq(HUDPage.jL)));
        this.sc = this.bz(new mx.addon.setting.DoubleSetting((String) "EnableLength", 200, 0, 1000, () -> this.ec.aq(HUDPage.jL)));
        this.sd = this.bz(new mx.addon.setting.DoubleSetting((String) "DisableLength", 200, 0, 1000, () -> this.ec.aq(HUDPage.jL)));
        this.se = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeLength", 200, 0, 1000, () -> this.ec.aq(HUDPage.jL)));
        this.lK = this.bB(new mx.addon.setting.EnumSetting((String) "Easing", mx.addon.math.EasingFunction.CircInOut, () -> this.ec.aq(HUDPage.jL)));
        this.arrayList = this.bA(new mx.addon.setting.BooleanSetting((String) "ArrayList", true, () -> this.ec.aq(HUDPage.jM)).B());
        this.listSort = this.bA(new mx.addon.setting.BooleanSetting((String) "ListSort", true, () -> this.ec.aq(HUDPage.jM) && this.arrayList.y()));
        this.armor = this.bA(new mx.addon.setting.BooleanSetting((String) "Armor", true, () -> this.ec.aq(HUDPage.jM)).B());
        this.armorOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "ArmorOffset", 1.0, 0.0, 100.0, -1.0, () -> this.ec.aq(HUDPage.jM) && this.armor.y()));
        this.durability = this.bA(new mx.addon.setting.BooleanSetting((String) "Durability", true, () -> this.ec.aq(HUDPage.jM) && this.armor.y()));
        this.sk = this.bA(new mx.addon.setting.BooleanSetting((String) "WaterMark", true, () -> this.ec.aq(HUDPage.jM)).B());
        this.sl = this.by(new mx.addon.setting.ColorSetting((String) "Pulse", new Color(79, 0, 0), () -> this.ec.aq(HUDPage.jM) && this.sk.y()).f(true));
        this.sm = this.bx(new mx.addon.setting.StringSetting((String) "Title", (String) "%hackname% %version%", () -> this.ec.aq(HUDPage.jM) && this.sk.y()));
        this.offset = this.bz(new mx.addon.setting.DoubleSetting((String) "Offset", 1.0, 0.0, 100.0, -1.0, () -> this.ec.aq(HUDPage.jM) && this.sk.y()));
        this.so = this.bA(new mx.addon.setting.BooleanSetting((String) "FPS", true, () -> this.ec.aq(HUDPage.jM)));
        this.ping = this.bA(new mx.addon.setting.BooleanSetting((String) "Ping", true, () -> this.ec.aq(HUDPage.jM)));
        this.tps = this.bA(new mx.addon.setting.BooleanSetting((String) "TPS", true, () -> this.ec.aq(HUDPage.jM)));
        this.ip = this.bA(new mx.addon.setting.BooleanSetting((String) "IP", false, () -> this.ec.aq(HUDPage.jM)));
        this.time = this.bA(new mx.addon.setting.BooleanSetting((String) "Time", false, () -> this.ec.aq(HUDPage.jM)));
        this.speed = this.bA(new mx.addon.setting.BooleanSetting((String) "Speed", true, () -> this.ec.aq(HUDPage.jM)));
        this.brand = this.bA(new mx.addon.setting.BooleanSetting((String) "Brand", false, () -> this.ec.aq(HUDPage.jM)));
        this.su = this.bA(new mx.addon.setting.BooleanSetting((String) "Potions", true, () -> this.ec.aq(HUDPage.jM))).B();
        this.onlyDebuff = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyDebuff", false, () -> this.ec.aq(HUDPage.jM) && this.su.y())).D((String) "仅负面效果");
        this.coords = this.bA(new mx.addon.setting.BooleanSetting((String) "Coords", true, () -> this.ec.aq(HUDPage.jM)).B());
        this.sx = this.bA(new mx.addon.setting.BooleanSetting((String) "ColorSync", true, () -> this.ec.aq(HUDPage.jM) && this.coords.y()));
        this.colorMode = this.bB(new mx.addon.setting.EnumSetting((String) "ColorMode", ColorMode.lo, () -> this.ec.aq(HUDPage.jN)));
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(208, 0, 0), () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.ln));
        this.rainbowSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "RainbowSpeed", 1.0, 1.0, 10.0, 0.1, () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lp));
        this.saturation = this.bz(new mx.addon.setting.DoubleSetting((String) "Saturation", 220.0, 1.0, 255.0, () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lp));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 220, 0, 1000, () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lp));
        this.secondColor = this.by(new mx.addon.setting.ColorSetting((String) "SecondColor", new Color(255, 0, 0, 255), () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lo).f(true));
        this.pulseSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "PulseSpeed", 1.0, 0.0, 5.0, 0.1, () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lo));
        this.counter = this.bz(new mx.addon.setting.DoubleSetting((String) "Counter", 10, 1, 50, () -> this.ec.aq(HUDPage.jN) && this.colorMode.al() == ColorMode.lo));
        this.lW = this.bA(new mx.addon.setting.BooleanSetting((String) "Blur", false, () -> this.ec.aq(HUDPage.jN)).B());
        this.lY = this.bz(new mx.addon.setting.DoubleSetting((String) "Radius", 10.0, 0.0, 100.0, () -> this.ec.aq(HUDPage.jN) && this.lW.y()));
        this.backGround = this.bA(new mx.addon.setting.BooleanSetting((String) "BackGround", false, () -> this.ec.aq(HUDPage.jN)).B());
        this.sz = this.bz(new mx.addon.setting.DoubleSetting((String) "Width", 0.0, 0.0, 15.0, () -> this.ec.aq(HUDPage.jN) && this.backGround.y()));
        this.bgColor = this.by(new mx.addon.setting.ColorSetting((String) "BGColor", new Color(0, 0, 0, 100), () -> this.ec.aq(HUDPage.jN) && this.backGround.y()));
        this.rect = this.by(new mx.addon.setting.ColorSetting((String) "Rect", new Color(208, 0, 0), () -> this.ec.aq(HUDPage.jN)).f(false));
        this.glow = this.by(new mx.addon.setting.ColorSetting((String) "Glow", new Color(208, 0, 100), () -> this.ec.aq(HUDPage.jN)).f(false));
        this.sD = new DecimalFormat((String) "0.0");
        this.sE = new ArrayList();
        this.sF = new ArrayList();
        this.aU((String) "界面");
        rV = this;
        MxAddon.e.d(new HudModuleListLoader(this));
        for (MobEffect var2 : BuiltInRegistries.MOB_EFFECT) {
            try {
                Holder var3 = (Holder) ((MappedRegistryAccessor) BuiltInRegistries.MOB_EFFECT).getValueToEntry().get(var2);
                this.sE.add(new HudArrayListEntry(this, () -> {
                    MobEffectInstance var2x = Bh.player.getEffect(var3);
                    if (var2x != null) {
                        String var3x = var2.getDisplayName().getString() + " " + (var2x.getAmplifier() + 1);
                        String var4x = ap(var2x);
                        return var3x + " §f" + var4x;
                    } else {
                        return (String) "";
                    }
                }, () -> Bh.player.hasEffect(var3) && this.su.u() && (!this.onlyDebuff.u() || var2.getCategory() == MobEffectCategory.HARMFUL || var2.equals(MobEffects.SLOW_FALLING.value())), var2.getColor()));
            } catch (Exception var4) {
            }
        }
        this.sE.add(new HudArrayListEntry(this, () -> "ServerBrand §f" + (Bh.isLocalServer() ? (String) "Vanilla" : Bh.getConnection().serverBrand().replaceAll((String) "\\(.*?\\)", (String) "")), this.brand::u));
        this.sE.add(new HudArrayListEntry(this, () -> "Server §f" + (Bh.isLocalServer() ? (String) "SinglePlayer" : Bh.getCurrentServer().ip), this.ip::u));
        this.sE.add(new HudArrayListEntry(this, () -> "TPS §f" + MxAddon.w.IC() + " [" + MxAddon.w.ID() + "]", this.tps::u));
        this.sE.add(new HudArrayListEntry(this, () -> {
            double var1 = Bh.player.getX() - Bh.player.xo;
            double var3x = Bh.player.getZ() - Bh.player.zo;
            double var5 = Math.sqrt(var1 * var1 + var3x * var3x) / 1000.0;
            double var7 = 1.388888888888889E-5;
            float var9 = MxAddon.s.d();
            double var10 = var5 / var7 * var9;
            return String.format((String) "Speed §f%skm/h", this.sD.format(var10));
        }, this.speed::u));
        this.sE.add(new HudArrayListEntry(this, () -> "Time §f" + new SimpleDateFormat((String) "h:mm a", Locale.ENGLISH).format(new Date()), this.time::u));
        this.sE.add(new HudArrayListEntry(this, () -> {
            PlayerInfo var0 = Bh.getConnection().getPlayerInfo(Bh.player.getUUID());
            String var1 = var0 == null ? (String) "Unknown" : var0.getLatency() + "ms";
            return "Ping §f" + var1;
        }, this.ping::u));
        this.sE.add(new HudArrayListEntry(this, () -> "FPS §f" + MxAddon.v.b(), this.so::u));
    }

    public static native Object pc(char var0);
}
