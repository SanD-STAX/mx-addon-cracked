/*
 * [去混淆] 原类: a.a.a.b.a.a.f.k
 * [去混淆] 新类: mx.addon.module.MotionCamera
 * [去混淆] 真实模块名: MotionCamera
 * [去混淆] 角色: Render 分类模块类（真实模块名: MotionCamera）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MotionCamera extends mx.addon.module.Module {

    private double ao;

    private double ap;

    private double an;

    public static MotionCamera pn;

    private double am;

    public final mx.addon.setting.BooleanSetting po = this.bA(new mx.addon.setting.BooleanSetting((String) "NoFirstPerson", true));

    public final mx.addon.setting.DoubleSetting pp = this.bz(new mx.addon.setting.DoubleSetting((String) "FirstPersonSpeed", 0.6, 0.0, 1.0, 0.01));

    public final mx.addon.setting.DoubleSetting ad = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 0.3, 0.0, 1.0, 0.01));

    private double al;

    private double ak;

    public static boolean $skidonion$155076563;

    static {
        NativeLoader.___(133, MotionCamera.class);
        NativeRegistration.___133_00(MotionCamera.class);
    }

    @EventSubscribe
    public void nE(mx.addon.event.MinecraftTickEvent event) {
        if (!event.t() && !bG()) {
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
            double var2 = Bh.options.getCameraType().isFirstPerson() ? this.pp.O() : this.ad.O();
            this.ak = mx.addon.math.InterpolationUtils.uW(this.ak, Bh.player.getX(), var2);
            this.al = mx.addon.math.InterpolationUtils.uW(this.al, Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose()), var2);
            this.am = mx.addon.math.InterpolationUtils.uW(this.am, Bh.player.getZ(), var2);
        }
    }

    public double S() {
        return mx.addon.math.GeometryUtils.h(this.an, this.ak, Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }

    public double U() {
        return mx.addon.math.GeometryUtils.h(this.ap, this.am, Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }

    public MotionCamera() {
        super((String) "MotionCamera", mx.addon.module.Category.Render);
        pn = this;
        this.aU((String) "运动相机");
    }

    public boolean nD() {
        return this.bb() && (!this.po.u() || !Bh.options.getCameraType().isFirstPerson());
    }

    @Override
    public void v() {
        if (!bG()) {
            this.ak = Bh.player.getX();
            this.al = Bh.player.getY() + Bh.player.getEyeHeight(Bh.player.getPose());
            this.am = Bh.player.getZ();
            this.an = this.ak;
            this.ao = this.al;
            this.ap = this.am;
        }
    }

    public double T() {
        return mx.addon.math.GeometryUtils.h(this.ao, this.al, Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }

    private static native Object nF(char var0);
}
