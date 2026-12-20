/*
 * [去混淆] 原类: a.a.a.b.a.a.g.Y
 * [去混淆] 新类: mx.addon.module.FastSwim
 * [去混淆] 真实模块名: FastSwim
 * [去混淆] 角色: Movement 分类模块类（真实模块名: FastSwim）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FastSwim extends mx.addon.module.Module {

    private mx.addon.event.PlayerMoveEvent Pk;

    public final mx.addon.setting.DoubleSetting Dz;

    private final mx.addon.setting.DoubleSetting downSpeed;

    public final mx.addon.setting.DoubleSetting ad = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 0.2, 0.0, 1.0, 0.01));

    private final mx.addon.setting.DoubleSetting upSpeed;

    public static FastSwim Pj;

    public static boolean $skidonion$417749085;

    static {
        NativeLoader.___(367, FastSwim.class);
        NativeRegistration.___367_00(FastSwim.class);
    }

    private native void wN(double f);

    private native void wP(double f);

    public FastSwim() {
        super((String) "FastSwim", mx.addon.module.Category.Movement);
        this.Dz = this.bz(new mx.addon.setting.DoubleSetting((String) "DownFactor", 0.0, 0.0, 1.0, 1.0E-6));
        this.downSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "DownSpeed", 0.2, 0.0, 1.0, 0.01));
        this.upSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "UpSpeed", 0.2, 0.0, 1.0, 0.01));
        this.aU((String) "快速游泳");
        Pj = this;
    }

    @EventSubscribe
    public void P(mx.addon.event.KeyboardInputEvent event) {
        if (Bh.player.isInLiquid()) {
            Bh.player.input.shiftKeyDown = false;
        }
    }

    @EventSubscribe
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!bG()) {
            if (Bh.player.isInLiquid()) {
                this.Pk = event;
                if (Bh.options.keyShift.isDown() && Bh.player.input.jumping) {
                    this.wP(0.0);
                } else if (Bh.options.keyShift.isDown()) {
                    this.wP(-this.downSpeed.O());
                } else if (Bh.player.input.jumping) {
                    this.wP(this.upSpeed.O());
                } else {
                    this.wP(-this.Dz.O());
                }
                double[] var2 = mx.addon.nativebridge.NativeBridge01.aa(this.ad.O());
                this.wN(var2[0]);
                this.wR(var2[1]);
            }
        }
    }

    private native void wR(double f);

    private static native Object a(char var0);
}
