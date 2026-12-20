/*
 * [去混淆] 原类: a.a.a.b.a.a.f.J
 * [去混淆] 新类: mx.addon.module.CameraClip
 * [去混淆] 真实模块名: CameraClip
 * [去混淆] 角色: Render 分类模块类（真实模块名: CameraClip）
 */
package mx.addon.module;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.CameraType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CameraClip extends mx.addon.module.Module {

    boolean Ru;

    private final mx.addon.setting.EnumSetting ease;

    final mx.addon.math.AnimationTimer Rs;

    public static CameraClip Rq;

    public final mx.addon.setting.DoubleSetting fB = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 4.0, 1.0, 20.0));

    public final mx.addon.setting.DoubleSetting animationTime = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimationTime", 200, 0, 1000));

    private final mx.addon.setting.BooleanSetting noFront;

    public static boolean $skidonion$487731053;

    @Override
    public void M(PoseStack matrixStack) {
        if (Bh.options.getCameraType() == CameraType.THIRD_PERSON_FRONT && this.noFront.u()) {
            Bh.options.setCameraType(CameraType.FIRST_PERSON);
        }
        this.Rs.d(this.animationTime.Q());
        if (Bh.options.getCameraType() == CameraType.FIRST_PERSON) {
            if (!this.Ru) {
                this.Ru = true;
                this.Rs.a();
            }
        } else if (this.Ru) {
            this.Ru = false;
            this.Rs.a();
        }
    }

    public CameraClip() {
        super((String) "CameraClip", mx.addon.module.Category.Render);
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));
        this.Rs = new mx.addon.math.AnimationTimer(300L);
        this.noFront = this.bA(new mx.addon.setting.BooleanSetting((String) "NoFront", false));
        this.Ru = false;
        this.aU((String) "摄像机穿墙");
        Rq = this;
    }

    static {
        NativeLoader.___(388, CameraClip.class);
        NativeRegistration.___388_20(CameraClip.class);
    }

    public double FQ() {
        double var1 = Bh.options.getCameraType() == CameraType.FIRST_PERSON ? 1.0 - this.Rs.g((mx.addon.math.EasingFunction) this.ease.al()) : this.Rs.g((mx.addon.math.EasingFunction) this.ease.al());
        return this.fB.O() * var1 - 1.0 + 1.0;
    }

    private static native Object FR(char var0);
}
