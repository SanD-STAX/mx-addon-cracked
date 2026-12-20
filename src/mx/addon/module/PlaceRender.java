/*
 * [去混淆] 原类: a.a.a.b.a.a.f.S
 * [去混淆] 新类: mx.addon.module.PlaceRender
 * [去混淆] 真实模块名: PlaceRender
 * [去混淆] 角色: Render 分类模块类（真实模块名: PlaceRender）
 */
package mx.addon.module;

import java.awt.Color;
import java.util.HashMap;
import net.minecraft.core.BlockPos;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PlaceRender extends mx.addon.module.Module {

    public final mx.addon.setting.ColorSetting fill;

    public final mx.addon.setting.EnumSetting mode;

    public final mx.addon.setting.BooleanSetting noFail;

    public final mx.addon.setting.ColorSetting tryPlaceFill;

    public final mx.addon.setting.EnumSetting ease;

    public final mx.addon.setting.ColorSetting tryPlaceBox;

    public final mx.addon.setting.DoubleSetting zn;

    public static HashMap WZ;

    public static PlaceRender Xa;

    public final mx.addon.setting.ColorSetting box;

    public final mx.addon.setting.DoubleSetting yG = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeTime", 500, 0, 3000));

    public static boolean $skidonion$160915749;

    static {
        NativeLoader.___(470, PlaceRender.class);
        NativeRegistration.___470_00(PlaceRender.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        WZ.values().removeIf(v -> ((mx.addon.module.PlaceRenderEntry) v).a(matrixStack));
    }

    public void Ks(BlockPos pos) {
        WZ.put(pos, new PlaceRenderEntry(this, pos));
    }

    @Override
    public void z() {
        WZ.clear();
    }

    public PlaceRender() {
        super((String) "PlaceRender", mx.addon.module.Category.Render);
        this.zn = this.bz(new mx.addon.setting.DoubleSetting((String) "TimeOut", 500, 0, 3000));
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 255)).f(true));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100)).f(true));
        this.tryPlaceBox = this.by(new mx.addon.setting.ColorSetting((String) "TryPlaceBox", new Color(178, 178, 178, 255)).f(true));
        this.tryPlaceFill = this.by(new mx.addon.setting.ColorSetting((String) "TryPlaceFill", new Color(255, 119, 119, 157)).f(true));
        this.noFail = this.bA(new mx.addon.setting.BooleanSetting((String) "NoFail", false));
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));
        this.mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", PlaceRenderMode.ll));
        this.aU((String) "放置显示");
        this.bk();
        Xa = this;
    }

    public static native Object Ku(char var0);
}
