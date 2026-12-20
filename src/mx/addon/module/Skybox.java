/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.f
 * [去混淆] 新类: mx.addon.module.Skybox
 * [去混淆] 真实模块名: Skybox
 * [去混淆] 角色: Render 分类模块类（真实模块名: Skybox）
 */
package mx.addon.module;

import mx.addon.module.Category;
import mx.addon.setting.EnumSetting;
import mx.addon.MxAddon;
import java.awt.Color;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Skybox extends mx.addon.module.Module {

    public final mx.addon.setting.ColorSetting sunsetSunColor;

    public final mx.addon.setting.ColorSetting sunsetBeamColor;

    public final mx.addon.setting.DoubleSetting cloudCoverage;

    public final mx.addon.setting.DoubleSetting nebulaDriftScale;

    public final mx.addon.setting.ColorSetting TG;

    public final mx.addon.setting.DoubleSetting sunElevation;

    public final mx.addon.setting.DoubleSetting cloudAltitude;

    public final mx.addon.setting.DoubleSetting beamStrength;

    public final mx.addon.setting.ColorSetting nebulaDriftColor;

    public final mx.addon.setting.ColorSetting TI;

    public final mx.addon.setting.DoubleSetting nebulaDriftOpacity;

    public final mx.addon.setting.DoubleSetting nebulaDriftSpeed;

    public final mx.addon.setting.DoubleSetting sunsetCloudCoverage;

    public final mx.addon.setting.ColorSetting TF;

    public final EnumSetting lt = this.bB(new EnumSetting((String) "Style", SkyboxStyle.el));

    public final mx.addon.setting.ColorSetting nebulaDriftBackground;

    public final mx.addon.setting.BooleanSetting nebulaDriftLockView;

    public final mx.addon.setting.ColorSetting sunsetNadirColor;

    public final mx.addon.setting.BooleanSetting TK;

    public final mx.addon.setting.ColorSetting TJ;

    public final mx.addon.setting.ColorSetting TE;

    private static SkyboxRenderer Ui;

    public final mx.addon.setting.ColorSetting sunsetZenithColor;

    public static Skybox TC;

    public final mx.addon.setting.ColorSetting TH;

    public final mx.addon.setting.DoubleSetting cloudThickness;

    public final mx.addon.setting.ColorSetting sunsetHorizonColor;

    private static SkyboxShaderRenderer Uh;

    public final mx.addon.setting.DoubleSetting sunAzimuth;

    public final mx.addon.setting.DoubleSetting sunsetCloudScale;

    private static SkyboxMeshBuilder Ug;

    public final mx.addon.setting.DoubleSetting cloudDensity;

    public final mx.addon.setting.ColorSetting TD = this.by(new mx.addon.setting.ColorSetting((String) "Horizon", new Color(196, 79, 186), () -> this.lt.aq(SkyboxStyle.el)));

    public final mx.addon.setting.BooleanSetting clouds;

    public static boolean $skidonion$1988390807;

    public Skybox() {
        super((String) "Skybox", (String) "Custom skybox", Category.Render);
        this.TE = this.by(new mx.addon.setting.ColorSetting((String) "Nebula1", new Color(196, 79, 186), () -> this.lt.aq(SkyboxStyle.el)));
        this.TF = this.by(new mx.addon.setting.ColorSetting((String) "Nebula2", new Color(196, 79, 186), () -> this.lt.aq(SkyboxStyle.el)));
        this.TG = this.by(new mx.addon.setting.ColorSetting((String) "UVStars1", new Color(196, 79, 186), () -> this.lt.aq(SkyboxStyle.el)));
        this.TH = this.by(new mx.addon.setting.ColorSetting((String) "UVStars2", new Color(255, 255, 255), () -> this.lt.aq(SkyboxStyle.el)));
        this.TI = this.by(new mx.addon.setting.ColorSetting((String) "Stars1", new Color(255, 255, 255), () -> this.lt.aq(SkyboxStyle.el)));
        this.TJ = this.by(new mx.addon.setting.ColorSetting((String) "Stars2", new Color(242, 163, 237), () -> this.lt.aq(SkyboxStyle.el)));
        this.TK = this.bA(new mx.addon.setting.BooleanSetting((String) "Stars", true, () -> this.lt.aq(SkyboxStyle.el)));
        this.clouds = this.bA(new mx.addon.setting.BooleanSetting((String) "Clouds", true, () -> this.lt.aq(SkyboxStyle.el)));
        this.cloudCoverage = this.bz(new mx.addon.setting.DoubleSetting((String) "CloudCoverage", 0.45F, 0.0, 1.0, 0.01F, () -> this.lt.aq(SkyboxStyle.el)));
        this.cloudDensity = this.bz(new mx.addon.setting.DoubleSetting((String) "CloudDensity", 1.0, 0.0, 2.0, 0.01F, () -> this.lt.aq(SkyboxStyle.el)));
        this.cloudAltitude = this.bz(new mx.addon.setting.DoubleSetting((String) "CloudAltitude", 100.0, 50.0, 200.0, 1.0, () -> this.lt.aq(SkyboxStyle.el)));
        this.cloudThickness = this.bz(new mx.addon.setting.DoubleSetting((String) "CloudThickness", 40.0, 10.0, 100.0, 1.0, () -> this.lt.aq(SkyboxStyle.el)));
        this.sunElevation = this.bz(new mx.addon.setting.DoubleSetting((String) "SunElevation", 0.2F, 0.0, 1.0, 0.01F, () -> this.lt.aq(SkyboxStyle.em)));
        this.sunAzimuth = this.bz(new mx.addon.setting.DoubleSetting((String) "SunAzimuth", 0.5, 0.0, 1.0, 0.01F, () -> this.lt.aq(SkyboxStyle.em)));
        this.beamStrength = this.bz(new mx.addon.setting.DoubleSetting((String) "BeamStrength", 0.15F, 0.0, 2.0, 0.01F, () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetCloudCoverage = this.bz(new mx.addon.setting.DoubleSetting((String) "SunsetCloudCoverage", 0.55F, 0.0, 1.0, 0.01F, () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetCloudScale = this.bz(new mx.addon.setting.DoubleSetting((String) "SunsetCloudScale", 0.6F, 0.1F, 3.0, 0.01F, () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetZenithColor = this.by(new mx.addon.setting.ColorSetting((String) "SunsetZenithColor", new Color(71, 41, 97), () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetHorizonColor = this.by(new mx.addon.setting.ColorSetting((String) "SunsetHorizonColor", new Color(255, 158, 64), () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetNadirColor = this.by(new mx.addon.setting.ColorSetting((String) "SunsetNadirColor", new Color(140, 64, 38), () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetSunColor = this.by(new mx.addon.setting.ColorSetting((String) "SunsetSunColor", new Color(255, 217, 128), () -> this.lt.aq(SkyboxStyle.em)));
        this.sunsetBeamColor = this.by(new mx.addon.setting.ColorSetting((String) "SunsetBeamColor", new Color(255, 217, 115), () -> this.lt.aq(SkyboxStyle.em)));
        this.nebulaDriftColor = this.by(new mx.addon.setting.ColorSetting((String) "NebulaDriftColor", new Color(255, 255, 255), () -> this.lt.aq(SkyboxStyle.en)));
        this.nebulaDriftBackground = this.by(new mx.addon.setting.ColorSetting((String) "NebulaDriftBackground", new Color(0, 0, 0), () -> this.lt.aq(SkyboxStyle.en)));
        this.nebulaDriftScale = this.bz(new mx.addon.setting.DoubleSetting((String) "NebulaDriftScale", 1.0, 0.1, 5.0, 0.05, () -> this.lt.aq(SkyboxStyle.en)));
        this.nebulaDriftSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "NebulaDriftSpeed", 4.0, 0.0, 20.0, 0.1, () -> this.lt.aq(SkyboxStyle.en)));
        this.nebulaDriftOpacity = this.bz(new mx.addon.setting.DoubleSetting((String) "NebulaDriftOpacity", 1.0, 0.0, 1.0, 0.01, () -> this.lt.aq(SkyboxStyle.en)));
        this.nebulaDriftLockView = this.bA(new mx.addon.setting.BooleanSetting((String) "NebulaDriftLockView", true, () -> this.lt.aq(SkyboxStyle.en)));
        this.aU((String) "自定义天空盒");
        TC = this;
    }

    static {
        NativeLoader.___(426, Skybox.class);
        NativeRegistration.___426_230(Skybox.class);
    }

    public void HO(Matrix4f positionMatrix, Matrix4f projectionMatrix, float tickDelta) {
        if (Bh.level != null) {
            if (this.lt.aq(SkyboxStyle.en)) {
                Color var10 = this.nebulaDriftColor.a();
                Color var11 = this.nebulaDriftBackground.a();
                MxAddon.t.pP(var10, var11, this.nebulaDriftScale.P(), this.nebulaDriftSpeed.P(), this.nebulaDriftOpacity.P(), this.nebulaDriftLockView.u());
            } else {
                PoseStack var4 = new PoseStack();
                var4.mulPose(positionMatrix);
                if (this.lt.aq(SkyboxStyle.em)) {
                    Color var5 = this.sunsetZenithColor.a();
                    Color var6 = this.sunsetHorizonColor.a();
                    Color var7 = this.sunsetNadirColor.a();
                    Color var8 = this.sunsetSunColor.a();
                    Color var9 = this.sunsetBeamColor.a();
                    Ui.a(this.sunElevation.P());
                    Ui.b(this.sunAzimuth.P());
                    Ui.c(this.beamStrength.P());
                    Ui.d(this.sunsetCloudCoverage.P());
                    Ui.e(this.sunsetCloudScale.P());
                    Ui.f(var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F);
                    Ui.g(var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F);
                    Ui.h(var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F);
                    Ui.i(var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F);
                    Ui.j(var9.getRed() / 255.0F, var9.getGreen() / 255.0F, var9.getBlue() / 255.0F);
                    Ui.p(var4, projectionMatrix);
                } else {
                    Ug.b(Bh.level, tickDelta, positionMatrix, projectionMatrix);
                    if (this.clouds.u() && Bh.gameRenderer.getMainCamera() != null) {
                        Uh.a(this.cloudCoverage.P());
                        Uh.b(this.cloudDensity.P());
                        Uh.c(this.cloudAltitude.P());
                        Uh.d(this.cloudThickness.P());
                        Uh.e(var4, projectionMatrix, Bh.gameRenderer.getMainCamera().getPosition());
                    }
                }
            }
        }
    }

    private static native Object HP(char var0);
}
