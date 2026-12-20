/*
 * [去混淆] 原类: a.a.a.b.a.a.g.o
 * [去混淆] 新类: mx.addon.module.FastFall
 * [去混淆] 真实模块名: FastFall
 * [去混淆] 角色: Movement 分类模块类（真实模块名: FastFall）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FastFall extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting timer;

    private final mx.addon.setting.BooleanSetting useTimer;

    private final mx.addon.math.CooldownTimer dV;

    private final mx.addon.setting.DoubleSetting height;

    private final mx.addon.setting.BooleanSetting anchor;

    boolean kW;

    private boolean kX;

    private final mx.addon.setting.BooleanSetting noLag;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", FastFallMode.iS));

    public static boolean $skidonion$418157418;

    @EventSubscribe
    public void lq(mx.addon.event.TimerEvent event) {
        if (!bG()) {
            if (!Bh.player.onGround() && this.kX) {
                event.ai(this.timer.P());
            }
        }
    }

    static {
        NativeLoader.___(100, FastFall.class);
        NativeRegistration.___100_10(FastFall.class);
    }

    private native boolean ls();

    private native int lr();

    @EventSubscribe
    public void kV(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && event.o() instanceof ClientboundPlayerPositionPacket) {
            this.dV.a();
        }
    }

    @EventSubscribe(c = -100)
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!bG()) {
            if (Bh.player.onGround() && this.anchor.u() && this.lr() != 0 && this.lr() <= this.height.O() && this.ls()) {
                event.N(event.K() * 0.05);
                event.P(event.M() * 0.05);
            }
        }
    }

    public FastFall() {
        super((String) "FastFall", (String) "Miyagi son simulator", mx.addon.module.Category.Movement);
        this.noLag = this.bA(new mx.addon.setting.BooleanSetting((String) "NoLag", true, () -> this.mode.al() == FastFallMode.iS));
        this.useTimer = this.bA(new mx.addon.setting.BooleanSetting((String) "UseTimer", false));
        this.timer = this.bz(new mx.addon.setting.DoubleSetting((String) "Timer", 2.5, 1.0, 8.0, 0.1, this.useTimer::u));
        this.anchor = this.bA(new mx.addon.setting.BooleanSetting((String) "Anchor", true));
        this.height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 10.0, 1.0, 20.0, 0.5));
        this.dV = new mx.addon.math.CooldownTimer();
        this.kW = false;
        this.aU((String) "快速坠落");
    }

    @Override
    public void z() {
        this.kX = false;
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if ((!(this.height.O() > 0.0) || !(this.lr() > this.height.O())) && !Bh.player.isInWall() && !Bh.player.isUnderWater() && !Bh.player.isInLava() && !Bh.player.isSuppressingSlidingDownLadder() && this.dV.h(1000L) && !Bh.player.isFallFlying() && !Fly.JS.bb() && !bG()) {
            if (!MxAddon.g.iA(Bh.player)) {
                if (Bh.player.onGround() && this.mode.al() == FastFallMode.iS) {
                    mx.addon.nativebridge.NativeBridge01.af(mx.addon.nativebridge.NativeBridge01.ae() - (this.noLag.u() ? 0.62F : 1.0F));
                }
                if (this.useTimer.u()) {
                    if (!Bh.player.onGround()) {
                        if (this.kW) {
                            this.kX = true;
                        }
                        if (mx.addon.nativebridge.NativeBridge01.ae() >= 0.0) {
                            this.kX = false;
                        }
                        this.kW = false;
                    } else {
                        this.kX = false;
                        mx.addon.nativebridge.NativeBridge01.af(-0.08);
                        this.kW = true;
                    }
                } else {
                    this.kX = false;
                }
            }
        }
    }

    @Override
    public String ak() {
        return ((FastFallMode) this.mode.al()).name();
    }

    private static native Object lt(char var0);
}
