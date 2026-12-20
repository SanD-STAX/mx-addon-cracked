/*
 * [去混淆] 原类: a.a.a.b.c.b.a.e
 * [去混淆] 新类: mx.addon.gui.setting.NumberSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import java.awt.Color;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.font.TextFieldHelper;
import org.lwjgl.glfw.GLFW;

public class NumberSettingWidget extends SettingBaseWidget {

    private final EasingAnimator MG;

    public final mx.addon.setting.DoubleSetting MD;

    public boolean ME;

    private boolean yI;

    private final double MA;

    private final double MB;

    private final double MC;

    private String MF = "";

    static Object MH;

    static {
        // [deobfuscated] recovered string pool (3 entries)
      MH = new Object[] { "Reset Default", "", "-?\\d+(\\.\\d+)?" };

    }

    private double Cf() {
        return Math.max(0.0, Math.min(this.Ce() / this.MC, 1.0));
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        this.Cc(mouseX, mouseY);
        boolean var5 = this.sJ(mouseX, mouseY);
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var6 = this.yV + 7.0F;
            float var7 = this.yW - 0.5F;
            float var8 = this.yO(var5);
            float var9 = this.yP(this.ME);
            this.yQ(context, var6, var7, var8, 0.0F);
            if (this.ME || var9 > 0.001F) {
                this.yR(context, var6, var7, var8, var9);
            }
            float var22 = (float) this.MG.a(this.Cf(), 160L, EasingFunction.CubicInOut);
            if (!Float.isFinite(var22)) {
                var22 = 0.0F;
            }
            float var23 = this.U + 4.0F;
            float var24 = Math.max(1.0F, var6 - 8.0F);
            float var27 = this.V + var7 - 4.0F;
            mx.addon.render.RenderUtils.dZ(context.pose(), var23, var27, var24, 2.5F, 1.25F, sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.b, 100)));
            float var14 = Math.max(0.0F, var24 * var22);
            if (var14 > 0.0F) {
                mx.addon.render.RenderUtils.dZ(context.pose(), var23, var27, var14, 2.5F, Math.min(1.25F, var14 / 2.0F), sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.k, 180)));
            }
            mx.addon.render.RenderUtils.dQ(context.pose(), var23 + var14, var27 + 1.25F, 2.4F + var8 * 0.45F, sL(mx.addon.render.ColorMultiplier.h));
            float var15 = this.uA(this.V, var7 - 5.0F);
            if (this.ME) {
                this.yS(this.MF + TextSettingWidget.II(), this.U + 5.0F, var15, var6 - 10.0F, mx.addon.render.ColorMultiplier.h);
            } else if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.yS("Reset Default", this.U + 5.0F, var15, var6 - 10.0F, mx.addon.render.ColorMultiplier.h);
            } else {
                String var16 = this.MD.P() + this.MD.W();
                float var17 = Math.min((float) this.oO(var16), Math.max(0.0F, var6 - 10.0F));
                this.yS(this.MD.J(), this.U + 5.0F, var15, var6 - var17 - 16.0F, mx.addon.render.ColorMultiplier.h);
                this.yS(var16, this.U + var6 - var17 - 5.0F, var15, var17, mx.addon.render.ColorMultiplier.i);
            }
        } else {
            mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + this.yV + 7.0F, this.V + this.yW - 0.5F, !var5 ? Ip : Io);
            double var18 = this.sq();
            double var20 = this.MG.a(this.Cf(), 200L, EasingFunction.CubicInOut);
            float var10 = (float) (this.U + (this.yV + 7.0F) * var20);
            float var11 = this.yW - 0.5F;
            int var12 = !var5 ? mx.addon.module.ClickGui.lH().ml() : mx.addon.module.ClickGui.lH().mm();
            if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                float var13 = Math.max(0.0F, var10 - this.U);
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var13, var11, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var12);
            } else {
                Color var25 = mx.addon.module.ClickGui.lH().lV(var18);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, var10, this.V + this.yW - 0.5F, ColorGradientUtils.d(var25, var12).getRGB());
            }
            float var26 = this.uA(this.V, this.yW - 0.5F);
            if (this.ME) {
                this.sN(this.MF + TextSettingWidget.II(), this.U + 2.3F, var26, this.cg() ? Ir : Iq);
            } else if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.sN("Reset Default", this.U + 2.3F, var26, Ir);
            } else {
                this.sN(this.MD.J() + " " + ChatFormatting.GRAY + this.MD.P() + this.MD.W(), this.U + 2.3F, var26, Ir);
            }
        }
    }

    private void Cd(int mouseX) {
        double var2 = (mouseX - this.U) / (this.yV + 7.4);
        double var4 = this.MD.S() + this.MC * var2;
        var4 = Math.max(this.MA, Math.min(var4, this.MB));
        this.MD.R(var4);
    }

    @Override
    public boolean cg() {
        return !this.ME;
    }

    private void Ca() {
        if (!this.MF.isEmpty() && this.gP(this.MF)) {
            this.MD.R(Double.parseDouble(this.MF));
        } else {
            this.MD.R(this.MD.N());
        }
        this.yT();
    }

    @Override
    public void ce() {
        this.sC(!this.MD.F());
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            this.yI = false;
            this.ME = false;
            this.MF = "";
            this.MD.R(this.MD.N());
            uv();
        } else {
            if (this.sJ(mouseX, mouseY)) {
                uv();
                if (mouseButton == 0) {
                    if (this.ME) {
                        this.bd();
                    } else {
                        this.Cd(mouseX);
                        this.yI = true;
                    }
                } else if (mouseButton == 1) {
                    this.bd();
                }
            }
        }
    }

    private void Cc(int mouseX, int mouseY) {
        if (this.yI && this.sJ(mouseX, mouseY) && GLFW.glfwGetMouseButton(Bh.getWindow().getWindow(), 0) == 1) {
            this.Cd(mouseX);
        } else {
            this.yI = false;
        }
    }

    private boolean gP(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");
    }

    private double Ce() {
        return this.MD.O() - this.MA;
    }

    public void Cg() {
        this.MG.b = 0.0;
        this.MG.c = 0.0;
    }

    @Override
    public void oj(char typedChar, int keyCode) {
        if (this.ME) {
            this.Cb(this.MF + typedChar);
        }
    }

    @Override
    public boolean sJ(int mouseX, int mouseY) {
        for (mx.addon.gui.setting.SettingsPanel var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
            if (var4.yI) {
                return false;
            }
        }
        return mouseX >= this.uw() && mouseX <= this.uw() + this.sy() + 8.0F && mouseY >= this.ux() && mouseY <= this.ux() + this.yW - 1.0F;
    }

    @Override
    public void bd() {
        this.Cb(this.MD.P() + "");
        this.ME = !this.ME;
    }

    @Override
    public void ok(int key) {
        if (this.ME) {
            switch(key) {
                case 86:
                    if (InputConstants.isKeyDown(Bh.getWindow().getWindow(), 341)) {
                        this.Cb(this.MF + TextFieldHelper.getClipboardContents(Bh));
                    }
                    break;
                case 256:
                    this.ME = false;
                    break;
                case 257:
                case 335:
                    this.Ca();
                    break;
                case 259:
                    this.Cb(TextSettingWidget.IH(this.MF));
            }
        }
    }

    public void Cb(String newString) {
        this.MF = newString;
    }

    public NumberSettingWidget(mx.addon.setting.DoubleSetting setting) {
        super(setting.H());
        this.yI = false;
        this.MG = new EasingAnimator();
        this.MD = setting;
        this.MA = setting.S();
        this.MB = setting.T();
        this.MC = this.MB - this.MA;
        double var2 = this.Cf();
        this.MG.b = var2;
        this.MG.c = var2;
    }

    private static Object Ch(char var0) {
        return ((Object[]) MH)[var0];
    }
}
