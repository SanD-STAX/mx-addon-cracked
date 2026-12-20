/*
 * [去混淆] 原类: a.a.a.b.c.b.a.h
 * [去混淆] 新类: mx.addon.gui.setting.TextSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.module.ClickGuiColorMode;
import java.awt.Color;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.font.TextFieldHelper;

public class TextSettingWidget extends SettingBaseWidget {

    private final mx.addon.setting.StringSetting Vd;

    public boolean ME;

    private static boolean Vc;

    private static mx.addon.math.CooldownTimer Vb;

    private String MF = "";

    static Object Ve;

    @Override
    public boolean cg() {
        return !this.ME;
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
                    this.Cb(IH(this.MF));
            }
        }
    }

    @Override
    public void bd() {
        this.Cb(this.Vd.ab());
        this.ME = !this.ME;
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            this.ME = false;
            this.MF = "";
            this.Vd.ad(this.Vd.ae());
            uv();
        } else {
            super.cf(mouseX, mouseY, mouseButton);
        }
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      Ve = new Object[] { "", "Reset Default", "_" };

        Vb = new mx.addon.math.CooldownTimer();
    }

    public TextSettingWidget(mx.addon.setting.StringSetting setting) {
        super(setting.H());
        this.Vd = setting;
    }

    public void Cb(String newString) {
        this.MF = newString;
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = this.sJ(mouseX, mouseY);
        double var6 = this.sq();
        float var8 = this.yV + 7.0F;
        float var9 = this.yW - 0.5F;
        if (mx.addon.module.ClickGui.lH().mc()) {
            this.yR(context, var8, var9, this.yO(var5), this.yP(this.ME));
            float var14 = this.uA(this.V, var9);
            if (this.ME) {
                String var11 = this.MF + II();
                while (!var11.isEmpty() && this.oO(var11) > var8 - 12.0F) {
                    var11 = var11.substring(var11.offsetByCodePoints(0, 1));
                }
                this.yS(var11, this.U + 6.0F, var14, var8 - 12.0F, mx.addon.render.ColorMultiplier.h);
            } else if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.yS("Reset Default", this.U + 6.0F, var14, var8 - 12.0F, mx.addon.render.ColorMultiplier.h);
            } else {
                this.yS(this.Vd.J() + ": " + this.Vd.ab(), this.U + 6.0F, var14, var8 - 12.0F, mx.addon.render.ColorMultiplier.i);
            }
        } else {
            if (mx.addon.module.ClickGui.lH().mn.al() == ClickGuiColorMode.dB && this.cg()) {
                int var12 = !var5 ? mx.addon.module.ClickGui.lH().ml() : mx.addon.module.ClickGui.lH().mm();
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var8, var9, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var12);
            } else {
                Color var10 = mx.addon.module.ClickGui.lH().lV(var6);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var8, this.V + this.yW - 0.5F, this.cg() ? (!var5 ? mx.addon.render.ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().ml()).getRGB() : mx.addon.render.ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().mm()).getRGB()) : (!var5 ? Ip : Io));
            }
            float var13 = this.uA(this.V, this.yW - 0.5F);
            if (this.ME) {
                this.sN(this.MF + II(), this.U + 2.3F, var13, this.cg() ? Ir : Iq);
            } else if (this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.sN("Reset Default", this.U + 2.3F, var13, Ir);
            } else {
                this.sN(this.Vd.J() + ": " + ChatFormatting.GRAY + this.Vd.ab(), this.U + 2.3F, var13, this.cg() ? Ir : Iq);
            }
        }
    }

    public static String IH(String str) {
        String var1 = "";
        if (str != null && !str.isEmpty()) {
            var1 = str.substring(0, str.length() - 1);
        }
        return var1;
    }

    @Override
    public void oj(char typedChar, int keyCode) {
        if (this.ME) {
            this.Cb(this.MF + typedChar);
        }
    }

    private void Ca() {
        if (this.MF.isEmpty()) {
            this.Vd.ad(this.Vd.ae());
        } else {
            this.Vd.ad(this.MF);
        }
        this.yT();
    }

    public static String II() {
        if (Vb.h(500L)) {
            Vc = !Vc;
            Vb.a();
        }
        return Vc ? "_" : "";
    }

    @Override
    public void ce() {
        this.sC(!this.Vd.F());
    }

    private static Object IJ(char var0) {
        return ((Object[]) Ve)[var0];
    }
}
