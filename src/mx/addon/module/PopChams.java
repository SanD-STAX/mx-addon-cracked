/*
 * [去混淆] 原类: a.a.a.b.a.a.f.q
 * [去混淆] 新类: mx.addon.module.PopChams
 * [去混淆] 真实模块名: PopChams
 * [去混淆] 角色: Render 分类模块类（真实模块名: PopChams）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PopChams extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting yOffset;

    public final mx.addon.setting.BooleanSetting forceSneak;

    public final mx.addon.setting.DoubleSetting fadeTime;

    final CopyOnWriteArrayList yB;

    public final mx.addon.setting.DoubleSetting yaw;

    public static PopChams yA;

    public final mx.addon.setting.DoubleSetting scale;

    public final mx.addon.setting.ColorSetting line;

    public final mx.addon.setting.EnumSetting wO = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));

    public final mx.addon.setting.BooleanSetting alpha;

    public final mx.addon.setting.BooleanSetting noLimb;

    public final mx.addon.setting.ColorSetting fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100)).f(true));

    public final mx.addon.setting.BooleanSetting noSelf;

    public static boolean $skidonion$736322761;

    @EventSubscribe
    public void iw(mx.addon.event.PlayerKillEvent event) {
        if (!this.noSelf.u() || !event.b().equals(Bh.player)) {
            this.yB.add(new PopChamsAnimator(this, new mx.addon.world.PlayerUtils01(event.b())));
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        RenderSystem.depthMask(false);
        this.yB.removeIf(person -> ((mx.addon.module.PopChamsAnimator) person).a(matrixStack));
        RenderSystem.depthMask(true);
    }

    public PopChams() {
        super((String) "PopChams", mx.addon.module.Category.Render);
        this.line = this.by(new mx.addon.setting.ColorSetting((String) "Line", new Color(255, 255, 255, 100)).f(true));
        this.yB = new CopyOnWriteArrayList();
        this.alpha = this.bA(new mx.addon.setting.BooleanSetting((String) "Alpha", true));
        this.forceSneak = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceSneak", false));
        this.noSelf = this.bA(new mx.addon.setting.BooleanSetting((String) "NoSelf", true));
        this.noLimb = this.bA(new mx.addon.setting.BooleanSetting((String) "NoLimb", true));
        this.fadeTime = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeTime", 300, 0, 1000));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.0, -10.0, 10.0, 0.01));
        this.scale = this.bz(new mx.addon.setting.DoubleSetting((String) "Scale", 1.0, 0.0, 2.0, 0.01));
        this.yaw = this.bz(new mx.addon.setting.DoubleSetting((String) "Yaw", 0.0, 0.0, 720.0, 0.01));
        this.aU((String) "爆图腾上色");
        yA = this;
    }

    static {
        NativeLoader.___(188, PopChams.class);
        NativeRegistration.___188_40(PopChams.class);
    }

    public static native Object sn(char var0);
}
