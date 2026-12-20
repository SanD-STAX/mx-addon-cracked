/*
 * [去混淆] 原类: a.a.a.b.c.b.a.a
 * [去混淆] 新类: mx.addon.gui.setting.ExpandableSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.render.ColorGradientUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class ExpandableSettingWidget extends SettingBaseWidget {

    private final mx.addon.setting.ActionSetting cb;

    static Object cc;

    static {
        // [deobfuscated] recovered string pool (1 entries)
      cc = new Object[] { "›" };

    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY)) {
            uv();
            this.cb.aa();
        }
    }

    @Override
    public void bd() {
    }

    public ExpandableSettingWidget(mx.addon.setting.ActionSetting setting) {
        super(setting.H());
        this.cb = setting;
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = this.sJ(mouseX, mouseY);
        double var6 = this.sq();
        float var8 = this.yV;
        float var9 = this.yW - 0.5F;
        int var10 = var5 ? mx.addon.module.ClickGui.lH().mm() : mx.addon.module.ClickGui.lH().ml();
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var14 = this.yO(var5);
            mx.addon.render.RenderUtils.ew(context.pose(), this.U, this.V, var8, var9, 9.0F, 0.18F + 0.06999999F * var14, 6.0F, 1.2F, 0.85F, 0.55F, ColorGradientUtils.a(mx.addon.render.ColorMultiplier.a, mx.addon.render.ColorMultiplier.k, 0.1F + var14 * 0.1F));
            float var15 = this.uA(this.V, var9);
            this.yS(this.cb.J(), this.U + 6.0F, var15, var8 - 21.0F, mx.addon.render.ColorMultiplier.h);
            this.sM("›", this.U + var8 - 11.0F, var15, sL(mx.addon.render.ColorMultiplier.i));
        } else {
            if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var8, var9, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var10);
            } else {
                Color var11 = mx.addon.module.ClickGui.lH().lX(var6);
                Color var12 = ColorGradientUtils.d(var11, var10);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var8, this.V + var9, var12.getRGB());
            }
            float var13 = this.uA(this.V, this.yW - 0.5F);
            this.sN(this.cb.J(), this.U + 2.3F, var13, Ir);
        }
    }

    @Override
    public void ce() {
        this.sC(!this.cb.F());
    }

    @Override
    public boolean cg() {
        return true;
    }

    private static Object ch(char var0) {
        return ((Object[]) cc)[var0];
    }
}
