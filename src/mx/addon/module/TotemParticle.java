/*
 * [去混淆] 原类: a.a.a.b.a.a.f.z
 * [去混淆] 新类: mx.addon.module.TotemParticle
 * [去混淆] 真实模块名: TotemParticle
 * [去混淆] 角色: Render 分类模块类（真实模块名: TotemParticle）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.TotemParticleEvent;
import java.awt.Color;
import java.util.Random;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TotemParticle extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting color2;

    public final mx.addon.setting.DoubleSetting velocityY;

    final Random lp;

    public final mx.addon.setting.DoubleSetting velocityXz = this.bz(new mx.addon.setting.DoubleSetting((String) "VelocityXZ", 100.0, 0.0, 500.0, 1.0).X((String) "%"));

    private final mx.addon.setting.ColorSetting color;

    public static TotemParticle Lc;

    public static boolean $skidonion$831549681;

    @EventSubscribe
    public void Bi(TotemParticleEvent event) {
        event.p();
        event.al = event.al * (this.velocityXz.O() / 100.0);
        event.aj = event.aj * (this.velocityXz.O() / 100.0);
        event.ak = event.ak * (this.velocityY.O() / 100.0);
        event.am = mx.addon.render.ColorGradientUtils.a(this.color.a(), this.color2.a(), this.lp.nextDouble());
    }

    static {
        NativeLoader.___(319, TotemParticle.class);
        NativeRegistration.___319_10(TotemParticle.class);
    }

    public TotemParticle() {
        super((String) "TotemParticle", mx.addon.module.Category.Render);
        this.velocityY = this.bz(new mx.addon.setting.DoubleSetting((String) "VelocityY", 100.0, 0.0, 500.0, 1.0).X((String) "%"));
        this.lp = new Random();
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 255)));
        this.color2 = this.by(new mx.addon.setting.ColorSetting((String) "Color2", new Color(0, 0, 0, 255)));
        this.aU((String) "自定义图腾粒子");
        Lc = this;
    }

    private static native Object Bj(char var0);
}
