/*
 * [去混淆] 原类: a.a.a.b.c.b.a.f
 * [去混淆] 新类: mx.addon.gui.setting.SearchSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.manager.FontManager;
import net.minecraft.client.gui.GuiGraphics;

public class SearchSettingWidget extends mx.addon.gui.setting.SettingSection {

    private final EasingAnimator yS;

    private final EasingAnimator In;

    private boolean NI;

    private String NH = "";

    private static String NJ;

    static Object NK;

    @Override
    public int sy() {
        if (mx.addon.module.ClickGui.lH().mc()) {
            return this.yV > 0 ? this.yV : 180;
        } else {
            float var1 = mx.addon.gui.setting.SettingSection.Bh.font.width("🔍");
            return (int) (var1 + 4.0F + (this.NH.isEmpty() ? FontManager.a.Y("_") : FontManager.a.Y(this.NH)));
        }
    }

    public void CV(boolean focused) {
        this.NI = focused;
    }

    public void CY() {
        this.NH = "";
        this.NI = false;
    }

    public boolean sJ(int mouseX, int mouseY) {
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var6 = this.sy() / 2.0F;
            return mouseX >= this.U - var6 && mouseX <= this.U + var6 && mouseY >= this.V && mouseY <= this.V + this.yW;
        } else {
            float var3 = mx.addon.gui.setting.SettingSection.Bh.font.width("🔍");
            float var4 = var3 + 4.0F + (this.NH.isEmpty() ? FontManager.a.Y("_") : FontManager.a.Y(this.NH));
            float var5 = this.U - var4 / 2.0F;
            return mouseX >= var5 && mouseX <= this.U + var4 / 2.0F && mouseY >= this.V && mouseY <= this.V + this.yW;
        }
    }

    static {
        // [deobfuscated] recovered string pool (5 entries)
      NK = new Object[] { "🔍", "_", "", "Search", "Search modules…" };

        NJ = "🔍";
    }

    public SearchSettingWidget() {
        super("Search");
        this.NI = false;
        this.yS = new EasingAnimator();
        this.In = new EasingAnimator();
    }

    private int CZ() {
        return FontManager.a() ? (int) FontManager.a.aa() : 9;
    }

    @Override
    public void oj(char typedChar, int keyCode) {
        if (typedChar == '\b') {
            if (!this.NH.isEmpty()) {
                this.NH = this.NH.substring(0, this.NH.length() - 1);
            }
        } else if (typedChar != 27) {
            this.NH = this.NH + typedChar;
        }
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = FontManager.b();
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var15 = this.sy();
            float var16 = this.U - var15 / 2.0F;
            float var17 = (float) this.yS.a(this.sJ(mouseX, mouseY) ? 1.0 : 0.0, 120L, EasingFunction.CubicInOut);
            float var18 = (float) this.In.a(this.NI ? 1.0 : 0.0, 140L, EasingFunction.CubicInOut);
            mx.addon.render.RenderUtils.ew(context.pose(), var16, this.V, var15, this.yW, 999.0F, 0.18F + 0.06999999F * var17, 6.0F, 1.2F, 0.85F, 0.55F, mx.addon.render.ColorGradientUtils.a(mx.addon.render.ColorMultiplier.a, mx.addon.render.ColorMultiplier.k, var18 * 0.12F));
            if (var18 > 0.001F) {
                mx.addon.render.RenderUtils.dV(context.pose(), var16, this.V, var15, this.yW, 999.0F, SettingBaseWidget.sL(mx.addon.render.ColorGradientUtils.d(mx.addon.render.ColorMultiplier.k, Math.round(var18 * 140.0F))), 20, 0.8F);
            }
            float var19 = var16 + 13.0F;
            float var20 = this.V + this.yW / 2.0F - 1.0F;
            mx.addon.render.RenderUtils.dV(context.pose(), var19 - 3.0F, var20 - 3.0F, 6.0F, 6.0F, 3.0F, SettingBaseWidget.sL(mx.addon.render.ColorMultiplier.i), 16, 1.0F);
            mx.addon.render.RenderUtils.dF(context.pose(), var19 + 2.2F, var20 + 2.2F, var19 + 5.0F, var20 + 5.0F, SettingBaseWidget.sL(mx.addon.render.ColorMultiplier.i).getRGB());
            String var21 = this.NH.isEmpty() && !this.NI ? "Search modules…" : this.NH + (this.NI ? TextSettingWidget.II() : "");
            while (!var21.isEmpty() && this.oO(var21) > var15 - 37.0F) {
                var21 = var21.substring(var21.offsetByCodePoints(0, 1));
            }
            float var13 = this.V + (this.yW - this.CZ()) / 2.0F;
            int var14 = SettingBaseWidget.sL(this.NH.isEmpty() && !this.NI ? mx.addon.render.ColorMultiplier.i : mx.addon.render.ColorMultiplier.h).getRGB();
            if (var14 >>> 24 >= 4) {
                if (FontManager.a()) {
                    FontManager.a.R(context.pose(), var21, (int) (var16 + 26.0F), (int) var13, var14, var5);
                } else {
                    context.drawString(mx.addon.gui.setting.SettingSection.Bh.font, var21, (int) (var16 + 26.0F), (int) var13, var14, var5);
                }
            }
        } else {
            float var6 = Bh.font.width("🔍");
            float var7 = var6 + 4.0F + (this.NH.isEmpty() ? FontManager.a.Y("_") : FontManager.a.Y(this.NH));
            float var8 = this.U - var7 / 2.0F;
            float var9 = this.V + (this.yW - 9.0F) / 2.0F;
            int var10 = this.NI ? 16777215 : 8947848;
            context.drawString(Bh.font, "🔍", (int) var8, (int) var9, var10, var5);
            float var11 = var8 + var6 + 4.0F;
            float var12 = this.V + ((float) this.yW - this.CZ()) / 2.0F;
            if (this.NH.isEmpty()) {
                if (FontManager.a()) {
                    FontManager.a.R(context.pose(), "_", (int) var11, (int) var12, var10, var5);
                } else {
                    context.drawString(mx.addon.gui.setting.SettingSection.Bh.font, "_", (int) var11, (int) var12, var10, var5);
                }
            } else if (FontManager.a()) {
                FontManager.a.R(context.pose(), this.NH, (int) var11, (int) var12, var10, var5);
            } else {
                context.drawString(mx.addon.gui.setting.SettingSection.Bh.font, this.NH, (int) var11, (int) var12, var10, var5);
            }
        }
    }

    public boolean CU() {
        return this.NI;
    }

    public void CX(String text) {
        this.NH = text;
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) {
            this.NI = this.sJ(mouseX, mouseY);
        }
    }

    public String CW() {
        return this.NH;
    }

    private static Object Da(char var0) {
        return ((Object[]) NK)[var0];
    }
}
