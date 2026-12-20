/*
 * [去混淆] 原类: a.a.a.b.c.d.h
 * [去混淆] 新类: mx.addon.gui.hud.PotionHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.module.HudEditor;
import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class PotionHudConfig extends mx.addon.gui.hud.HudPanelBase {

    static Object a;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "potion_x", "potion_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        if (MxAddon.A.EC() && HudEditor.rD.bb()) {
            mx.addon.module.Potions var4 = mx.addon.module.Potions.aD;
            if (var4 != null && var4.bb()) {
                PoseStack var5 = drawContext.pose();
                if (mx.addon.render.RenderUtils.eP()) {
                    if (HudThemeColors.Pd == this || this.s()) {
                        mx.addon.render.RenderUtils.dV(var5, this.c, this.d, this.e, this.f, 6.0F, new Color(220, 230, 242, Math.round(45.0F * mx.addon.module.ClickGui.lH().mk())), 12, 0.8F);
                    }
                } else {
                    mx.addon.render.RenderUtils.dI(var5, this.c, this.d, this.e, this.f, new Color(0, 0, 0, 60));
                    Color var6 = new Color(255, 255, 255, 90);
                    this.q(var5, this.c, this.d, this.e, this.f, var6);
                    if (HudThemeColors.Pd == this || this.s()) {
                        mx.addon.render.RenderUtils.dV(var5, this.c, this.d, this.e, this.f, 6.0F, new Color(255, 255, 255, 150), 12, 1.2F);
                    }
                }
            }
        }
    }

    private boolean s() {
        if (MxAddon.A == null) {
            return false;
        } else {
            double var1 = MxAddon.A.Ez();
            double var3 = MxAddon.A.EA();
            return var1 >= this.c && var1 <= this.c + this.e && var3 >= this.d && var3 <= this.d + this.f;
        }
    }

    @Override
    public void a(double mouseX, double mouseY) {
        mx.addon.module.Potions var5 = mx.addon.module.Potions.aD;
        if (var5 != null) {
            this.e = Math.max(1, Math.round(var5.bf));
            this.f = Math.max(1, Math.round(var5.be));
            if (HudThemeColors.Pd == null && var5.bb() && mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
                HudThemeColors.Pd = this;
            }
        }
    }

    private void q(PoseStack matrices, float x, float y, float w, float h, Color c) {
        if (!(w <= 0.0F) && !(h <= 0.0F)) {
            float var7 = 4.0F;
            float var8 = 3.0F;
            int var9 = c.getRGB();
            for (float var10 = 0.0F; var10 < w; var10 += var7 + var8) {
                float var11 = Math.min(var7, w - var10);
                mx.addon.render.RenderUtils.dH(matrices, x + var10, y, var11, 1.0F, var9);
                mx.addon.render.RenderUtils.dH(matrices, x + var10, y + h - 1.0F, var11, 1.0F, var9);
            }
            for (float var12 = 0.0F; var12 < h; var12 += var7 + var8) {
                float var13 = Math.min(var7, h - var12);
                mx.addon.render.RenderUtils.dH(matrices, x, y + var12, 1.0F, var13, var9);
                mx.addon.render.RenderUtils.dH(matrices, x + w - 1.0F, y + var12, 1.0F, var13, var9);
            }
        }
    }

    public PotionHudConfig() {
        this.e = 200;
        this.f = 74;
        this.c = MxAddon.l.af("potion_x", 0);
        this.d = MxAddon.l.af("potion_y", 50);
    }

    private static Object t(char var0) {
        return ((Object[]) a)[var0];
    }
}
