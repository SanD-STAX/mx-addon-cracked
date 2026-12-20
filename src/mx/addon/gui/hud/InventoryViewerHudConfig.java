/*
 * [去混淆] 原类: a.a.a.b.c.d.b
 * [去混淆] 新类: mx.addon.gui.hud.InventoryViewerHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class InventoryViewerHudConfig extends mx.addon.gui.hud.HudPanelBase {

    private static int a;

    static Object b;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      b = new Object[] { "inventoryviewer_x", "inventoryviewer_y" };

        a = 2;
    }

    private int e() {
        return this.d() ? 4 : 3;
    }

    private void f() {
        int var1 = this.c();
        this.e = 9 * var1 + 4;
        this.f = this.e() * var1 + 4;
    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        if (mx.addon.module.InventoryViewer.pX.bb()) {
            if (this.g.player != null) {
                this.f();
                int var4 = this.c();
                boolean var5 = this.d();
                PoseStack var6 = drawContext.pose();
                var6.pushPose();
                mx.addon.render.RenderUtils.eR(var6, this.c, this.d, this.e, this.f);
                int var7 = var5 ? 0 : 9;
                for (int var8 = var7; var8 < 36; var8++) {
                    int var9 = var8 % 9;
                    int var10;
                    if (var8 < 9) {
                        var10 = 3;
                    } else {
                        var10 = (var8 - 9) / 9;
                    }
                    int var11 = this.c + 2 + var9 * var4;
                    int var12 = this.d + 2 + var10 * var4;
                    if (mx.addon.module.InventoryViewer.pX.qb.u()) {
                        Color var13 = mx.addon.module.InventoryViewer.pX.qa.a();
                        drawContext.fill(var11, var12, var11 + var4 - 1, var12 + var4 - 1, var13.getRGB());
                    }
                    ItemStack var15 = this.g.player.getInventory().getItem(var8);
                    if (!var15.isEmpty()) {
                        float var14 = var4 / 18.0F;
                        var6.pushPose();
                        var6.translate(var11 + 1, var12 + 1, 0.0F);
                        var6.scale(var14, var14, 1.0F);
                        drawContext.renderItem(var15, 0, 0);
                        if (var14 >= 0.75F) {
                            drawContext.renderItemDecorations(this.g.font, var15, 0, 0);
                        }
                        var6.popPose();
                    }
                }
                var6.popPose();
            }
        }
    }

    public InventoryViewerHudConfig() {
        this.c = MxAddon.l.af("inventoryviewer_x", 150);
        this.d = MxAddon.l.af("inventoryviewer_y", 50);
        this.f();
    }

    private int c() {
        return mx.addon.module.InventoryViewer.pX == null ? 18 : Math.max(8, (int) mx.addon.module.InventoryViewer.pX.pZ.O());
    }

    private boolean d() {
        return mx.addon.module.InventoryViewer.pX != null && mx.addon.module.InventoryViewer.pX.pY.u();
    }

    @Override
    public void a(double mouseX, double mouseY) {
        this.f();
        if (mx.addon.module.InventoryViewer.pX.bb()) {
            if (HudThemeColors.Pd == null && mx.addon.gui.ClickGuiScreen.z) {
                if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f) {
                    HudThemeColors.Pd = this;
                }
            }
        }
    }

    private static Object g(char var0) {
        return ((Object[]) b)[var0];
    }
}
