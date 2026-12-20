/*
 * [去混淆] 原类: a.a.a.b.c.d.f
 * [去混淆] 新类: mx.addon.gui.hud.TotemHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.module.HudEditor;
import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.item.Items;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class TotemHudConfig extends mx.addon.gui.hud.HudPanelBase {

    static Object a;

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && mx.addon.module.Totem.kR.bb() && mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
            HudThemeColors.Pd = this;
        }
    }

    public TotemHudConfig() {
        this.e = 16;
        this.f = 16;
        this.c = MxAddon.l.af("totem_x", 0);
        this.d = MxAddon.l.af("totem_y", 150);
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "totem_x", "totem_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        PoseStack var4 = drawContext.pose();
        if (MxAddon.A.EC() && HudEditor.rD.bb()) {
            if (mx.addon.render.RenderUtils.eP()) {
                mx.addon.render.RenderUtils.eR(var4, this.c, this.d, this.e, this.f);
            } else {
                mx.addon.render.RenderUtils.dI(drawContext.pose(), this.c, this.d, this.e, this.f, new Color(0, 0, 0, 70));
            }
        }
        if (this.g.player != null) {
            if (mx.addon.module.Totem.kR.km.u()) {
                this.c = this.g.getWindow().getScreenWidth() / 4 - this.e / 2;
                this.d = this.g.getWindow().getGuiScaledHeight() - this.f;
                if (this.g.player.isCreative()) {
                    this.d -= 28;
                } else {
                    this.d -= 38;
                }
            }
            var4.pushPose();
            int var5 = mx.addon.nativebridge.NativeBridge03.yV(Items.TOTEM_OF_UNDYING);
            drawContext.renderItem(Items.TOTEM_OF_UNDYING.getDefaultInstance(), this.c + this.e - 16, this.d + this.f - 16);
            drawContext.renderItemDecorations(this.g.font, Items.TOTEM_OF_UNDYING.getDefaultInstance(), this.c + this.e - 16, this.d + this.f - 16);
            drawContext.drawString(this.g.font, String.valueOf(var5), this.c + this.e - 16 + 16 - this.g.font.width(String.valueOf(var5)) + 2, this.d + this.f - 16 + 16 - 9 + 2 + 2, new Color(255, 255, 255, 255).getRGB(), true);
            var4.popPose();
        }
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
