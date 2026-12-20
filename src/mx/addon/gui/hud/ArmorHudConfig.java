/*
 * [去混淆] 原类: a.a.a.b.c.d.i
 * [去混淆] 新类: mx.addon.gui.hud.ArmorHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.render.ColorGradientUtils;
import mx.addon.module.HudEditor;
import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class ArmorHudConfig extends mx.addon.gui.hud.HudPanelBase {

    static Object a;

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && mx.addon.module.Armor.kl.bb() && mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
            HudThemeColors.Pd = this;
        }
    }

    public ArmorHudConfig() {
        this.e = 80;
        this.f = 34;
        this.c = (int) MxAddon.l.ag("armor_x", 0.0F);
        this.d = (int) MxAddon.l.ag("armor_y", 200.0F);
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      a = new Object[] { "armor_x", "armor_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        PoseStack var4 = drawContext.pose();
        if (mx.addon.module.Armor.kl.bb()) {
            if (MxAddon.A.EC() && HudEditor.rD.bb()) {
                if (mx.addon.render.RenderUtils.eP()) {
                    mx.addon.render.RenderUtils.eR(var4, this.c, this.d, this.e, this.f);
                } else {
                    mx.addon.render.RenderUtils.dI(drawContext.pose(), this.c, this.d, this.e, this.f, new Color(0, 0, 0, 70));
                }
            }
            if (this.g.player == null) {
                return;
            }
            if (mx.addon.module.Armor.kl.km.u()) {
                this.c = this.g.getWindow().getScreenWidth() / 4 + 12;
                this.d = this.g.getWindow().getGuiScaledHeight() - this.f;
                if (this.g.player.isCreative()) {
                    this.d -= 25;
                } else if (this.g.player.isInLiquid() && this.g.player.getAirSupply() < this.g.player.getMaxAirSupply()) {
                    this.d -= 48;
                } else {
                    this.d -= 38;
                }
            }
            byte var5 = 0;
            for (ItemStack var7 : this.g.player.getInventory().armor) {
                var5 += 20;
                ItemStack var8 = mx.addon.render.ElytraRenderHelper.e(var7);
                if (!var7.isEmpty()) {
                    var4.pushPose();
                    int var9 = mx.addon.nativebridge.NativeBridge02.zo(var7);
                    int var10 = this.f / 2;
                    drawContext.renderItem(var8, this.c + this.e - var5, this.d + var10);
                    drawContext.renderItemDecorations(this.g.font, var8, this.c + this.e - var5, this.d + var10);
                    mx.addon.render.TextRenderer.zJ(drawContext, var9 + "%", this.c + this.e + 2 - var5, (float) (this.d + var10 - 9.0 / 4.0), ColorGradientUtils.a(new Color(196, 0, 0), new Color(0, 227, 0), var9 / 100.0F).getRGB(), 0.5F, true);
                    var4.popPose();
                }
            }
        }
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
