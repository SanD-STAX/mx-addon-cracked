/*
 * [去混淆] 原类: a.a.a.b.a.a.c.l
 * [去混淆] 新类: mx.addon.module.Timer
 * [去混淆] 真实模块名: Timer
 * [去混淆] 角色: Player 分类模块类（真实模块名: Timer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.math.AnimationTimer;
import mx.addon.MxAddon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Timer extends mx.addon.module.Module {

    boolean Be;

    private final mx.addon.math.CooldownTimer az;

    public static Timer AQ;

    private final mx.addon.setting.EnumSetting ease;

    private final mx.addon.setting.ColorSetting completed;

    final DecimalFormat dT;

    public final mx.addon.setting.DoubleSetting AS;

    long Bd;

    private final mx.addon.setting.BooleanSetting reset;

    private final mx.addon.math.CooldownTimer O;

    public final mx.addon.setting.KeybindSetting AR;

    private final mx.addon.setting.BooleanSetting tickShift;

    private final AnimationTimer Bc;

    private final mx.addon.setting.DoubleSetting yOffset;

    private final mx.addon.setting.BooleanSetting smooth;

    private final mx.addon.setting.DoubleSetting shiftTimer;

    private final mx.addon.setting.DoubleSetting minCharge;

    private final mx.addon.setting.DoubleSetting charge;

    public final mx.addon.setting.DoubleSetting hd = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 1.0, 0.1, 5.0, 0.01));

    private final mx.addon.setting.ColorSetting charging;

    private final mx.addon.setting.BooleanSetting indicator;

    public static boolean $skidonion$2129686908;

    @Override
    public void v() {
        MxAddon.s.b();
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.tickShift.u()) {
            this.O.g(Math.min(Math.max(0L, this.O.b()), (long) this.charge.Q()));
            if (mx.addon.nativebridge.NativeBridge01.V() && !mx.addon.nativebridge.NativeBridge02.zn()) {
                if (!this.Be) {
                    if (this.O.e(this.minCharge.O())) {
                        this.az.a();
                        this.Bd = this.O.b();
                    } else {
                        this.Bd = 0L;
                    }
                    this.Be = true;
                }
                this.O.a();
                if (this.az.h(this.Bd)) {
                    MxAddon.s.b();
                } else if (this.smooth.u()) {
                    double var3 = MxAddon.s.e() + (1.0 - this.Bc.g((mx.addon.math.EasingFunction) this.ease.al())) * (this.shiftTimer.P() - 1.0F) * (this.Bd / this.charge.O());
                    MxAddon.s.a((float) Math.max((double) MxAddon.s.e(), var3));
                } else {
                    MxAddon.s.a(this.shiftTimer.P());
                }
            } else {
                if (this.Be) {
                    MxAddon.s.b();
                    if (this.reset.u()) {
                        this.O.a();
                    } else {
                        this.O.g(Math.max(this.Bd - this.az.b(), 0L));
                    }
                    this.Be = false;
                }
                this.Bc.d(this.O.b());
                this.Bc.a();
            }
            if (this.indicator.u()) {
                double var12 = this.Be ? Math.max(this.Bd - this.az.b(), 0L) : this.O.b();
                boolean var5 = this.Be && var12 > 0.0 || var12 >= this.minCharge.Q();
                double var6 = this.charge.O();
                String var8 = this.dT.format(var12 / var6 * 100.0) + "%";
                Font var9 = Bh.font;
                int var10 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var8) / 2;
                int var11 = Bh.getWindow().getGuiScaledHeight() / 2;
                Objects.requireNonNull(Bh.font);
                drawContext.drawString(var9, var8, var10, var11 + 9 - this.yOffset.Q(), var5 ? this.completed.a().getRGB() : this.charging.a().getRGB(), true);
            }
        }
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.Bd = 0L;
        }
    }

    static {
        NativeLoader.___(222, Timer.class);
        NativeRegistration.___222_50(Timer.class);
    }

    @Override
    public String ak() {
        if (!this.tickShift.u()) {
            return null;
        } else {
            double var1 = this.Be ? Math.max(this.Bd - this.az.b(), 0L) : this.O.b();
            double var3 = this.charge.O();
            double var5 = Math.min(var1 / var3 * 100.0, 100.0);
            return this.dT.format(var5) + "%";
        }
    }

    @Override
    public void z() {
        MxAddon.s.b();
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        MxAddon.s.c();
    }

    public Timer() {
        super((String) "Timer", mx.addon.module.Category.Player);
        this.AR = this.bC(new mx.addon.setting.KeybindSetting((String) "HoldKey", -1));
        this.AS = this.bz(new mx.addon.setting.DoubleSetting((String) "OnKey", 1.0, 0.1, 10.0, 0.01));
        this.dT = new DecimalFormat((String) "0.0");
        this.tickShift = this.bA(new mx.addon.setting.BooleanSetting((String) "TickShift", true).B());
        this.shiftTimer = this.bz(new mx.addon.setting.DoubleSetting((String) "ShiftTimer", 2.0, 1.0, 10.0, 0.1, this.tickShift::y));
        this.charge = this.bz(new mx.addon.setting.DoubleSetting((String) "Charge", 2000.0, 1.0, 10000.0, 50.0, this.tickShift::y).X((String) "ms"));
        this.minCharge = this.bz(new mx.addon.setting.DoubleSetting((String) "MinCharge", 500.0, 1.0, 10000.0, 50.0, this.tickShift::y).X((String) "ms"));
        this.smooth = this.bA(new mx.addon.setting.BooleanSetting((String) "Smooth", true, this.tickShift::y).B());
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut, () -> this.smooth.y() && this.tickShift.y()));
        this.reset = this.bA(new mx.addon.setting.BooleanSetting((String) "Reset", true, this.tickShift::y));
        this.indicator = this.bA(new mx.addon.setting.BooleanSetting((String) "Indicator", true, this.tickShift::y).B());
        this.completed = this.by(new mx.addon.setting.ColorSetting((String) "Completed", new Color(0, 255, 0), () -> this.indicator.y() && this.tickShift.y()));
        this.charging = this.by(new mx.addon.setting.ColorSetting((String) "Charging", new Color(255, 0, 0), () -> this.indicator.y() && this.tickShift.y()));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.0, -200.0, 200.0, 1.0, () -> this.indicator.y() && this.tickShift.y()));
        this.O = new mx.addon.math.CooldownTimer();
        this.az = new mx.addon.math.CooldownTimer();
        this.Bc = new AnimationTimer(500L);
        this.Bd = 0L;
        this.Be = false;
        this.aU((String) "时间加速");
        AQ = this;
    }

    private static native Object a(char var0);
}
