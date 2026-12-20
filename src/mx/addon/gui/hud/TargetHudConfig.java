/*
 * [去混淆] 原类: a.a.a.b.c.d.e
 * [去混淆] 新类: mx.addon.gui.hud.TargetHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.module.TargetHud;
import mx.addon.module.HudEditor;
import mx.addon.manager.HudThemeColors;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;

public class TargetHudConfig extends mx.addon.gui.hud.HudPanelBase {

    private static int r;

    private static int s;

    public static boolean q;

    static Object t;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      t = new Object[] { "targethud_x", "targethud_y" };

        s = 40;
        r = 120;
        q = false;
    }

    private float p(String s) {
        return mx.addon.render.text.FontRegistry.a.k(s);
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

    public TargetHudConfig() {
        this.e = 150;
        this.f = 50;
        this.c = (int) MxAddon.l.ag("targethud_x", 50.0F);
        this.d = (int) MxAddon.l.ag("targethud_y", 100.0F);
    }

    @Override
    public void a(double mouseX, double mouseY) {
        if (HudThemeColors.Pd == null && mx.addon.gui.ClickGuiScreen.z) {
            if (TargetHud.GF != null && TargetHud.GF.bb()) {
                if (mouseX >= this.c + this.e - 8 && mouseY >= this.d + this.f - 8 && mouseX <= this.c + this.e + 8 && mouseY <= this.d + this.f + 8) {
                    q = true;
                } else if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f) {
                    HudThemeColors.Pd = this;
                }
            }
        }
    }

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        TargetHud var4 = TargetHud.GF;
        if (var4 != null && var4.bb()) {
            this.e = Math.max(1, var4.yr());
            this.f = Math.max(1, var4.ys());
            if (MxAddon.A.EC() && HudEditor.rD.bb()) {
                PoseStack var5 = drawContext.pose();
                float var6 = mx.addon.module.ClickGui.lH().mk();
                if (!(var6 <= 0.001F)) {
                    int var7 = Math.round(170.0F * var6);
                    if (q && mx.addon.gui.ClickGuiScreen.z) {
                        int var8 = MxAddon.A.Ez();
                        int var9 = MxAddon.A.EA();
                        int var10 = Math.max(120, var8 - this.c);
                        int var11 = Math.max(40, var9 - this.d);
                        var4.yt(var10, var11);
                        this.e = var10;
                        this.f = var11;
                    } else {
                        q = false;
                    }
                    boolean var13 = mx.addon.render.RenderUtils.eP();
                    if (var13) {
                        if (HudThemeColors.Pd == this || q) {
                            mx.addon.render.RenderUtils.dV(var5, this.c, this.d, this.e, this.f, 6.0F, new Color(220, 230, 242, Math.round(45.0F * var6)), 12, 0.8F);
                        }
                    } else {
                        mx.addon.render.RenderUtils.dI(var5, this.c, this.d, this.e, this.f, new Color(0, 0, 0, 55));
                        this.q(var5, this.c, this.d, this.e, this.f, new Color(255, 255, 255, Math.round(90.0F * var6)));
                        if (HudThemeColors.Pd == this || q) {
                            mx.addon.render.RenderUtils.dV(var5, this.c, this.d, this.e, this.f, 6.0F, new Color(255, 255, 255, 160), 12, 1.2F);
                        }
                    }
                    float var14 = this.c + this.e;
                    float var15 = this.d + this.f;
                    Color var16 = var13 ? new Color(220, 230, 242, Math.round((q ? 160 : 100) * var6)) : new Color(255, 255, 255, q ? var7 + 60 : var7);
                    this.r(var5, var14 - 10.0F, var15, var14, var15 - 10.0F, var14, var15, var16);
                    if (q) {
                        String var12 = this.e + " x " + this.f;
                        if (var13) {
                            mx.addon.render.RenderUtils.eR(var5, this.c, this.d - 12, Math.round(this.p(var12)) + 8, 11.0F);
                        } else {
                            mx.addon.render.RenderUtils.dI(var5, this.c, this.d - 12, Math.round(this.p(var12)) + 8, 11.0F, new Color(0, 0, 0, 140));
                        }
                        mx.addon.render.text.FontRegistry.a.c(var5, var12, this.c + 4, this.d - 10, new Color(255, 255, 255, 235).getRGB());
                    }
                }
            }
        }
    }

    private void r(PoseStack matrices, float x1, float y1, float x2, float y2, float x3, float y3, Color c) {
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var9 = Tesselator.getInstance().begin(Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
        var9.addVertex(matrices.last().pose(), x1, y1, 0.0F).setColor(c.getRGB());
        var9.addVertex(matrices.last().pose(), x2, y2, 0.0F).setColor(c.getRGB());
        var9.addVertex(matrices.last().pose(), x3, y3, 0.0F).setColor(c.getRGB());
        BufferUploader.drawWithShader(var9.buildOrThrow());
        RenderSystem.disableBlend();
    }

    private static Object s(char var0) {
        return ((Object[]) t)[var0];
    }
}
