/*
 * [去混淆] 原类: a.a.a.b.c.b.a.i
 * [去混淆] 新类: mx.addon.gui.setting.KeybindSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.module.ClickGuiColorMode;
import java.awt.Color;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;

public class KeybindSettingWidget extends SettingBaseWidget {

    private final mx.addon.setting.KeybindSetting Wf;

    public boolean ME;

    static Object Wg;

    static {
        // [deobfuscated] recovered string pool (9 entries)
      Wg = new Object[] { "Key", "DELETE", "Press a key…", "Toggle / [Hold]", "[Toggle] / Hold", "Reset Default", "Press keyCodec Key...", "§7Toggle/§fHold", "§fToggle§7/Hold" };

    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY)) {
            if (InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                if (this.Wf.H().equals("Key")) {
                    this.Wf.s(!this.Wf.r());
                    uv();
                } else {
                    this.Wf.c(this.Wf.t());
                    this.Wf.s(false);
                    this.Wf.q(false);
                    this.Wf.l = false;
                    uv();
                }
            } else {
                this.yT();
            }
        } else if (this.ME) {
            if (mouseButton == 1 && !this.Wf.G()) {
                return;
            }
            this.Wf.c(-mouseButton - 2);
            this.yT();
        }
    }

    @Override
    public void ok(int key) {
        if (this.ME) {
            this.Wf.c(key);
            if (this.Wf.n().equalsIgnoreCase("DELETE")) {
                this.Wf.c(-1);
            }
            this.yT();
        }
    }

    @Override
    public boolean cg() {
        return !this.ME;
    }

    public KeybindSettingWidget(mx.addon.setting.KeybindSetting setting) {
        super(setting.H());
        this.Wf = setting;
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
            String var15;
            if (this.ME) {
                var15 = "Press a key…";
            } else if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                var15 = this.Wf.H().equals("Key") ? (this.Wf.r() ? "Toggle / [Hold]" : "[Toggle] / Hold") : "Reset Default";
            } else {
                var15 = this.Wf.J() + "  " + this.Wf.n();
            }
            this.yS(var15, this.U + 6.0F, var14, var8 - 12.0F, this.ME ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i);
        } else {
            if (!this.cg() && mx.addon.module.ClickGui.lH().mn.al() == ClickGuiColorMode.dB) {
                int var12 = !var5 ? mx.addon.module.ClickGui.lH().ml() : mx.addon.module.ClickGui.lH().mm();
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var8, var9, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var12);
            } else {
                Color var10 = mx.addon.module.ClickGui.lH().lV(var6);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var8, this.V + this.yW - 0.5F, this.cg() ? (!var5 ? Ip : Io) : (!var5 ? mx.addon.render.ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().ml()).getRGB() : mx.addon.render.ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().mm()).getRGB()));
            }
            float var13 = this.uA(this.V, this.yW - 0.5F);
            if (this.ME) {
                this.sN("Press keyCodec Key...", this.U + 2.3F, var13, Ir);
            } else {
                String var11 = this.Wf.n();
                if (this.ME || !this.sJ(mouseX, mouseY) || !InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                    this.sN(this.Wf.J() + " " + ChatFormatting.GRAY + var11, this.U + 2.3F, var13, this.cg() ? Ir : Iq);
                } else if (this.Wf.H().equals("Key")) {
                    if (this.Wf.r()) {
                        this.sN("§7Toggle/§fHold", this.U + 2.3F, var13, Ir);
                    } else {
                        this.sN("§fToggle§7/Hold", this.U + 2.3F, var13, Ir);
                    }
                } else {
                    this.sN("Reset Default", this.U + 2.3F, var13, Ir);
                }
            }
        }
    }

    @Override
    public void ce() {
        this.sC(!this.Wf.F());
    }

    @Override
    public void bd() {
        this.ME = !this.ME;
    }

    private static Object a(char var0) {
        return ((Object[]) Wg)[var0];
    }
}
