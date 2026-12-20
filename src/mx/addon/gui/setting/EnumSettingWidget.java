/*
 * [去混淆] 原类: a.a.a.b.c.b.a.k
 * [去混淆] 新类: mx.addon.gui.setting.EnumSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import mx.addon.module.ExpandIcon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.math.Axis;

public class EnumSettingWidget extends SettingBaseWidget {

    public double Xm;

    public boolean Xl;

    private final EasingAnimator qu;

    private final EasingAnimator Xn;

    public final EasingAnimator mG;

    private final HashMap Xo;

    private boolean yY;

    private List yH = new ArrayList();

    private final mx.addon.module.Module Xk;

    static Object Xp;

    private void KC() {
        mx.addon.module.ClickGui var1 = mx.addon.module.ClickGui.lH();
        if (var1 != null) {
            this.yW = var1.me();
        }
    }

    private boolean KL(mx.addon.setting.BooleanSetting parent, mx.addon.setting.Setting setting) {
        boolean var3 = parent.y();
        parent.z(true);
        boolean var4 = setting.F();
        parent.z(var3);
        return !var4;
    }

    private boolean KK(mx.addon.setting.BooleanSetting parent, mx.addon.setting.Setting setting) {
        boolean var3 = parent.y();
        parent.z(true);
        boolean var4 = setting.F();
        parent.z(false);
        boolean var5 = setting.F();
        parent.z(var3);
        return !var4 || var5;
    }

    private double KJ(mx.addon.setting.BooleanSetting parent) {
        EasingAnimator var2 = (EasingAnimator) this.Xo.get(parent);
        if (var2 == null) {
            var2 = new EasingAnimator();
            this.Xo.put(parent, var2);
        }
        return var2.a(parent.y() ? 1.0 : 0.0, 200L, EasingFunction.CubicInOut);
    }

    @Override
    public boolean sJ(int mouseX, int mouseY) {
        this.KC();
        return super.sJ(mouseX, mouseY);
    }

    public mx.addon.module.Module KN() {
        return this.Xk;
    }

    @Override
    public int lj() {
        this.KC();
        if (this.Xl) {
            int var1 = super.lj();
            for (mx.addon.gui.setting.SettingSection var3 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                if (!var3.sB()) {
                    var1 += var3.lj() + 1;
                }
            }
            return var1 + 2;
        } else {
            return super.lj();
        }
    }

    public void KB() {
        ArrayList var1 = new ArrayList();
        for (mx.addon.setting.Setting var3 : (java.lang.Iterable<mx.addon.setting.Setting>) (this.Xk.bF())) {
            if (var3 instanceof mx.addon.setting.ActionSetting) {
                var1.add(new ExpandableSettingWidget((mx.addon.setting.ActionSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.BooleanSetting) {
                var1.add(new SliderSettingWidget((mx.addon.setting.BooleanSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.KeybindSetting) {
                var1.add(new KeybindSettingWidget((mx.addon.setting.KeybindSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.StringSetting) {
                var1.add(new TextSettingWidget((mx.addon.setting.StringSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.DoubleSetting) {
                var1.add(new NumberSettingWidget((mx.addon.setting.DoubleSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.EnumSetting) {
                var1.add(new PageSettingWidget((mx.addon.setting.EnumSetting) var3));
            }
            if (var3 instanceof mx.addon.setting.ColorSetting) {
                var1.add(new ColorSettingWidget((mx.addon.setting.ColorSetting) var3));
            }
        }
        this.yH = var1;
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        this.KC();
        if (!this.yY) {
            boolean var5 = this.sJ(mouseX, mouseY);
            boolean var6 = this.cg();
            double var7 = this.Xn.a(var5 ? 1.0 : 0.0, 100L, EasingFunction.CubicInOut);
            double var9 = this.qu.a(var6 ? 1.0 : 0.0, 160L, EasingFunction.CubicInOut);
            double var11 = this.sq();
            Color var13 = mx.addon.module.ClickGui.lH().mw.a();
            Color var14 = mx.addon.module.ClickGui.lH().mv.a();
            Color var15 = new Color(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
            int var16 = mx.addon.module.ClickGui.lH().ml();
            int var17 = mx.addon.module.ClickGui.lH().mm();
            int var18 = Math.max(0, Math.min(255, (int) Math.round(var16 + (var17 - var16) * var7)));
            Color var19 = new Color(var14.getRed(), var14.getGreen(), var14.getBlue(), var17);
            Color var20 = ColorGradientUtils.a(var15, var19, var7);
            float var21 = this.yW - 0.5F;
            float var22 = Math.min(10.0F, Math.min((float) this.yV, var21) / 2.0F);
            boolean var23 = mx.addon.module.ClickGui.lH().mi();
            boolean var24 = mx.addon.module.ClickGui.lH().mc();
            if (var24) {
                this.yQ(context, this.yV, var21, (float) var7, (float) var9);
                if (var9 > 0.001) {
                    mx.addon.render.RenderUtils.dZ(context.pose(), this.U + 2.0F, this.V + var21 * 0.25F, 2.0F, var21 * 0.5F, 1.0F, sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.k, (int) (190.0 * var9))));
                }
                float var25 = this.uA(this.V, var21);
                String var26 = var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340) ? "Reset Default" : this.Xk.aX();
                this.yS(var26, this.U + 7.0F, var25, this.yV - (mx.addon.module.ClickGui.lH().mj.f ? 23.0F : 13.0F), ColorGradientUtils.a(mx.addon.render.ColorMultiplier.i, mx.addon.render.ColorMultiplier.h, var9));
                if (mx.addon.module.ClickGui.lH().mj.f) {
                    Color var27 = ColorGradientUtils.a(mx.addon.render.ColorMultiplier.i, mx.addon.render.ColorMultiplier.k, var7);
                    switch((ExpandIcon) mx.addon.module.ClickGui.lH().mk.al()) {
                        case fM:
                            this.sM(this.Xl ? "−" : "+", this.U + this.yV - 11.0F, var25, sL(var27));
                            break;
                        case fN:
                            this.sM(this.Xl ? "v" : ">", this.U + this.yV - 11.0F, var25, sL(var27));
                            break;
                        case fO:
                            float var28 = mx.addon.manager.FontManager.c.Y("d");
                            float var29 = mx.addon.manager.FontManager.c.Z("d");
                            Color var30 = sL(var27);
                            if (var30.getAlpha() >= 4) {
                                mx.addon.manager.FontManager.c.P(context.pose(), "d", this.U + this.yV - 10.0F - var28 / 2.0F, this.V + (var21 - var29) / 2.0F, var30.getRGB());
                            }
                    }
                }
            } else if (var23) {
                float var82 = mx.addon.module.ClickGui.lH().mk();
                context.pose().pushPose();
                float var86 = (float) (var7 * 1.5);
                context.pose().translate(0.0F, -var86, 0.0F);
                mx.addon.render.RenderUtils.dI(context.pose(), this.U, this.V, this.yV, var21, new Color(8, 20, 30, Math.round(110.0F * var82)));
                int var88 = (int) (this.yV * var9);
                if (var88 > 0) {
                    mx.addon.render.RenderUtils.dI(context.pose(), this.U, this.V, var88, var21, new Color(0, 229, 255, Math.round(40.0F * var82)));
                }
                mx.addon.render.RenderUtils.eA(context.pose(), this.U, this.V, 2.0F, var21, new Color(0, 229, 255, Math.round(255.0F * var82)), new Color(255, 255, 255, Math.round(80.0F * var82)));
                if (var9 >= 0.5) {
                    mx.addon.render.RenderUtils.dN(context.pose(), this.U, this.V, this.yV, var21, new Color(0, 229, 255, Math.round(60.0F * var82)).getRGB());
                }
                if (var9 > 0.01F && var9 < 0.99F) {
                    float var91 = this.U + this.yV * (float) var9;
                    mx.addon.render.RenderUtils.dF(context.pose(), var91, this.V, var91, this.V + var21, new Color(255, 255, 255, Math.round(120.0F * var82)).getRGB());
                }
                float var92 = this.uA(this.V, this.yW - 0.5F);
                if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                    this.sN("Reset Default", this.U + 2.3F, var92, Ir);
                } else {
                    this.sN(this.Xk.aX(), this.U + 2.3F, var92, this.cg() ? Ir : Iq);
                }
                if (mx.addon.module.ClickGui.lH().mj.f) {
                    if (!this.Xl && !(this.Xm > 0.0)) {
                        boolean var129 = false;
                    } else {
                        boolean var10000 = true;
                    }
                    int var97 = mx.addon.module.ClickGui.lH().mj.a().getRGB();
                    switch((ExpandIcon) mx.addon.module.ClickGui.lH().mk.al()) {
                        case fM:
                            this.sN(this.Xl ? "-" : "+", this.U + this.yV - 8.0F, var92, var97);
                            break;
                        case fN:
                            this.sN(this.Xl ? "v" : ">", this.U + this.yV - 8.0F, var92, var97);
                            break;
                        case fO:
                            float var31 = mx.addon.manager.FontManager.c.Y("d");
                            float var32 = mx.addon.manager.FontManager.c.Z("d");
                            float var33 = this.U + this.yV - var22;
                            float var34 = this.V + var21 / 2.0F;
                            float var35 = var33 - var31 / 2.0F;
                            float var36 = var34 - var32 / 2.0F;
                            int var37 = this.KF();
                            float var38 = var37 <= 0 ? 0.0F : (float) Math.min(1.0, Math.max(0.0, this.Xm / var37));
                            if (var38 > 0.001F) {
                                float var39 = (float) (System.currentTimeMillis() % 2000L) / 2000.0F * 360.0F * var38;
                                context.pose().pushPose();
                                context.pose().translate(var33, var34, 0.0F);
                                context.pose().mulPose(Axis.ZP.rotationDegrees(var39));
                                mx.addon.manager.FontManager.c.P(context.pose(), "d", -var31 / 2.0F, -var32 / 2.0F, var97);
                                context.pose().popPose();
                            } else {
                                mx.addon.manager.FontManager.c.P(context.pose(), "d", var35, var36, var97);
                            }
                    }
                }
                if (var9 >= 0.5) {
                    float var94 = this.U + (float) (System.currentTimeMillis() % 600L) / 600.0F * this.yV;
                    mx.addon.render.RenderUtils.dF(context.pose(), var94, this.V + var21, var94 + 8.0F, this.V + var21, new Color(255, 255, 255, Math.round(140.0F * var82)).getRGB());
                }
                context.pose().popPose();
            } else if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                if (var9 >= 0.999) {
                    mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, this.yV, var21, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var18);
                } else {
                    mx.addon.render.RenderUtils.dI(context.pose(), this.U, this.V, this.yV, var21, var20);
                    int var83 = (int) Math.round(var18 * var9);
                    if (var83 > 0) {
                        mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, this.yV, var21, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var83);
                    }
                }
            } else {
                Color var84 = mx.addon.module.ClickGui.lH().lX(var11);
                Color var87 = new Color(var84.getRed(), var84.getGreen(), var84.getBlue(), var18);
                Color var89 = ColorGradientUtils.a(var20, var87, var9);
                mx.addon.render.RenderUtils.dI(context.pose(), this.U, this.V, this.yV, var21, var89);
            }
            if (!var23 && !var24) {
                float var85 = this.uA(this.V, this.yW - 0.5F);
                if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                    this.sN("Reset Default", this.U + 2.3F, var85, Ir);
                } else {
                    this.sN(this.Xk.aX(), this.U + 2.3F, var85, this.cg() ? Ir : Iq);
                }
                if (mx.addon.module.ClickGui.lH().mj.f) {
                    if (!this.Xl && !(this.Xm > 0.0)) {
                        boolean var131 = false;
                    } else {
                        boolean var130 = true;
                    }
                    switch((ExpandIcon) mx.addon.module.ClickGui.lH().mk.al()) {
                        case fM:
                            this.sN(this.Xl ? "-" : "+", this.U + this.yV - 8.0F, var85, mx.addon.module.ClickGui.lH().mj.a().getRGB());
                            break;
                        case fN:
                            this.sN(this.Xl ? "v" : ">", this.U + this.yV - 8.0F, var85, mx.addon.module.ClickGui.lH().mj.a().getRGB());
                            break;
                        case fO:
                            int var90 = mx.addon.module.ClickGui.lH().mj.a().getRGB();
                            float var93 = mx.addon.manager.FontManager.c.Y("d");
                            float var95 = mx.addon.manager.FontManager.c.Z("d");
                            float var98 = this.U + this.yV - var22;
                            float var101 = this.V + var21 / 2.0F;
                            float var106 = var98 - var93 / 2.0F;
                            float var109 = var101 - var95 / 2.0F;
                            int var112 = this.KF();
                            float var114 = var112 <= 0 ? 0.0F : (float) Math.min(1.0, Math.max(0.0, this.Xm / var112));
                            if (var114 > 0.001F) {
                                float var116 = (float) (System.currentTimeMillis() % 2000L) / 2000.0F * 360.0F * var114;
                                context.pose().pushPose();
                                context.pose().translate(var98, var101, 0.0F);
                                context.pose().mulPose(Axis.ZP.rotationDegrees(var116));
                                mx.addon.manager.FontManager.c.P(context.pose(), "d", -var93 / 2.0F, -var95 / 2.0F, var90);
                                context.pose().popPose();
                            } else {
                                mx.addon.manager.FontManager.c.P(context.pose(), "d", var106, var109, var90);
                            }
                    }
                }
            }
            if (this.Xl || this.Xm > 0.0) {
                double var40 = this.KE();
                double var42 = Math.max(0.0, Math.min(this.Xm, var40));
                float var96 = var40 <= 0.0 ? 0.0F : (float) (var42 / var40);
                if (this.Xl && var96 < 0.9F) {
                    for (mx.addon.gui.setting.SettingSection var102 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                        if (var102 instanceof NumberSettingWidget) {
                            ((NumberSettingWidget) var102).Cg();
                        }
                    }
                }
                float var100 = (1.0F - var96) * 6.0F;
                if (!var24 && mx.addon.module.ClickGui.lH().mi.u() && var42 > 0.01) {
                    float var103 = this.V + this.yW - 0.5F;
                    float var107 = (float) (this.V + this.yW + var42 - 0.5);
                    float var110 = (float) (this.V + this.yW + var42 - 0.7F);
                    double var44 = 0.25;
                    float var117 = this.U + 0.6F;
                    float var118 = this.U + this.yV - 0.6F;
                    int var119 = Math.min(160, mx.addon.module.ClickGui.lH().mn());
                    if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                        float var122 = 1.0F;
                        mx.addon.render.RenderUtils.dL(context.pose(), var117, var103, var122, var107 - var103, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var119);
                        mx.addon.render.RenderUtils.dL(context.pose(), var118 - var122, var103, var122, var107 - var103, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var119);
                    } else {
                        float var123 = 2.0F;
                        for (float var46 = var103; var46 < var107; var46 += var123) {
                            float var47 = Math.min(var46 + var123, var107);
                            int var48 = ColorGradientUtils.e(mx.addon.module.ClickGui.lH().lV(var46 * var44).getRGB(), var119);
                            mx.addon.render.RenderUtils.dF(context.pose(), var117, var47, var117, var46, var48);
                            mx.addon.render.RenderUtils.dF(context.pose(), var118, var47, var118, var46, var48);
                        }
                    }
                    int var124 = ColorGradientUtils.e(mx.addon.module.ClickGui.lH().lV(var107 * var44).getRGB(), var119);
                    mx.addon.render.RenderUtils.dF(context.pose(), var117, var107, var118, var110, var124);
                }
                float var104 = this.yW + 2;
                List var108 = this.Xk.bF();
                int var111 = 0;
                while (var111 < this.yH.size() && var111 < var108.size()) {
                    mx.addon.setting.Setting var113 = (mx.addon.setting.Setting) var108.get(var111);
                    mx.addon.gui.setting.SettingSection var115 = (mx.addon.gui.setting.SettingSection) this.yH.get(var111);
                    var115.sA(this.yW);
                    double var49 = var115.uy();
                    if (var49 <= 0.01 && var115.sB()) {
                        var111++;
                    } else {
                        var115.uu(this.U + 1.0F, this.V + var104 + var100);
                        var115.sz(this.yV - 9);
                        if (var113 instanceof mx.addon.setting.BooleanSetting var120 && var120.A()) {
                            var115.cd(context, mouseX, mouseY, partialTicks);
                            var104 += (float) (var49 + 2.0);
                            double var51 = this.KJ(var120);
                            int var128 = var111 + 1;
                            while (var128 < var108.size() && !this.KK(var120, (mx.addon.setting.Setting) var108.get(var128))) {
                                var128++;
                            }
                            double var53 = 0.0;
                            for (int var55 = var111 + 1; var55 < var128 && var55 < this.yH.size(); var55++) {
                                if (!this.KL(var120, (mx.addon.setting.Setting) var108.get(var55))) {
                                    mx.addon.gui.setting.SettingSection var56 = (mx.addon.gui.setting.SettingSection) this.yH.get(var55);
                                    var56.sA(this.yW);
                                    double var57 = var56.uy();
                                    if (!(var57 <= 0.01) || !var56.sB()) {
                                        var53 += var57 + 2.0;
                                    }
                                }
                            }
                            double var59 = var53 * var51;
                            if (var59 > 0.01) {
                                float var61 = (1.0F - (float) var51) * 6.0F;
                                float var62 = this.V + var104 + var100 + var61;
                                float var63 = this.U + 2.0F;
                                int var64 = this.yV - 11;
                                int var65 = (int) var63 - 1;
                                int var66 = (int) var62 - 1;
                                int var67 = (int) (var63 + var64 + 8.0F) + 1;
                                int var68 = (int) Math.round(var62 + var59) + 1;
                                this.yN(context, var65, var66, var67, var68);
                                float var69 = var62;
                                for (int var70 = var111 + 1; var70 < var128 && var70 < this.yH.size(); var70++) {
                                    if (!this.KL(var120, (mx.addon.setting.Setting) var108.get(var70))) {
                                        mx.addon.gui.setting.SettingSection var71 = (mx.addon.gui.setting.SettingSection) this.yH.get(var70);
                                        var71.sA(this.yW);
                                        double var72 = var71.uy();
                                        if (!(var72 <= 0.01) || !var71.sB()) {
                                            var71.uu(var63, var69);
                                            var71.sz(var64);
                                            if (var72 < var71.lj() - 0.01) {
                                                int var74 = (int) var71.uw() - 1;
                                                int var75 = (int) var71.ux() - 1;
                                                int var76 = (int) (var71.uw() + var71.sy() + 7.0F) + 1;
                                                int var77 = (int) (var71.ux() + var72) + 1;
                                                int var78 = Math.max(var65, var74);
                                                int var79 = Math.max(var66, var75);
                                                int var80 = Math.min(var67, var76);
                                                int var81 = Math.min(var68, var77);
                                                if (var80 > var78 && var81 > var79) {
                                                    this.yN(context, var78, var79, var80, var81);
                                                    var71.cd(context, mouseX, mouseY, partialTicks);
                                                    context.disableScissor();
                                                }
                                            } else {
                                                var71.cd(context, mouseX, mouseY, partialTicks);
                                            }
                                            var69 += (float) (var72 + 2.0);
                                        }
                                    }
                                }
                                context.disableScissor();
                            }
                            var104 += (float) var59;
                            var111 = var128;
                        } else {
                            if (var49 < var115.lj() - 0.01) {
                                int var121 = (int) var115.uw() - 1;
                                int var125 = (int) var115.ux() - 1;
                                int var126 = (int) (var115.uw() + var115.sy() + 7.0F) + 1;
                                int var127 = (int) (var115.ux() + var49) + 1;
                                this.yN(context, var121, var125, var126, var127);
                                var115.cd(context, mouseX, mouseY, partialTicks);
                                context.disableScissor();
                            } else {
                                var115.cd(context, mouseX, mouseY, partialTicks);
                            }
                            var104 += (float) (var49 + 2.0);
                            var111++;
                        }
                    }
                }
            }
        }
    }

    public void KI(mx.addon.setting.EnumSetting page) {
        Enum var2 = page.al();
        Enum[] var3 = (Enum[]) var2.getDeclaringClass().getEnumConstants();
        String var4 = var2.name();
        page.an(var4);
        for (mx.addon.setting.Setting var6 : (java.lang.Iterable<mx.addon.setting.Setting>) (this.Xk.bF())) {
            if (var6 != page) {
                page.an(var4);
                boolean var7 = var6.F();
                if (var7) {
                    boolean var8 = true;
                    for (Enum var12 : var3) {
                        page.an(var12.name());
                        if (!var6.F()) {
                            var8 = false;
                            break;
                        }
                    }
                    page.an(var4);
                    if (!var8) {
                        if (var6 instanceof mx.addon.setting.BooleanSetting var13 && var13.A()) {
                            this.KH(var13);
                        }
                        this.KM(var6);
                    }
                }
            }
        }
        page.an(var4);
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      Xp = new Object[] { "Reset Default", "−", "+", "v", ">", "d", "-" };

    }

    @Override
    public void bd() {
        this.Xk.bd();
    }

    public void KH(mx.addon.setting.BooleanSetting parent) {
        boolean var2 = parent.y();
        for (mx.addon.setting.Setting var4 : (java.lang.Iterable<mx.addon.setting.Setting>) (this.Xk.bF())) {
            if (var4 != parent) {
                parent.z(true);
                boolean var5 = var4.F();
                parent.z(false);
                boolean var6 = var4.F();
                parent.z(var2);
                if (var5 && !var6) {
                    if (var4 instanceof mx.addon.setting.BooleanSetting var7 && var7.A()) {
                        this.KH(var7);
                    }
                    this.KM(var4);
                }
            }
        }
    }

    public void sG() {
        this.Xl = false;
        this.mG.b();
    }

    public int KD() {
        this.KC();
        return super.lj();
    }

    @Override
    public boolean cg() {
        return this.Xk.bb();
    }

    public boolean sD() {
        return this.yY;
    }

    public EnumSettingWidget(mx.addon.module.Module module) {
        super(module.gR());
        this.mG = new EasingAnimator();
        this.Xn = new EasingAnimator();
        this.qu = new EasingAnimator();
        this.Xo = new HashMap();
        this.yY = false;
        this.Xk = module;
        this.KB();
    }

    public int KF() {
        return (int) Math.round(this.KE());
    }

    public void KO() {
        for (mx.addon.setting.Setting var2 : (java.lang.Iterable<mx.addon.setting.Setting>) (this.Xk.bF())) {
            if (var2 instanceof mx.addon.setting.BooleanSetting var3 && var3.A() && var3.y()) {
                var3.z(false);
            }
        }
        for (mx.addon.gui.setting.SettingSection var5 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
            if (var5 instanceof PageSettingWidget var6) {
                var6.lk(false);
            }
        }
        this.Xl = false;
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            this.KG();
            uv();
        } else {
            super.cf(mouseX, mouseY, mouseButton);
            if (!this.yH.isEmpty()) {
                if (mouseButton == 1 && this.sJ(mouseX, mouseY)) {
                    if (mx.addon.module.ClickGui.lH().mc() || mx.addon.module.ClickGui.lH().mi()) {
                        mx.addon.gui.ClickGuiController var7 = mx.addon.gui.ClickGuiController.a();
                        var7.h(this.Xk);
                        var7.k(mouseX + 10.0F, mouseY + 2.0F);
                        uv();
                        return;
                    }
                    this.Xl = !this.Xl;
                    if (this.Xl) {
                        for (mx.addon.gui.setting.SettingSection var5 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                            if (var5 instanceof NumberSettingWidget) {
                                ((NumberSettingWidget) var5).Cg();
                            }
                        }
                    }
                    uv();
                }
                if (this.Xl) {
                    for (mx.addon.gui.setting.SettingSection var8 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                        if (!var8.sB()) {
                            var8.cf(mouseX, mouseY, mouseButton);
                        }
                    }
                }
            }
        }
    }

    private void KM(mx.addon.setting.Setting setting) {
        if (setting instanceof mx.addon.setting.BooleanSetting var8) {
            var8.v(var8.E());
            if (var8.A()) {
                var8.z(false);
            }
        } else if (setting instanceof mx.addon.setting.DoubleSetting var7) {
            var7.R(var7.N());
        } else if (setting instanceof mx.addon.setting.StringSetting var6) {
            var6.ad(var6.ae());
        } else if (setting instanceof mx.addon.setting.KeybindSetting var5) {
            var5.c(var5.t());
            var5.s(false);
            var5.q(false);
            var5.l = false;
        } else if (setting instanceof mx.addon.setting.EnumSetting var4) {
            Enum var3 = var4.ar();
            var4.an(var3.name());
        } else {
            if (setting instanceof mx.addon.setting.ColorSetting var2) {
                var2.b(var2.i());
                var2.d = var2.k();
                if (var2.e) {
                    var2.f = var2.j();
                }
            }
        }
    }

    @Override
    public void ok(int key) {
        super.ok(key);
        if (!this.yH.isEmpty() && this.Xl) {
            for (mx.addon.gui.setting.SettingSection var3 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                if (!var3.sB()) {
                    var3.ok(key);
                }
            }
        }
    }

    @Override
    public void oj(char typedChar, int keyCode) {
        super.oj(typedChar, keyCode);
        if (!this.yH.isEmpty() && this.Xl) {
            for (mx.addon.gui.setting.SettingSection var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
                if (!var4.sB()) {
                    var4.oj(typedChar, keyCode);
                }
            }
        }
    }

    public double KE() {
        this.KC();
        if (this.yY) {
            return 0.0;
        } else {
            double var1 = 3.0;
            List var3 = this.Xk.bF();
            int var4 = 0;
            while (var4 < this.yH.size() && var4 < var3.size()) {
                mx.addon.setting.Setting var5 = (mx.addon.setting.Setting) var3.get(var4);
                mx.addon.gui.setting.SettingSection var6 = (mx.addon.gui.setting.SettingSection) this.yH.get(var4);
                var6.sA(this.yW);
                double var7 = var6.uy();
                if (var7 <= 0.01 && var6.sB()) {
                    var4++;
                } else {
                    var1 += var7 + 2.0;
                    if (var5 instanceof mx.addon.setting.BooleanSetting var9 && var9.A()) {
                        double var10 = this.KJ(var9);
                        int var12 = var4 + 1;
                        while (var12 < var3.size() && !this.KK(var9, (mx.addon.setting.Setting) var3.get(var12))) {
                            var12++;
                        }
                        double var13 = 0.0;
                        for (int var15 = var4 + 1; var15 < var12 && var15 < this.yH.size(); var15++) {
                            if (!this.KL(var9, (mx.addon.setting.Setting) var3.get(var15))) {
                                mx.addon.gui.setting.SettingSection var16 = (mx.addon.gui.setting.SettingSection) this.yH.get(var15);
                                var16.sA(this.yW);
                                double var17 = var16.uy();
                                if (!(var17 <= 0.01) || !var16.sB()) {
                                    var13 += var17 + 2.0;
                                }
                            }
                        }
                        var1 += var13 * var10;
                        var4 = var12;
                    } else {
                        var4++;
                    }
                }
            }
            return var1;
        }
    }

    @Override
    public void ce() {
        this.KC();
        for (mx.addon.gui.setting.SettingSection var2 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.yH)) {
            var2.ce();
        }
    }

    public void sE(boolean filtered) {
        this.yY = filtered;
    }

    private void KG() {
        for (mx.addon.setting.Setting var2 : (java.lang.Iterable<mx.addon.setting.Setting>) (this.Xk.bF())) {
            this.KM(var2);
        }
    }

    private static Object KP(char var0) {
        return ((Object[]) Xp)[var0];
    }
}
