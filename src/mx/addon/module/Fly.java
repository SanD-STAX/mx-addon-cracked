/*
 * [去混淆] 原类: a.a.a.b.a.a.g.Q
 * [去混淆] 新类: mx.addon.module.Fly
 * [去混淆] 真实模块名: Fly
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Fly）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Fly extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer JY;

    private final mx.addon.setting.BooleanSetting antiKick;

    private final mx.addon.setting.BooleanSetting up;

    private final mx.addon.math.CooldownTimer JX;

    public static Fly JS;

    private final mx.addon.setting.DoubleSetting speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 2.5, 0.1, 10.0));

    private final mx.addon.setting.DoubleSetting verticalSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "VerticalSpeed", 1.0, 0.1, 5.0));

    private final mx.addon.setting.BooleanSetting allowSneak;

    public static boolean $skidonion$768487820;

    static {
        NativeLoader.___(300, Fly.class);
        NativeRegistration.___300_00(Fly.class);
    }

    @Override
    public void v() {
        if (!bG()) {
            this.JX.a();
            this.JY.a();
        }
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (this.JX.h(3900L) && this.antiKick.u() && !Bh.player.onGround()) {
            mx.addon.nativebridge.NativeBridge01.af(-0.04);
            this.JX.a();
        } else if (this.JY.h(4000L) && this.antiKick.u() && !Bh.player.onGround() && this.up.u()) {
            mx.addon.nativebridge.NativeBridge01.af(0.04);
            this.JY.a();
        } else {
            mx.addon.nativebridge.NativeBridge01.af(0.0);
            if (Bh.options.keyJump.isDown()) {
                mx.addon.nativebridge.NativeBridge01.af(this.verticalSpeed.O());
            } else if (Bh.options.keyShift.isDown()) {
                mx.addon.nativebridge.NativeBridge01.af(-this.verticalSpeed.O());
            }
        }
        double[] var2 = mx.addon.nativebridge.NativeBridge01.aa(this.speed.P());
        mx.addon.nativebridge.NativeBridge01.ad(var2[0]);
        mx.addon.nativebridge.NativeBridge01.ah(var2[1]);
    }

    @Override
    public void bs() {
        this.JX.a();
        this.JY.a();
    }

    @EventSubscribe(c = -100)
    public native void ua(mx.addon.event.KeyboardInputEvent event);

    public Fly() {
        super((String) "Fly", mx.addon.module.Category.Movement);
        this.antiKick = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiKick", true).B());
        this.up = this.bA(new mx.addon.setting.BooleanSetting((String) "Up", true, this.antiKick::y));
        this.allowSneak = this.bA(new mx.addon.setting.BooleanSetting((String) "AllowSneak", false));
        this.JX = new mx.addon.math.CooldownTimer();
        this.JY = new mx.addon.math.CooldownTimer();
        this.aU((String) "飞行");
        JS = this;
    }

    private static native Object a(char var0);
}
