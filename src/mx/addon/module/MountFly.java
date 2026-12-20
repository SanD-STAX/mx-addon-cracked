/*
 * [去混淆] 原类: a.a.a.b.a.a.g.K
 * [去混淆] 新类: mx.addon.module.MountFly
 * [去混淆] 真实模块名: MountFly
 * [去混淆] 角色: Movement 分类模块类（真实模块名: MountFly）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MountFly extends mx.addon.module.Module {

    private boolean Gj;

    private final mx.addon.setting.DoubleSetting ad;

    private final mx.addon.setting.DoubleSetting rA;

    private final mx.addon.setting.BooleanSetting Gh = this.bA(new mx.addon.setting.BooleanSetting((String) "绕过鞍", true));

    private Entity Gi;

    public static MountFly Gg;

    public static boolean $skidonion$1510175687;

    private native void xU();

    static {
        NativeLoader.___(251, MountFly.class);
        NativeRegistration.___251_10(MountFly.class);
    }

    private native void xT(Entity vehicle);

    public MountFly() {
        super((String) "MountFly", mx.addon.module.Category.Movement);
        this.ad = this.bz(new mx.addon.setting.DoubleSetting((String) "水平速度", 1.0, 0.1, 5.0, 0.1));
        this.rA = this.bz(new mx.addon.setting.DoubleSetting((String) "垂直速度", 0.5, 0.1, 3.0, 0.1));
        this.aU((String) "坐骑飞行");
        Gg = this;
    }

    @EventSubscribe(c = -100)
    public void P(mx.addon.event.KeyboardInputEvent event) {
        if (!bG() && Bh.player.isPassenger()) {
            Bh.player.input.shiftKeyDown = false;
        }
    }

    public native boolean xR();

    @Override
    public void z() {
        this.xU();
    }

    @Override
    public void bt() {
        this.xU();
    }

    @EventSubscribe(c = -100)
    public void xS(mx.addon.event.MinecraftTickEvent event) {
        if (event.s() && !bG() && this.Gi != null && Bh.player.isPassenger()) {
            Entity var2 = Bh.player.getRootVehicle();
            if (var2 == this.Gi && var2 != Bh.player && Bh.getConnection() != null) {
                Bh.getConnection().send(new ServerboundMoveVehiclePacket(var2));
            }
        }
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG() && Bh.player.isPassenger()) {
            Entity var2 = Bh.player.getRootVehicle();
            if (var2 == Bh.player) {
                this.xU();
            } else {
                this.xT(var2);
                var2.setNoGravity(true);
                var2.setYRot(Bh.player.getYRot());
                double[] var3 = mx.addon.nativebridge.NativeBridge01.aa(this.ad.P());
                double var4 = 0.0;
                if (Bh.options.keyJump.isDown()) {
                    var4 = this.rA.O();
                } else if (Bh.options.keyShift.isDown()) {
                    var4 = -this.rA.O();
                }
                var2.setDeltaMovement(var3[0], var4, var3[1]);
            }
        } else {
            this.xU();
        }
    }

    private static native Object xV(char var0);
}
