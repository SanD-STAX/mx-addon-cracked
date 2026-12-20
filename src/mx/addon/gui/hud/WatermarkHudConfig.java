/*
 * [去混淆] 原类: a.a.a.b.c.d.a
 * [去混淆] 新类: mx.addon.gui.hud.WatermarkHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class WatermarkHudConfig extends mx.addon.gui.hud.HudPanelBase {

    static Object a;

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && mx.addon.module.WaterMark.F.bb() && mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
            HudThemeColors.Pd = this;
        }
    }

    public WatermarkHudConfig() {
        this.e = 80;
        this.f = 15;
        this.c = (int) MxAddon.l.ag("watermark_x", 10.0F);
        this.d = (int) MxAddon.l.ag("watermark_y", 10.0F);
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "watermark_x", "watermark_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
    }

    private static Object c(char var0) {
        return ((Object[]) a)[var0];
    }
}
