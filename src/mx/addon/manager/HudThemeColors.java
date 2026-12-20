/*
 * [去混淆] 原类: a.a.a.c.a.y
 * [去混淆] 新类: mx.addon.manager.HudThemeColors
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public class HudThemeColors implements mx.addon.render.MinecraftHolder {

    public final mx.addon.gui.hud.TurtleHudConfig OU;

    public final mx.addon.gui.hud.PlayerDollHudConfig Pb;

    public final mx.addon.gui.hud.TargetHudConfig OX;

    public final mx.addon.gui.hud.TotemHudConfig OT;

    private int Ph;

    public final mx.addon.gui.hud.ArmorHudConfig OS;

    public final mx.addon.gui.hud.RadarHudConfig OY;

    public final mx.addon.gui.hud.WatermarkHudConfig Pa;

    public final mx.addon.gui.hud.InventoryViewerHudConfig Pc;

    public final mx.addon.gui.hud.PlayerInfoHudConfig OW;

    public final mx.addon.gui.hud.HudKeybindConfig OV;

    private int Pf;

    private int Pe = 0;

    public final mx.addon.gui.hud.PotionHudConfig OZ;

    private int Pg;

    public static mx.addon.gui.hud.HudPanelBase Pd = null;

    public Color lU() {
        return mx.addon.module.ClickGui.lH().lU();
    }

    public void am() {
        if (mx.addon.module.HudEditor.rD.bb()) {
            this.OS.a(this.Pg, this.Ph);
            this.OT.a(this.Pg, this.Ph);
            this.OU.a(this.Pg, this.Ph);
            this.OV.a(this.Pg, this.Ph);
            this.OW.a(this.Pg, this.Ph);
            this.OX.a(this.Pg, this.Ph);
            this.OY.a(this.Pg, this.Ph);
            this.OZ.a(this.Pg, this.Ph);
            this.Pa.a(this.Pg, this.Ph);
            this.Pb.a(this.Pg, this.Ph);
            this.Pc.a(this.Pg, this.Ph);
        }
    }

    public boolean EC() {
        return Bh.screen instanceof mx.addon.gui.ClickGuiScreen;
    }

    public int Ez() {
        return this.Pg;
    }

    public int EA() {
        return this.Ph;
    }

    public HudThemeColors() {
        this.Pf = 0;
        this.OS = new mx.addon.gui.hud.ArmorHudConfig();
        this.OT = new mx.addon.gui.hud.TotemHudConfig();
        this.OU = new mx.addon.gui.hud.TurtleHudConfig();
        this.OV = new mx.addon.gui.hud.HudKeybindConfig();
        this.OW = new mx.addon.gui.hud.PlayerInfoHudConfig();
        this.OX = new mx.addon.gui.hud.TargetHudConfig();
        this.OY = new mx.addon.gui.hud.RadarHudConfig();
        this.OZ = new mx.addon.gui.hud.PotionHudConfig();
        this.Pa = new mx.addon.gui.hud.WatermarkHudConfig();
        this.Pb = new mx.addon.gui.hud.PlayerDollHudConfig();
        this.Pc = new mx.addon.gui.hud.InventoryViewerHudConfig();
    }

    public void EB(int x, int y, GuiGraphics drawContext, float tickDelta) {
        PoseStack var5 = drawContext.pose();
        boolean var6 = mx.addon.gui.ClickGuiScreen.z;
        this.Pg = x;
        this.Ph = y;
        if (!var6) {
            Pd = null;
        }
        if (Pd != null) {
            Pd.g(this.Pe - this.Pg, this.Pf - this.Ph);
        }
        this.Pe = this.Pg;
        this.Pf = this.Ph;
        RenderSystem.enableCull();
        var5.pushPose();
        this.OS.b(drawContext, tickDelta, this.lU());
        this.OT.b(drawContext, tickDelta, this.lU());
        this.OU.b(drawContext, tickDelta, this.lU());
        this.OV.b(drawContext, tickDelta, this.lU());
        this.OW.b(drawContext, tickDelta, this.lU());
        this.OX.b(drawContext, tickDelta, this.lU());
        this.OY.b(drawContext, tickDelta, this.lU());
        this.OZ.b(drawContext, tickDelta, this.lU());
        this.Pa.b(drawContext, tickDelta, this.lU());
        this.Pb.b(drawContext, tickDelta, this.lU());
        this.Pc.b(drawContext, tickDelta, this.lU());
        var5.popPose();
    }
}
