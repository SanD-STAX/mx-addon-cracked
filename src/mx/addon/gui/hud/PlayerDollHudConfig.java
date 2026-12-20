/*
 * [去混淆] 原类: a.a.a.b.c.d.g
 * [去混淆] 新类: mx.addon.gui.hud.PlayerDollHudConfig
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.hud;

import mx.addon.module.PlayerDoll;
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

public class PlayerDollHudConfig extends mx.addon.gui.hud.HudPanelBase {

    public static boolean q;

    static Object a;

    @Override
    public void b(GuiGraphics drawContext, float partialTicks, Color color) {
        if (PlayerDoll.UG.bb()) {
            PoseStack var4 = drawContext.pose();
            var4.pushPose();
            float var5 = mx.addon.module.ClickGui.lH().mk();
            if (var5 <= 0.001F) {
                var4.popPose();
            } else {
                mx.addon.render.RenderUtils.eW(var4, this.c, this.d, this.e, this.f, HudEditor.rD.rH.P(), var5);
                int var6 = Math.round(200.0F * var5);
                if (!mx.addon.render.RenderUtils.eP()) {
                    mx.addon.render.RenderUtils.dG(var4, this.c, this.d, this.e, this.f, new Color(0, 0, 0, 0), new Color(255, 255, 255, var6));
                }
                if (q && mx.addon.gui.ClickGuiScreen.z) {
                    int var7 = MxAddon.A.Ez();
                    int var8 = MxAddon.A.EA();
                    this.e = Math.max(40, var7 - this.c);
                    this.f = Math.max(70, var8 - this.d);
                } else {
                    q = false;
                }
                float var9 = this.c + this.e;
                float var10 = this.d + this.f;
                this.r(var4, var9 - 8.0F, var10, var9, var10 - 8.0F, var9, var10, new Color(255, 255, 255, var6));
                var4.popPose();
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

    @Override
    public void a(double mouseX, double mouseY) {
        if (PlayerDoll.UG.bb()) {
            if (HudThemeColors.Pd == null && mx.addon.gui.ClickGuiScreen.z) {
                if (mouseX >= this.c + this.e - 8 && mouseY >= this.d + this.f - 8 && mouseX <= this.c + this.e + 8 && mouseY <= this.d + this.f + 8) {
                    q = true;
                } else if (mouseX >= this.c && mouseX <= this.c + this.e && mouseY >= this.d && mouseY <= this.d + this.f) {
                    HudThemeColors.Pd = this;
                }
            }
        }
    }

    public PlayerDollHudConfig() {
        this.e = (int) MxAddon.l.ag("playerdoll_w", 70.0F);
        this.f = (int) MxAddon.l.ag("playerdoll_h", 130.0F);
        this.c = (int) MxAddon.l.ag("playerdoll_x", 50.0F);
        this.d = (int) MxAddon.l.ag("playerdoll_y", 50.0F);
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      a = new Object[] { "playerdoll_w", "playerdoll_h", "playerdoll_x", "playerdoll_y" };

        q = false;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
