/*
 * [去混淆] 原类: a.a.a.b.c.d.k
 * [去混淆] 新类: mx.addon.gui.hud.RadarHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.module.Radar;
import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;

public class RadarHudConfig extends mx.addon.gui.hud.HudPanelBase {

    static Object a;

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && Radar.Th.bb()) {
            if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
                HudThemeColors.Pd = this;
            }
            this.e = Radar.Th.lh.Q();
            this.f = Radar.Th.lh.Q();
        }
    }

    public RadarHudConfig() {
        this.e = 50;
        this.f = 50;
        this.c = MxAddon.l.af("radar_x", 0);
        this.d = MxAddon.l.af("radar_y", 0);
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "radar_x", "radar_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
