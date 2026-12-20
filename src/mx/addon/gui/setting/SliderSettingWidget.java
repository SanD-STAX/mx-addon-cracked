/*
 * [去混淆] 原类: a.a.a.b.c.b.a.j
 * [去混淆] 新类: mx.addon.gui.setting.SliderSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;

public class SliderSettingWidget extends SettingBaseWidget {

    private final mx.addon.setting.BooleanSetting WD;

    private final EasingAnimator qu = new EasingAnimator();

    static Object WE;

    static {
        // [deobfuscated] recovered string pool (4 entries)
      WE = new Object[] { "Reset Default", "−", "+", "-" };

    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            if (this.WD.A()) {
                boolean var4 = false;
                for (mx.addon.gui.setting.SettingsPanel var6 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
                    for (EnumSettingWidget var8 : (java.lang.Iterable<EnumSettingWidget>) (var6.sH())) {
                        if (var8.KN().bF().contains(this.WD)) {
                            var8.KH(this.WD);
                            var4 = true;
                            break;
                        }
                    }
                    if (var4) {
                        break;
                    }
                }
            }
            this.WD.v(this.WD.E());
            uv();
        } else {
            super.cf(mouseX, mouseY, mouseButton);
            if (mouseButton == 1 && this.sJ(mouseX, mouseY)) {
                uv();
                this.WD.z(!this.WD.y());
            }
        }
    }

    @Override
    public void bd() {
        this.WD.v(!this.WD.u());
    }

    public SliderSettingWidget(mx.addon.setting.BooleanSetting setting) {
        super(setting.H());
        this.WD = setting;
        double var2 = setting.u() ? 1.0 : 0.0;
        this.qu.b = var2;
        this.qu.c = var2;
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = this.sJ(mouseX, mouseY);
        double var6 = this.qu.a(this.cg() ? 1.0 : 0.0, 160L, EasingFunction.CubicInOut);
        double var8 = this.sq();
        int var10 = var5 ? mx.addon.module.ClickGui.lH().mm() : mx.addon.module.ClickGui.lH().ml();
        Color var11 = new Color(var5 ? Io : Ip, true);
        float var12 = this.yV + 7.0F;
        float var13 = this.yW - 0.5F;
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var27 = this.yO(var5);
            this.yQ(context, var12, var13, var27, 0.0F);
            float var28 = Math.min(12.0F, var13 - 4.0F);
            float var29 = var28 * 1.85F;
            float var17 = this.U + this.yV - var29 - (this.WD.A() ? 9.0F : 3.0F);
            float var18 = this.V + (var13 - var28) / 2.0F;
            float var19 = (float) var6;
            Color var20 = ColorGradientUtils.a(mx.addon.render.ColorMultiplier.b, mx.addon.render.ColorMultiplier.k, var19 * 0.8);
            var20 = ColorGradientUtils.d(var20, (int) (85.0 + var19 * 65.0));
            mx.addon.render.RenderUtils.dS(context.pose(), var17, var18, var29, var28, sL(var20));
            float var21 = Math.max(1.0F, var28 / 2.0F - 1.5F);
            float var22 = var17 + var28 / 2.0F + (var29 - var28) * var19;
            mx.addon.render.RenderUtils.dQ(context.pose(), var22, var18 + var28 / 2.0F, var21, sL(mx.addon.render.ColorMultiplier.h));
            float var23 = this.uA(this.V, var13);
            String var24 = var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340) ? "Reset Default" : this.WD.J();
            this.yS(var24, this.U + 5.0F, var23, var17 - this.U - 9.0F, ColorGradientUtils.a(mx.addon.render.ColorMultiplier.i, mx.addon.render.ColorMultiplier.h, var6));
            if (this.WD.A()) {
                this.sM(this.WD.y() ? "−" : "+", this.U + this.yV - 6.0F, var23, sL(mx.addon.render.ColorMultiplier.i));
            }
        } else {
            if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                if (var6 >= 0.999) {
                    mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var12, var13, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var10);
                } else {
                    mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var12, this.V + var13, var11.getRGB());
                    int var14 = (int) Math.round(var10 * var6);
                    if (var14 > 0) {
                        mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var12, var13, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var14);
                    }
                }
            } else {
                Color var25 = mx.addon.module.ClickGui.lH().lV(var8);
                Color var15 = new Color(var25.getRed(), var25.getGreen(), var25.getBlue(), var10);
                Color var16 = ColorGradientUtils.a(var11, var15, var6);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var12, this.V + this.yW - 0.5F, var16.getRGB());
            }
            float var26 = this.uA(this.V, this.yW - 0.5F);
            if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.sN("Reset Default", this.U + 2.3F, var26, Ir);
            } else {
                this.sN(this.WD.J(), this.U + 2.3F, var26, this.cg() ? Ir : Iq);
            }
            if (this.WD.A()) {
                this.sM(this.WD.y() ? "-" : "+", this.U + this.yV - 1.0F, var26, mx.addon.module.ClickGui.lH().mj.a());
            }
        }
    }

    @Override
    public void ce() {
        this.sC(!this.WD.F());
    }

    @Override
    public boolean cg() {
        return this.WD.u();
    }

    private static Object a(char var0) {
        return ((Object[]) WE)[var0];
    }
}
