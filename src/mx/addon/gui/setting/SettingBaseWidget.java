/*
 * [去混淆] 原类: a.a.a.b.c.b.a.d
 * [去混淆] 新类: mx.addon.gui.setting.SettingBaseWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class SettingBaseWidget extends mx.addon.gui.setting.SettingSection {

    public static int Ir;

    public static int Io;

    public static int Ip;

    private boolean bu;

    private final EasingAnimator yS = new EasingAnimator();

    private final EasingAnimator In = new EasingAnimator();

    public static int Iq;

    static Object Is;

    protected final void yQ(GuiGraphics context, float w, float h, float hover, float active) {
        if (!(w <= 0.0F) && !(h <= 0.0F)) {
            float var6 = Math.min(9.0F, Math.min(w, h) / 2.0F);
            Color var7 = ColorGradientUtils.a(mx.addon.render.ColorMultiplier.b, mx.addon.render.ColorMultiplier.k, active * 0.22F);
            mx.addon.render.RenderUtils.dZ(context.pose(), this.U, this.V, w, h, var6, sL(ColorGradientUtils.d(var7, Math.round(7.0F + hover * 18.0F + active * 13.0F))));
        }
    }

    protected final float yP(boolean focused) {
        return (float) this.In.a(focused ? 1.0 : 0.0, 140L, EasingFunction.CubicInOut);
    }

    protected static Color sL(Color color) {
        return ColorGradientUtils.d(color, Math.round(color.getAlpha() * mx.addon.module.ClickGui.lH().mk() * mx.addon.render.RenderUtils.es()));
    }

    protected final void yN(GuiGraphics context, int x1, int y1, int x2, int y2) {
        if (mx.addon.module.ClickGui.lH().mc()) {
            mx.addon.render.RenderUtils.er(context, x1, y1, x2, y2);
        } else {
            context.enableScissor(x1, y1, x2, y2);
        }
    }

    public boolean cg() {
        return this.bu;
    }

    public SettingBaseWidget(String name) {
        super(name);
        this.sA(15);
    }

    public void yT() {
        this.bu = !this.bu;
        this.bd();
        uv();
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      Is = new Object[] { "…" };

        Io = -2007673515;
        Ip = 290805077;
        Iq = -5592406;
        Ir = -1;
    }

    public void bd() {
    }

    protected final void yR(GuiGraphics context, float w, float h, float hover, float focus) {
        mx.addon.render.RenderUtils.ew(context.pose(), this.U, this.V, w, h, 9.0F, 0.18F + 0.06999999F * hover, 6.0F, 1.2F, 0.85F + focus * 0.25F, 0.55F, ColorGradientUtils.a(mx.addon.render.ColorMultiplier.a, mx.addon.render.ColorMultiplier.k, focus * 0.12F));
        if (focus > 0.001F) {
            mx.addon.render.RenderUtils.dV(context.pose(), this.U, this.V, w, h, 9.0F, sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.k, Math.round(150.0F * focus))), 16, 0.8F);
        }
    }

    protected final void yS(String text, float textX, float textY, float available, Color color) {
        if (!(available <= 0.0F)) {
            if (this.oO(text) > available) {
                String var6 = "…";
                while (!text.isEmpty() && this.oO(text + var6) > available) {
                    text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
                }
                if (this.oO(text + var6) > available) {
                    return;
                }
                text = text + var6;
            }
            Color var7 = sL(color);
            if (var7.getAlpha() >= 4) {
                this.sM(text, textX, textY, var7);
            }
        }
    }

    public boolean sJ(int mouseX, int mouseY) {
        for (mx.addon.gui.setting.SettingsPanel var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
            if (var4.yI) {
                return false;
            }
        }
        return mouseX >= this.uw() && mouseX <= this.uw() + this.sy() && mouseY >= this.ux() && mouseY <= this.ux() + this.yW - 1.0F;
    }

    @Override
    public int lj() {
        return this.yW - 1;
    }

    @Override
    protected void sN(String text, double x, double y, int color) {
        if (!mx.addon.module.ClickGui.lH().mc() || color >>> 24 >= 4) {
            super.sN(text, x, y, color);
        }
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = this.sJ(mouseX, mouseY);
        float var6 = this.yW - 0.5F;
        if (mx.addon.module.ClickGui.lH().mc()) {
            this.yQ(context, this.yV, var6, this.yO(var5), this.cg() ? 1.0F : 0.0F);
            this.yS(this.gR(), this.U + 6.0F, this.uA(this.V, var6), this.yV - 12.0F, mx.addon.render.ColorMultiplier.h);
        } else {
            if (this.cg()) {
                int var7 = var5 ? mx.addon.module.ClickGui.lH().mm() : mx.addon.module.ClickGui.lH().ml();
                double var8 = this.sq();
                if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                    mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, this.yV, var6, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var7);
                } else {
                    Color var10 = mx.addon.module.ClickGui.lH().lX(var8);
                    mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + this.yV, this.V + this.yW - 0.5F, ColorGradientUtils.d(var10, var7).getRGB());
                }
            } else {
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + this.yV, this.V + this.yW - 0.5F, !var5 ? Ip : Io);
            }
            float var11 = this.uA(this.V, this.yW - 0.5F);
            this.sN(this.gR(), this.U + 2.3F, var11, this.cg() ? Ir : Iq);
        }
    }

    protected final float yO(boolean hovered) {
        return (float) this.yS.a(hovered ? 1.0 : 0.0, 120L, EasingFunction.CubicInOut);
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY)) {
            this.yT();
        }
    }

    private static Object yU(char var0) {
        return ((Object[]) Is)[var0];
    }
}
