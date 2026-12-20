/*
 * [去混淆] 原类: a.a.a.b.a.a.f.t
 * [去混淆] 新类: mx.addon.module.Zoom
 * [去混淆] 真实模块名: Zoom
 * [去混淆] 角色: Render 分类模块类（真实模块名: Zoom）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Zoom extends mx.addon.module.Module {

    public double Cy;

    final mx.addon.setting.DoubleSetting dA;

    final mx.addon.math.EasingAnimator mG;

    public static Zoom Cv;

    public static boolean Cw;

    public final mx.addon.setting.EnumSetting wO = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));

    public final mx.addon.setting.DoubleSetting animTime;

    public static boolean $skidonion$1656616235;

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        }
    }

    static {
        NativeLoader.___(231, Zoom.class);
        NativeRegistration.___231_10(Zoom.class);
    }

    public Zoom() {
        super((String) "Zoom", mx.addon.module.Category.Render);
        this.dA = this.bz(new mx.addon.setting.DoubleSetting((String) "ZoomFov", 60.0, 0.0, 130.0, 1.0));
        this.mG = new mx.addon.math.EasingAnimator();
        this.animTime = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimTime", 300, 0, 1000));
        this.aU((String) "放大");
        Cv = this;
        MxAddon.e.d(new ZoomRenderListener(this));
    }

    public static native Object a(char var0);
}
