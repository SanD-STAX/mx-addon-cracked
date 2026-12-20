/*
 * [去混淆] 原类: a.a.a.b.c.d.d
 * [去混淆] 新类: mx.addon.gui.hud.HudKeybindConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.render.TextRenderer;
import mx.addon.module.InGameHud;
import mx.addon.manager.HudThemeColors;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class HudKeybindConfig extends mx.addon.gui.hud.HudPanelBase {

    private final KeyMapping k;

    private final KeyMapping j;

    boolean n;

    int m;

    int l = 0;

    mx.addon.module.Category[] o;

    ArrayList p;

    private final KeyMapping i;

    private final KeyMapping h;

    static Object q;

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && InGameHud.Sm.bb()) {
            if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f && mx.addon.gui.ClickGuiScreen.z) {
                HudThemeColors.Pd = this;
            }
            if (this.h.isDown()) {
                if (!this.n) {
                    if (this.l == 0) {
                        this.l = this.o.length - 1;
                    } else {
                        this.l--;
                    }
                } else if (this.m == 0) {
                    this.m = this.p.size() - 1;
                } else {
                    this.m--;
                }
                this.h.setDown(false);
            } else if (this.i.isDown()) {
                if (!this.n) {
                    this.l = (this.l + 1) % this.o.length;
                } else {
                    this.m = (this.m + 1) % this.p.size();
                }
                this.i.setDown(false);
            } else if (this.k.isDown()) {
                if (!this.n && this.c != -this.e) {
                    this.n = true;
                    if (this.p.isEmpty()) {
                        for (mx.addon.module.Module var6 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
                            if (var6.aZ() == this.o[this.l]) {
                                this.p.add(var6);
                            }
                        }
                    }
                } else {
                    ((mx.addon.module.Module) this.p.get(this.m)).bd();
                }
                this.k.setDown(false);
            } else if (this.j.isDown()) {
                if (this.n) {
                    this.m = 0;
                    this.p.clear();
                    this.n = false;
                }
                this.j.setDown(false);
            }
        }
    }

    public HudKeybindConfig() {
        this.m = 0;
        this.n = false;
        this.p = new ArrayList();
        this.h = new KeyMapping("key.tabup", 265, "key.categories.aoba");
        this.i = new KeyMapping("key.tabdown", 264, "key.categories.aoba");
        this.j = new KeyMapping("key.tableft", 263, "key.categories.aoba");
        this.k = new KeyMapping("key.tabright", 262, "key.categories.aoba");
        this.o = mx.addon.module.Category.values();
        this.c = MxAddon.l.af("ingamehud_x", 0);
        this.d = MxAddon.l.af("ingamehud_y", 30);
        this.e = 150;
        this.f = 30;
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      q = new Object[] { "key.tabup", "key.categories.aoba", "key.tabdown", "key.tableft", "key.tabright", "ingamehud_x", "ingamehud_y" };

    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        PoseStack var4 = drawContext.pose();
        var4.pushPose();
        if (InGameHud.Sm.bb()) {
            mx.addon.render.RenderUtils.eh(var4, this.c, this.d, this.e, this.f * this.o.length, new Color(30, 30, 30), 0.4F);
            for (int var5 = 0; var5 < this.o.length; var5++) {
                if (this.l == var5) {
                    mx.addon.render.TextRenderer.zK(drawContext, "> §f" + this.o[var5].name(), this.c + 8, this.d + this.f * var5 + 8, color.getRGB());
                } else {
                    mx.addon.render.TextRenderer.zK(drawContext, this.o[var5].name(), this.c + 8, this.d + this.f * var5 + 8, 16777215);
                }
            }
            if (this.n) {
                mx.addon.render.RenderUtils.eh(var4, this.c + this.e, this.d + this.f * this.l, 165.0F, this.f * this.p.size(), new Color(30, 30, 30), 0.4F);
                for (int var6 = 0; var6 < this.p.size(); var6++) {
                    if (this.m == var6) {
                        if (((mx.addon.module.Module) this.p.get(var6)).bb()) {
                            mx.addon.render.TextRenderer.zK(drawContext, "> " + ((mx.addon.module.Module) this.p.get(var6)).gR(), this.c + this.e + 5, this.d + var6 * this.f + this.l * this.f + 8, color.getRGB());
                        } else {
                            mx.addon.render.TextRenderer.zK(drawContext, "> §f" + ((mx.addon.module.Module) this.p.get(var6)).gR(), this.c + this.e + 5, this.d + var6 * this.f + this.l * this.f + 8, color.getRGB());
                        }
                    } else {
                        mx.addon.render.TextRenderer.zK(drawContext, ((mx.addon.module.Module) this.p.get(var6)).gR(), this.c + this.e + 5, this.d + var6 * this.f + this.l * this.f + 8, ((mx.addon.module.Module) this.p.get(var6)).bb() ? color.getRGB() : 16777215);
                    }
                }
            }
        }
        var4.popPose();
    }

    private static Object a(char var0) {
        return ((Object[]) q)[var0];
    }
}
