/*
 * [去混淆] 原类: a.a.a.b.a.a.f.y
 * [去混淆] 新类: mx.addon.module.Ambience
 * [去混淆] 真实模块名: Ambience
 * [去混淆] 角色: Render 分类模块类（真实模块名: Ambience）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.GuiRenderEvent;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Ambience extends mx.addon.module.Module {

    public final mx.addon.setting.ColorSetting fogColor;

    public final mx.addon.setting.DoubleSetting time;

    public final mx.addon.setting.ColorSetting dimensionColor;

    public final mx.addon.setting.ColorSetting worldColor;

    public final mx.addon.setting.BooleanSetting forceOverworld;

    public static Ambience JC;

    public final mx.addon.setting.DoubleSetting fogEnd;

    long JR;

    public final mx.addon.setting.BooleanSetting fullBright;

    public final mx.addon.setting.ColorSetting skyColor;

    public final mx.addon.setting.ColorSetting cloudColor;

    public final mx.addon.setting.DoubleSetting luminance;

    public final mx.addon.setting.BooleanSetting customLuminance;

    public final mx.addon.setting.BooleanSetting fogDistance;

    public final mx.addon.setting.ColorSetting filter = this.by(new mx.addon.setting.ColorSetting((String) "Filter", new Color(255, 255, 255, 20)).f(false));

    public final mx.addon.setting.BooleanSetting customTime;

    public final mx.addon.setting.DoubleSetting fogStart;

    public static boolean $skidonion$1776827370;

    @Override
    public void v() {
        if (!bG()) {
            this.JR = Bh.level.getDayTime();
            if (this.customTime.u()) {
                Bh.level.setDayTime((long) this.time.O());
            }
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.customTime.u()) {
            Bh.level.setDayTime((long) this.time.O());
        }
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundSetTimePacket && this.customTime.u()) {
            this.JR = ((ClientboundSetTimePacket) event.o()).getGameTime();
            event.p();
        }
    }

    @Override
    public void z() {
        if (!bG()) {
            Bh.level.setDayTime(this.JR);
        }
    }

    static {
        NativeLoader.___(299, Ambience.class);
        NativeRegistration.___299_60(Ambience.class);
    }

    @EventSubscribe
    public void zx(GuiRenderEvent event) {
        if (this.filter.f) {
            event.b.fill(0, 0, Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight(), this.filter.a().getRGB());
        }
    }

    public Ambience() {
        super((String) "Ambience", (String) "Custom ambience", mx.addon.module.Category.Render);
        this.worldColor = this.by(new mx.addon.setting.ColorSetting((String) "WorldColor", new Color(-1, true)).f(true));
        this.customTime = this.bA(new mx.addon.setting.BooleanSetting((String) "CustomTime", false).B());
        this.time = this.bz(new mx.addon.setting.DoubleSetting((String) "Time", 0, 0, 24000, this.customTime::y));
        this.fogColor = this.by(new mx.addon.setting.ColorSetting((String) "FogColor", new Color(13401557)).f(false));
        this.skyColor = this.by(new mx.addon.setting.ColorSetting((String) "SkyColor", new Color(0)).f(false));
        this.cloudColor = this.by(new mx.addon.setting.ColorSetting((String) "CloudColor", new Color(0)).f(false));
        this.dimensionColor = this.by(new mx.addon.setting.ColorSetting((String) "DimensionColor", new Color(0)).f(false));
        this.fogDistance = this.bA(new mx.addon.setting.BooleanSetting((String) "FogDistance", false).B());
        this.fogStart = this.bz(new mx.addon.setting.DoubleSetting((String) "FogStart", 50, 0, 1000, this.fogDistance::y));
        this.fogEnd = this.bz(new mx.addon.setting.DoubleSetting((String) "FogEnd", 100, 0, 1000, this.fogDistance::y));
        this.fullBright = this.bA(new mx.addon.setting.BooleanSetting((String) "FullBright", false));
        this.forceOverworld = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceOverworld", false));
        this.customLuminance = this.bA(new mx.addon.setting.BooleanSetting((String) "CustomLuminance", false).B().C(() -> {
            if (!bG()) {
                Bh.levelRenderer.allChanged();
            }
        }));
        this.luminance = this.bz(new mx.addon.setting.DoubleSetting((String) "Luminance", 15, 0, 15, this.customLuminance::y).Y(() -> {
            if (!bG() && this.customLuminance.u()) {
                Bh.levelRenderer.allChanged();
            }
        }));
        this.aU((String) "自定义环境");
        JC = this;
    }

    private static native Object zA(char var0);
}
