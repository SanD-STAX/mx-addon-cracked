/*
 * [去混淆] 原类: a.a.a.b.a.a.g.a
 * [去混淆] 新类: mx.addon.module.Strafe
 * [去混淆] 真实模块名: Strafe
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Strafe）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Strafe extends mx.addon.module.Module {

    @NotNull
    public static Vec3 ab;

    private final mx.addon.setting.DoubleSetting sneakMoveSpeed;

    private final mx.addon.setting.BooleanSetting airStop;

    private final mx.addon.setting.DoubleSetting baseMoveSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "BaseMoveSpeed", 0.2873, 0.0, 1.0, 1.0E-4)).Z((String) "移动基速");

    private final mx.addon.setting.BooleanSetting slowCheck;

    public static Strafe W;

    public static boolean $skidonion$1465502866;

    @EventSubscribe
    public void H(mx.addon.event.PlayerMoveEvent event) {
        if (!mx.addon.compat.BaritoneBridge.mF()) {
            if (!Fly.JS.bb() && !HoleSnap.rm.bb() && !Speed.gP.bb() && (!LongJump.jk.bb() || LongJump.jk.mode.al() == LongJumpMode.hv || LongJump.jk.mode.al() == LongJumpMode.hw) && !Bh.player.isFallFlying() && !mx.addon.nativebridge.NativeBridge02.zn() && !Bh.player.isInLava() && !Bh.player.isInWater() && !Bh.player.getAbilities().flying) {
                if (!mx.addon.nativebridge.NativeBridge01.V()) {
                    if (this.airStop.u()) {
                        mx.addon.nativebridge.NativeBridge01.ad(ab.x());
                        mx.addon.nativebridge.NativeBridge01.ah(ab.z());
                    }
                } else {
                    double[] var2 = mx.addon.nativebridge.NativeBridge01.aa(this.I());
                    event.N(var2[0] + ab.x());
                    event.P(var2[1] + ab.z());
                }
            }
        }
    }

    public native double I();

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (event.s() && Bh.player != null && Bh.player.getDeltaMovement().length() < 0.1) {
            ab = Vec3.ZERO;
        }
    }

    public Strafe() {
        super((String) "Strafe", (String) "Modifies sprinting", mx.addon.module.Category.Movement);
        this.sneakMoveSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SneakMoveSpeed", 0.20110999999999998, 0.0, 1.0, 1.0E-4)).Z((String) "潜行速度");
        this.airStop = this.bA(new mx.addon.setting.BooleanSetting((String) "AirStop", true));
        this.slowCheck = this.bA(new mx.addon.setting.BooleanSetting((String) "SlowCheck", true));
        this.aU((String) "灵活移动");
        W = this;
    }

    static {
        NativeLoader.___(14, Strafe.class);
        NativeRegistration.___14_40(Strafe.class);
    }

    private static native Object J(char var0);
}
