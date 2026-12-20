/*
 * [去混淆] 原类: a.a.a.b.a.a.c.h
 * [去混淆] 新类: mx.addon.module.Yaw
 * [去混淆] 真实模块名: Yaw
 * [去混淆] 角色: Player 分类模块类（真实模块名: Yaw）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Yaw extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting lock;

    private final mx.addon.setting.DoubleSetting yaw;

    private final mx.addon.setting.BooleanSetting pitchLock;

    public static Yaw oZ;

    private final mx.addon.setting.BooleanSetting yawLock = this.bA(new mx.addon.setting.BooleanSetting((String) "YawLock", true));

    private final mx.addon.setting.BooleanSetting smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", true));

    private final mx.addon.setting.DoubleSetting pitch;

    public static boolean $skidonion$1093743074;

    @EventSubscribe
    public void nl(mx.addon.event.ChangeLookDirectionEvent event) {
        if (this.lock.u()) {
            event.p();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.yawLock.u()) {
            Bh.player.setYRot(this.smart.u() ? Math.round((Bh.player.getYRot() + 1.0F) / 45.0F) * 45.0F : this.yaw.P());
        }
        if (this.pitchLock.u()) {
            Bh.player.setXRot(this.pitch.P());
        }
    }

    public Yaw() {
        super((String) "Yaw", mx.addon.module.Category.Player);
        this.yaw = this.bz(new mx.addon.setting.DoubleSetting((String) "Yaw", 0.0, -180.0, 180.0, 0.1, () -> !this.smart.u()));
        this.pitchLock = this.bA(new mx.addon.setting.BooleanSetting((String) "PitchLock", true));
        this.pitch = this.bz(new mx.addon.setting.DoubleSetting((String) "Pitch", 0.0, -90.0, 90.0, 0.1));
        this.lock = this.bA(new mx.addon.setting.BooleanSetting((String) "Lock", true));
        this.aU((String) "视角锁定");
        oZ = this;
    }

    static {
        NativeLoader.___(129, Yaw.class);
        NativeRegistration.___129_40(Yaw.class);
    }

    private static native Object nm(char var0);
}
