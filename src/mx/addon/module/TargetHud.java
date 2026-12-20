/*
 * [去混淆] 原类: a.a.a.b.a.a.e.m
 * [去混淆] 新类: mx.addon.module.TargetHud
 * [去混淆] 真实模块名: TargetHud
 * [去混淆] 角色: HUD 分类模块类（真实模块名: TargetHud）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.io.IOException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import org.joml.Math;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TargetHud extends mx.addon.module.Module {

    private static Color GY;

    private final mx.addon.setting.DoubleSetting width;

    private final mx.addon.setting.DoubleSetting onBodyOffsetY;

    private final TargetHudBackAnimation GW;

    private final mx.addon.setting.ColorSetting text;

    private static Color Hg;

    private static TargetHudSmoothAnimation GU;

    private static Color GZ;

    private final mx.addon.setting.BooleanSetting pops;

    private final mx.addon.setting.DoubleSetting height;

    private float Hh;

    private final mx.addon.setting.BooleanSetting shadow;

    private static Color Hb;

    private float GO;

    private float Hi;

    private final mx.addon.math.CooldownTimer O;

    private static Color aT;

    private final mx.addon.setting.DoubleSetting scaleSpeed;

    private float Hj;

    private static Color Hc;

    private final mx.addon.setting.DoubleSetting onBodyDistance;

    private boolean GX;

    private static TargetHudSmoothAnimation GV;

    private final mx.addon.setting.DoubleSetting scaleNear;

    private final mx.addon.setting.ColorSetting health;

    private static Color Hf;

    public final mx.addon.setting.BooleanSetting onBody;

    private static Color Hd;

    private final mx.addon.setting.BooleanSetting customFont;

    private final mx.addon.setting.DoubleSetting scaleFar;

    public static TargetHud GF;

    public final mx.addon.setting.EnumSetting lt = this.bB(new mx.addon.setting.EnumSetting((String) "Style", TargetHudStyle.gH));

    private final mx.addon.setting.BooleanSetting absorption;

    private final mx.addon.setting.BooleanSetting distanceScale;

    private static Color aR;

    private final mx.addon.setting.DoubleSetting onBodyOffsetX;

    private static Color aX;

    private static Color Ha;

    private static Color He;

    public static boolean $skidonion$1605104883;

    private static Color yl(Color color, float amount) {
        if (amount <= 0.0F) {
            return color;
        } else {
            if (amount > 1.0F) {
                amount = 1.0F;
            }
            int var2 = Math.round(color.getRed() + (255 - color.getRed()) * amount);
            int var3 = Math.round(color.getGreen() + (255 - color.getGreen()) * amount);
            int var4 = Math.round(color.getBlue() + (255 - color.getBlue()) * amount);
            return new Color(var2, var3, var4, color.getAlpha());
        }
    }

    public int ys() {
        return this.lt.aq(TargetHudStyle.gH) ? Math.round(this.height.P()) : 50;
    }

    private static Color fu(Color color, float factor) {
        int var2 = Math.round(color.getAlpha() * java.lang.Math.min(1.0F, java.lang.Math.max(0.0F, factor)));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), java.lang.Math.max(0, java.lang.Math.min(255, var2)));
    }

    private float at(float current, float target, float durationMs, float tickDelta) {
        if (current < 0.0F) {
            return target;
        } else {
            float var5 = target - current;
            if (java.lang.Math.abs(var5) < 0.01F) {
                return target;
            } else {
                float var6 = java.lang.Math.max(tickDelta, 0.0F) * 50.0F;
                float var7 = java.lang.Math.min(1.0F, var6 / durationMs);
                var7 = (float) mx.addon.math.EasingFunction.CubicOut.f(var7);
                return current + var5 * var7;
            }
        }
    }

    public TargetHud() {
        super((String) "TargetHud", mx.addon.module.Category.HUD);
        this.customFont = this.bA(new mx.addon.setting.BooleanSetting((String) "CustomFont", true));
        this.health = this.by(new mx.addon.setting.ColorSetting((String) "Health", new Color(255, 0, 0, 200), () -> this.lt.aq(TargetHudStyle.gG)));
        this.text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(255, 255, 255, 255), () -> this.lt.aq(TargetHudStyle.gG)));
        this.onBody = this.bA(new mx.addon.setting.BooleanSetting((String) "OnBody", false)).B();
        this.onBodyDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "OnBodyDistance", 8, 1, 100, this.onBody::y));
        this.onBodyOffsetX = this.bz(new mx.addon.setting.DoubleSetting((String) "OnBodyOffsetX", 0.0, -300.0, 300.0, 1.0, this.onBody::y).Z((String) "水平偏移"));
        this.onBodyOffsetY = this.bz(new mx.addon.setting.DoubleSetting((String) "OnBodyOffsetY", 0.0, -300.0, 300.0, 1.0, this.onBody::y).Z((String) "垂直偏移"));
        this.distanceScale = this.bA(new mx.addon.setting.BooleanSetting((String) "DistanceScale", false, this.onBody::y).B().D((String) "距离缩放"));
        this.scaleNear = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleNear", 1.0, 0.3F, 2.0, 0.05F, () -> this.onBody.y() && this.distanceScale.u()).Z((String) "近处缩放"));
        this.scaleFar = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleFar", 0.65F, 0.3F, 2.0, 0.05F, () -> this.onBody.y() && this.distanceScale.u()).Z((String) "远处缩放"));
        this.scaleSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "ScaleSpeed", 0.25, 0.02F, 1.0, 0.01F, () -> this.onBody.y() && this.distanceScale.u()).Z((String) "缩放平滑"));
        this.GO = 1.0F;
        this.width = this.bz(new mx.addon.setting.DoubleSetting((String) "Width", 210, 120, 460, () -> this.lt.aq(TargetHudStyle.gH)).Z((String) "宽度"));
        this.height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 62, 40, 200, () -> this.lt.aq(TargetHudStyle.gH)).Z((String) "高度"));
        this.shadow = this.bA(new mx.addon.setting.BooleanSetting((String) "Shadow", true, () -> this.lt.aq(TargetHudStyle.gH)).D((String) "阴影"));
        this.pops = this.bA(new mx.addon.setting.BooleanSetting((String) "Pops", true, () -> this.lt.aq(TargetHudStyle.gH)).D((String) "图腾数"));
        this.absorption = this.bA(new mx.addon.setting.BooleanSetting((String) "Absorption", true, () -> this.lt.aq(TargetHudStyle.gH)).D((String) "吸收"));
        this.GW = new TargetHudBackAnimation();
        this.O = new mx.addon.math.CooldownTimer();
        this.GX = false;
        this.Hh = 20.0F;
        this.Hi = -1.0F;
        this.Hj = -1.0F;
        this.aU((String) "目标界面");
        this.lt.ap((String) "样式");
        GF = this;
    }

    private void yn(GuiGraphics drawContext, float x, float y, float width, float height, float radius, Color color) {
        if (!(width <= 0.5F)) {
            if (width >= height) {
                mx.addon.render.RenderUtils.fw(drawContext.pose(), x, y, width, height, radius, color);
            } else {
                mx.addon.render.RenderUtils.dO(drawContext.pose(), x + width / 2.0F, y + height / 2.0F, width / 2.0F, color, 24);
            }
        }
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (!bG()) {
            boolean var3 = Bh.screen instanceof ChatScreen || Bh.screen instanceof mx.addon.gui.ClickGuiScreen;
            Player var4 = mx.addon.gui.TargetSelector.a(var3);
            this.GX = var4 != null;
            if (var4 != null && Bh.player != null && !var4.isDeadOrDying() && !Bh.player.isDeadOrDying()) {
                drawContext.pose().pushPose();
                float var5 = -1.0F;
                float var6 = -1.0F;
                float var7 = Float.NaN;
                if (this.onBody.u() && var4.distanceTo(Bh.player) <= this.onBodyDistance.O()) {
                    double var8 = var4.xo + (var4.getX() - var4.xo) * mx.addon.render.WorldRenderHelper.Dz();
                    double var10 = var4.yo + (var4.getY() - var4.yo) * mx.addon.render.WorldRenderHelper.Dz();
                    double var12 = var4.zo + (var4.getZ() - var4.zo) * mx.addon.render.WorldRenderHelper.Dz();
                    Vec3 var14 = new Vec3(var8, var10 + var4.getBoundingBox().getYsize() + 0.3, var12);
                    var14 = mx.addon.render.TextRenderer.zP(new Vec3(var14.x, var14.y, var14.z));
                    if (var14.z > 0.0 && var14.z < 1.0) {
                        var7 = (float) var14.x;
                        var6 = (float) var14.y;
                    }
                }
                if (!this.onBody.u()) {
                    var5 = MxAddon.A.OX.h();
                    var6 = MxAddon.A.OX.i();
                } else if (!Float.isNaN(var7)) {
                    var5 = var7;
                }
                if (var5 != -1.0F && var6 != -1.0F) {
                    if (this.onBody.u()) {
                        var5 += this.onBodyOffsetX.P();
                        var6 += this.onBodyOffsetY.P();
                    }
                    this.yj(var4, tickDelta);
                    float var15 = var4.hurtTime / 8.0F;
                    GV.c(var15);
                    double var16 = var4.getHealth() + var4.getAbsorptionAmount();
                    GU.c(var16);
                    double var18 = GU.d();
                    String var20 = (String) "0";
                    if (MxAddon.o.sG.containsKey(var4.getName().getString())) {
                        var20 = String.valueOf(MxAddon.o.sG.get(var4.getName().getString()));
                    }
                    this.Hh = this.at(this.Hh, Math.max(0.0F, var4.getHealth()), 200.0F, tickDelta);
                    if (this.lt.aq(TargetHudStyle.gH)) {
                        this.ym(drawContext, var4, var5, var6, tickDelta, var20, this.onBody.u());
                    } else {
                        this.yk(drawContext, var4, var5, var6, var18, var20, this.onBody.u());
                    }
                    drawContext.pose().popPose();
                }
            }
        }
    }

    private void yj(Player target, float tickDelta) {
        float var3 = 1.0F;
        if (this.onBody.u() && this.distanceScale.u()) {
            float var4 = this.onBodyDistance.P();
            float var5 = this.scaleNear.P();
            float var6 = this.scaleFar.P();
            if (var4 > 0.01F) {
                float var7 = target.distanceTo(Bh.player) / var4;
                if (var7 < 0.0F) {
                    var7 = 0.0F;
                }
                if (var7 > 1.0F) {
                    var7 = 1.0F;
                }
                var3 = var5 + (var6 - var5) * var7;
            }
        }
        float var8 = Math.min(1.0F, Math.max(0.01F, this.scaleSpeed.P()));
        this.GO = this.at(this.GO, var3, 1000.0F / (var8 * 60.0F), tickDelta);
    }

    public void yt(int width, int height) {
        if (this.lt.aq(TargetHudStyle.gH)) {
            this.width.R(Mth.clamp(width, (int) this.width.S(), (int) this.width.T()));
            this.height.R(Mth.clamp(height, (int) this.height.S(), (int) this.height.T()));
        }
    }

    public int yr() {
        return this.lt.aq(TargetHudStyle.gH) ? Math.round(this.width.P()) : 150;
    }

    private String yp(Player target) {
        long var2 = MxAddon.g.iy(target);
        return var2 <= 0L ? (String) "" : var2 / 20L + "s";
    }

    private void yq(GuiGraphics drawContext, Player target, String pops, float textX, float y, float lineH, float maxWidth) {
        String var9 = String.format((String) "%.1fm", Bh.player.distanceTo(target));
        mx.addon.render.text.FontRegistry.a.c(drawContext.pose(), var9, textX, y, Hf.getRGB());
        float var8 = textX + mx.addon.render.text.FontRegistry.a.k(var9);
        if (this.pops.u() && !pops.isEmpty()) {
            String var10 = "  ·  " + pops + " pops";
            if (var8 + mx.addon.render.text.FontRegistry.a.k(var10) <= textX + maxWidth) {
                mx.addon.render.text.FontRegistry.a.c(drawContext.pose(), var10, var8, y, Hg.getRGB());
            }
        }
    }

    private void ym(GuiGraphics drawContext, Player target, float posX, float posY, float tickDelta, String pops, boolean centerOnBody) {
        boolean var8 = mx.addon.render.RenderUtils.eP();
        float var9 = (float) GV.d();
        if (var9 < 0.0F) {
            var9 = 0.0F;
        }
        if (var9 > 1.0F) {
            var9 = 1.0F;
        }
        Color var10 = yl(Hb, var9 * 0.18F);
        float var11 = this.width.P();
        float var12 = this.height.P();
        if (this.Hi < 0.0F) {
            this.Hi = var11;
            this.Hj = var12;
        } else {
            this.Hi = this.at(this.Hi, var11, 160.0F, tickDelta);
            this.Hj = this.at(this.Hj, var12, 160.0F, tickDelta);
        }
        float var13 = this.Hi * this.GO;
        float var14 = this.Hj * this.GO;
        if (centerOnBody) {
            posX -= var13 / 2.0F;
        }
        float var15 = 16.0F * (var14 / 62.0F);
        if (var15 > 20.0F) {
            var15 = 20.0F;
        }
        if (var15 < 10.0F) {
            var15 = 10.0F;
        }
        float var16 = 12.0F * (var14 / 62.0F);
        if (var16 < 8.0F) {
            var16 = 8.0F;
        }
        if (var16 > 16.0F) {
            var16 = 16.0F;
        }
        float var17 = 6.0F;
        float var18 = posX + var16;
        float var19 = var13 - var16 * 2.0F;
        float var20 = posY + var14 - var16 - 6.0F;
        float var21 = 3.0F;
        float var22 = var20 - 4.0F - (posY + var16);
        float var23 = java.lang.Math.min(var22, var14 - var16 * 2.0F);
        if (var23 < 12.0F) {
            var23 = 12.0F;
        }
        if (var23 > 64.0F) {
            var23 = 64.0F;
        }
        if (var8) {
            mx.addon.render.RenderUtils.eu(drawContext.pose(), posX, posY, var13, var14, var15, 0.28F);
        } else {
            if (this.shadow.u()) {
                mx.addon.render.RenderUtils.ed(drawContext.pose(), posX, posY, var13, var14, var15, 11.0F, GY, 0.0F, 3.0F);
            }
            mx.addon.render.RenderUtils.fw(drawContext.pose(), posX, posY, var13, var14, var15, aR);
            mx.addon.render.RenderUtils.dV(drawContext.pose(), posX, posY, var13, var14, var15, fu(aT, 0.55F), 10, 1.0F);
        }
        float var24 = posX + var16;
        float var25 = posY + var16;
        this.yo(drawContext, target, var24, var25, var23, var9);
        String var26 = target.getName().getString();
        float var27 = var24 + var23 + 10.0F;
        float var28 = posX + var13 - var16;
        float var29 = Math.max(target.getMaxHealth(), 1.0F);
        float var30 = target.getAbsorptionAmount();
        String var31 = Math.round(this.Hh + var30) + " HP";
        float var32 = mx.addon.render.text.FontRegistry.a.k(var31);
        String var33 = this.yp(target);
        float var34 = var33.isEmpty() ? 0.0F : mx.addon.render.text.FontRegistry.a.k(var33);
        float var35 = mx.addon.render.text.FontRegistry.a.l();
        float var36 = var35 * 2.0F + 1.0F;
        float var37 = var20 - 6.0F;
        float var38 = posY + var16 + (var37 - (posY + var16) - var36) / 2.0F - 1.0F;
        boolean var39 = Math.abs(this.GO - 1.0F) > 0.001F;
        if (var39) {
            drawContext.pose().pushPose();
            drawContext.pose().translate(var27, var38, 0.0F);
            drawContext.pose().scale(this.GO, this.GO, 1.0F);
            drawContext.pose().translate(-var27, -var38, 0.0F);
        }
        Color var40 = var8 ? mx.addon.render.ColorMultiplier.h : GZ;
        Color var41 = var8 ? mx.addon.render.ColorMultiplier.i : Ha;
        Color var42 = var8 ? mx.addon.render.ColorMultiplier.k : Hd;
        float var43 = java.lang.Math.max(10.0F, var28 - var32 - 8.0F - var27);
        mx.addon.render.text.FontRegistry.a.c(drawContext.pose(), mx.addon.render.text.FontRegistry.a.q(var26, var43 + 1.0F), var27, var38, var40.getRGB());
        if (var34 > 0.0F) {
            float var44 = var28 - var32 - 8.0F;
            float var45 = java.lang.Math.min(mx.addon.render.text.FontRegistry.a.k(var26), var43 * 0.6F);
            float var46 = var44 - (var27 + var45) - 6.0F;
            if (var46 >= var34) {
                mx.addon.render.text.FontRegistry.a.c(drawContext.pose(), var33, var44 - var34, var38, var42.getRGB());
            }
        }
        mx.addon.render.text.FontRegistry.a.c(drawContext.pose(), var31, var28 - var32, var38, He.getRGB());
        this.yq(drawContext, target, pops, var27, var38 + var35 + 1.0F, var35, java.lang.Math.max(10.0F, var28 - var27));
        if (var39) {
            drawContext.pose().popPose();
        }
        mx.addon.render.RenderUtils.fw(drawContext.pose(), var18, var20, var19, 6.0F, var21, var8 ? mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.i, 0.18F) : aX);
        float var49 = java.lang.Math.max(0.0F, java.lang.Math.min(1.0F, this.Hh / var29));
        float var50 = var19 * var49;
        this.yn(drawContext, var18, var20, var50, 6.0F, var21, var10);
        if (this.absorption.u() && var30 > 0.0F) {
            float var51 = (float) java.lang.Math.min(1.0, (double) (var30 / var29));
            float var47 = var18 + var50;
            float var48 = java.lang.Math.min(var19 - var50, var19 * var51);
            if (var48 > 0.5F) {
                this.yn(drawContext, var47, var20, var48, 6.0F, var21, Hc);
            }
        }
    }

    private int oO(String s) {
        return this.customFont.u() ? (int) mx.addon.render.text.FontRegistry.a.k(s) : Bh.font.width(s);
    }

    private int lj() {
        return this.customFont.u() ? (int) mx.addon.render.text.FontRegistry.a.l() : 9;
    }

    public Player wa() throws IOException {
        float var1 = 1000000.0F;
        Player var2 = null;
        for (Player var4 : Bh.level.players()) {
            if (var4.distanceTo(Bh.player) < var1 && !var4.isDeadOrDying() && var4 != Bh.player && !MxAddon.p.au(var4)) {
                var1 = var4.distanceTo(Bh.player);
                var2 = var4;
            }
        }
        return var2;
    }

    static {
        NativeLoader.___(260, TargetHud.class);
        NativeRegistration.___260_230(TargetHud.class);
    }

    private void yk(GuiGraphics drawContext, Player target, float posX, float posY, double health, String pops, boolean centerOnBody) {
        String var9 = "Name: " + target.getName().getString();
        String var10 = "HP: " + Math.round(health);
        String var11 = "Pops: " + pops;
        float var12 = (float) Math.max(Math.max(Math.max(this.oO(var9), this.oO(target.getName().getString())), health * 100.0 / 36.0 + this.oO(var10)), Math.max(this.oO(var11), this.oO(pops))) + 20.0F;
        float var13 = var12 + 50.0F;
        if (centerOnBody) {
            posX -= var13 / 2.0F;
        }
        boolean var14 = Math.abs(this.GO - 1.0F) > 0.001F;
        if (var14) {
            drawContext.pose().pushPose();
            drawContext.pose().translate(posX, posY, 0.0F);
            drawContext.pose().scale(this.GO, this.GO, 1.0F);
            drawContext.pose().translate(-posX, -posY, 0.0F);
        }
        mx.addon.render.RenderUtils.eR(drawContext.pose(), posX, posY, var13, 55.0F);
        RenderSystem.setShaderColor(1.0F, (float) (1.0 - GV.d()), (float) (1.0 - GV.d()), 1.0F);
        drawContext.blit(((AbstractClientPlayer) target).getSkin().texture(), (int) (posX + GV.d()) + 5, (int) (posY + GV.d()) + 5, (int) (44.0 - GV.d() * 2.0), (int) (44.0 - GV.d() * 2.0), 8.0F, 8.0F, 8, 8, 64, 64);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        mx.addon.render.TextRenderer.zL(drawContext, var9, posX + 54.0F, posY + 5.0F, this.text.a().getRGB(), this.customFont.u());
        mx.addon.render.TextRenderer.zL(drawContext, var10, posX + 54.0F, posY + 33.0F, this.text.a().getRGB(), this.customFont.u());
        mx.addon.render.TextRenderer.zL(drawContext, var11, posX + 87.0F, posY + 33.0F, this.text.a().getRGB(), this.customFont.u());
        mx.addon.render.RenderUtils.fx(drawContext.pose(), this.health.a(), posX + 55.0F, posY + (55 - this.lj()) / 3.0 + 4.0, posX + 70.0F + health * 100.0 / 36.0, posY + (55 - this.lj()) / 3.0 + this.lj() + 4.0, mx.addon.module.HudEditor.rD.rH.O(), 4.0);
        if (var14) {
            drawContext.pose().popPose();
        }
    }

    private void yo(GuiGraphics drawContext, Player target, float x, float y, float size, float hurt) {
        if (target instanceof AbstractClientPlayer var7) {
            float var8 = 1.0F - java.lang.Math.min(1.0F, java.lang.Math.max(0.0F, hurt)) * 0.45F;
            RenderSystem.setShaderColor(1.0F, var8, var8, 1.0F);
            try {
                drawContext.blit(var7.getSkin().texture(), (int) x, (int) y, (int) size, (int) size, 8.0F, 8.0F, 8, 8, 64, 64);
            } catch (Exception var13) {
            } finally {
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
        }
    }

    @Override
    public void am() {
        GU.a();
        GV.a();
        this.GW.b(this.GX);
    }

    @Override
    public void z() {
        this.GX = false;
        this.O.a();
        mx.addon.gui.TargetSelector.b();
    }

    @Override
    public void v() {
        this.GX = false;
        this.O.a();
        mx.addon.gui.TargetSelector.b();
    }

    private static native Object yu(char var0);
}
