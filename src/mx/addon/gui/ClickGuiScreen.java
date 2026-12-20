/*
 * [去混淆] 原类: a.a.a.b.c.i
 * [去混淆] 新类: mx.addon.gui.ClickGuiScreen
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import mx.addon.math.InterpolationUtils;
import mx.addon.module.SnowShape;
import mx.addon.module.ClientSetting;
import mx.addon.module.ClickGui;
import mx.addon.module.ClickGuiColorMode;
import mx.addon.module.HudEditor;
import mx.addon.module.BlurType;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.stream.Stream;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.blaze3d.vertex.PoseStack;

public class ClickGuiScreen extends Screen {

    private float r;

    private float q;

    private final Random u;

    private float o;

    public static boolean z;

    private static ClickGuiScreen m;

    private String x;

    private float C;

    private boolean y;

    private float s;

    private boolean t;

    private float B;

    private float A;

    private final ArrayList v;

    private final ArrayList<mx.addon.gui.setting.SettingsPanel> n = new ArrayList<>();

    private float p;

    private final mx.addon.gui.setting.SearchSettingWidget w;

    static Object D;

    private void p() {
        m = this;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int releaseButton) {
        if (releaseButton == 0) {
            z = false;
        }
        if (ClickGui.lH().md() && ClickGuiController.a().b() && ClickGuiController.a().E((int) mouseX, (int) mouseY, releaseButton)) {
            return super.mouseReleased(mouseX, mouseY, releaseButton);
        } else {
            boolean var6 = ClickGui.lH().mc();
            this.s().forEach(components -> components.oa(var6 ? this.w(mouseX) : (int) mouseX, var6 ? this.x(mouseY) : (int) mouseY, releaseButton));
            return super.mouseReleased(mouseX, mouseY, releaseButton);
        }
    }

    public boolean isPauseScreen() {
        return false;
    }

    public static ClickGuiScreen o() {
        if (m == null) {
            m = new ClickGuiScreen();
        }
        return m;
    }

    public void q(boolean layoutCorrected) {
        this.t = layoutCorrected;
    }

    private int x(double y) {
        return (int) Math.round(this.C + (y - this.C) / this.A);
    }

    public static boolean n() {
        return m != null;
    }

    private boolean r() {
        return mx.addon.module.HudEditor.rD != null && mx.addon.module.HudEditor.rD.bb();
    }

    private GuiParticle H(int w, int h, boolean randomY) {
        float var4 = this.u.nextInt(Math.max(1, w));
        float var5 = randomY ? this.u.nextInt(Math.max(1, h)) : -5.0F - this.u.nextFloat() * 20.0F;
        float var6 = this.u.nextFloat() * (float) (Math.PI * 2);
        float var7 = 10.0F + this.u.nextFloat() * 40.0F;
        float var8 = 0.55F + this.u.nextFloat() * 1.05F;
        float var9 = 0.6F + this.u.nextFloat() * 1.2F;
        return new GuiParticle(var4, var5, var6, var7, var8, var9);
    }

    private void D(GuiGraphics context, int panelX, int panelY, int panelW, int panelH) {
        if (panelW > 0 && panelH > 0) {
            float var6 = (float) ClickGui.lH().mj();
            if (!(var6 <= 0.01F)) {
                float var7 = 0.75F + 0.25F * (float) Math.sin(System.currentTimeMillis() / 900.0);
                byte var8 = 14;
                float var9 = (float) System.currentTimeMillis() / 100.0F % var8;
                int var10 = (int) (26.0F * var7 * var6);
                var10 = Math.max(0, Math.min(255, var10));
                int var11 = new Color(0, 229, 255, var10).getRGB();
                for (float var12 = panelX - var9; var12 < panelX + panelW; var12 += var8) {
                    mx.addon.render.RenderUtils.dF(context.pose(), var12, panelY, var12, panelY + panelH, var11);
                }
                for (float var24 = panelY - var9; var24 < panelY + panelH; var24 += var8) {
                    mx.addon.render.RenderUtils.dF(context.pose(), panelX, var24, panelX + panelW, var24, var11);
                }
                int var25 = (int) (70.0F * var6);
                var25 = Math.max(0, Math.min(255, var25));
                float var13 = panelY + (float) System.currentTimeMillis() / 12.0F % panelH;
                mx.addon.render.RenderUtils.dF(context.pose(), panelX, var13, panelX + panelW, var13, new Color(0, 229, 255, var25).getRGB());
                int var14 = (int) (140.0F * var7 * var6);
                var14 = Math.max(0, Math.min(255, var14));
                int var15 = new Color(0, 229, 255, var14).getRGB();
                float var16 = panelX + panelW / 2.0F + this.o * 2.0F;
                float var17 = panelY + panelH / 2.0F + this.p * 2.0F;
                mx.addon.render.RenderUtils.dF(context.pose(), var16 - 8.0F, var17, var16 + 8.0F, var17, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var16, var17 - 8.0F, var16, var17 + 8.0F, var15);
                byte var18 = 6;
                float var19 = panelX;
                float var20 = panelY;
                float var21 = panelX + panelW;
                float var22 = panelY + panelH;
                mx.addon.render.RenderUtils.dF(context.pose(), var19, var20, var19 + var18, var20, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var19, var20, var19, var20 + var18, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var21 - var18, var20, var21, var20, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var21, var20, var21, var20 + var18, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var19, var22 - var18, var19, var22, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var19, var22, var19 + var18, var22, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var21 - var18, var22, var21, var22, var15);
                mx.addon.render.RenderUtils.dF(context.pose(), var21, var22 - var18, var21, var22, var15);
            }
        }
    }

    public ClickGuiScreen() {
        super(Component.literal("MX"));
        this.t = true;
        this.u = new Random();
        this.v = new ArrayList();
        this.w = new mx.addon.gui.setting.SearchSettingWidget();
        this.x = "";
        this.y = false;
        this.A = 1.0F;
        this.p();
        this.v();
    }

    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    private void y() {
        boolean var1 = ClickGui.lH().mc();
        int var2 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth();
        this.w.uu(var2 / 2.0F, var1 ? 10.0F : 2.0F);
        this.w.sA(var1 ? 26 : 20);
        if (var1) {
            this.w.sz(Math.max(1, Math.min(240, var2 - 24)));
        }
    }

    public void u(mx.addon.module.Module module) {
        for (mx.addon.gui.setting.SettingsPanel var3 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (this.A())) {
            for (mx.addon.gui.setting.EnumSettingWidget var5 : (java.lang.Iterable<mx.addon.gui.setting.EnumSettingWidget>) (var3.sH())) {
                if (var5.KN() == module) {
                    var5.KB();
                }
            }
        }
    }

    private void B() {
        String var1 = this.x.toLowerCase();
        for (mx.addon.gui.setting.SettingsPanel var3 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (this.n)) {
            boolean var4 = false;
            for (mx.addon.gui.setting.EnumSettingWidget var6 : (java.lang.Iterable<mx.addon.gui.setting.EnumSettingWidget>) (var3.sH())) {
                if (!var1.isEmpty() && !var6.KN().gR().toLowerCase().contains(var1) && !var6.KN().aX().contains(var1)) {
                    var6.sE(true);
                    var6.sG();
                } else {
                    var6.sE(false);
                    var4 = true;
                }
            }
            boolean var7 = var3.sD();
            var3.sE(!var4);
            if (!var1.isEmpty() && !var4) {
                var3.sG();
            } else if (var1.isEmpty() && var7) {
                var3.sG();
            }
        }
    }

    private void v() {
        this.n.clear();
        int var1 = ClickGui.lH() != null ? ClickGui.lH().lB.Q() : 101;
        int var2 = ClickGui.lH() != null ? ClickGui.lH().lA.Q() : 93;
        int var3 = Math.max(var1, var2);
        int var4 = var3 + ClickGui.lH().mg();
        int var5 = mx.addon.module.Category.values().length;
        int var6 = 10;
        int var7 = 4;
        if (mx.addon.render.MinecraftHolder.Bh != null && mx.addon.render.MinecraftHolder.Bh.getWindow() != null) {
            int var8 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth();
            int var9 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight();
            int var10 = var5 * var3 + (var5 - 1) * ClickGui.lH().mg();
            var6 = Math.round(((float) var8 - var10) / 2.0F);
            var7 = Math.round(var9 / 6.0F);
            this.t = true;
        }
        int var14 = Math.round(((float) var3 - var2) / 2.0F);
        int var15 = var6 - var4;
        for (mx.addon.module.Category var13 : mx.addon.module.Category.values()) {
            var15 += var4;
            this.n.add(new CategoryPanel(this, var13.toString(), var13, var15 + var14, var7, true, var13));
        }
        this.n.forEach(components -> components.sH().sort(Comparator.comparing(mx.addon.module.NamedObject::gR)));
        this.w.CY();
    }

    private void F(GuiGraphics context) {
        ClickGui var2 = ClickGui.lH();
        if (var2 != null && var2.lZ.u()) {
            float var3 = (float) var2.mj();
            if (!(var3 <= 0.01F)) {
                int var4 = context.guiWidth();
                int var5 = context.guiHeight();
                int var6 = Math.max(0, var2.mb.Q());
                while (this.v.size() < var6) {
                    this.v.add(this.H(var4, var5, true));
                }
                while (this.v.size() > var6) {
                    this.v.removeLast();
                }
                float var7 = mx.addon.math.InterpolationUtils.uU();
                if (var7 <= 0.0F) {
                    var7 = 0.016F;
                }
                float var8 = var2.mc.P();
                float var9 = var2.md.P();
                float var10 = var2.mf.P();
                int var11 = (int) Math.round((double) var2.me.Q() * var3);
                var11 = Math.max(0, Math.min(255, var11));
                Color var12 = new Color(255, 255, 255, var11);
                for (int var13 = 0; var13 < this.v.size(); var13++) {
                    GuiParticle var14 = (GuiParticle) this.v.get(var13);
                    var14.b = var14.b + var8 * var14.e * var7;
                    var14.a = var14.a + (var10 * var7 + (float) Math.sin(var14.b * 0.02F + var14.c) * var14.d * var7);
                    float var15 = Math.max(0.3F, var9 * var14.f);
                    if (var14.b > var5 + var15 + 2.0F || var14.a < -10.0F || var14.a > var4 + 10.0F) {
                        this.v.set(var13, this.H(var4, var5, false));
                    } else if (var2.ma.al() == SnowShape.nW) {
                        mx.addon.render.RenderUtils.dO(context.pose(), var14.a, var14.b, var15, var12, 16);
                    } else {
                        this.G(context.pose(), var14.a, var14.b, var15, var12.getRGB(), var14.c + var14.b * 0.01F);
                    }
                }
            }
        } else {
            if (!this.v.isEmpty()) {
                this.v.clear();
            }
        }
    }

    public int E() {
        return -ClickGui.lH().lD.Q() - 6;
    }

    private int w(double x) {
        return (int) Math.round(this.B + (x - this.B) / this.A);
    }

    public final ArrayList<mx.addon.gui.setting.SettingsPanel> A() {
        return this.n;
    }

    public boolean charTyped(char chr, int modifiers) {
        if (ClickGui.lH().md() && ClickGuiController.a().b()) {
            for (mx.addon.gui.setting.SettingSection var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (ClickGuiController.a().f())) {
                if (!var4.sB()) {
                    var4.oj(chr, modifiers);
                }
            }
            return super.charTyped(chr, modifiers);
        } else if (this.y) {
            if (chr != '\b' && chr != 27) {
                this.w.CX(this.w.CW() + chr);
                this.x = this.w.CW();
                this.B();
            }
            return super.charTyped(chr, modifiers);
        } else {
            this.s().forEach(component -> component.oj(chr, modifiers));
            return super.charTyped(chr, modifiers);
        }
    }

    private void G(PoseStack matrices, float x, float y, float r, int color, float rotation) {
        float var7 = r * 0.45F;
        float var8 = 0.65F;
        for (int var9 = 0; var9 < 3; var9++) {
            double var10 = rotation + var9 * (Math.PI / 3);
            float var12 = (float) Math.cos(var10) * r;
            float var13 = (float) Math.sin(var10) * r;
            mx.addon.render.RenderUtils.dF(matrices, x - var12, y - var13, x + var12, y + var13, color);
            float var14 = x + var12 * var8;
            float var15 = y + var13 * var8;
            mx.addon.render.RenderUtils.dF(matrices, var14, var15, var14 + (float) Math.cos(var10 + (Math.PI / 6)) * var7, var15 + (float) Math.sin(var10 + (Math.PI / 6)) * var7, color);
            mx.addon.render.RenderUtils.dF(matrices, var14, var15, var14 + (float) Math.cos(var10 - (Math.PI / 6)) * var7, var15 + (float) Math.sin(var10 - (Math.PI / 6)) * var7, color);
            double var16 = var10 + Math.PI;
            float var18 = x - var12 * var8;
            float var19 = y - var13 * var8;
            mx.addon.render.RenderUtils.dF(matrices, var18, var19, var18 + (float) Math.cos(var16 + (Math.PI / 6)) * var7, var19 + (float) Math.sin(var16 + (Math.PI / 6)) * var7, color);
            mx.addon.render.RenderUtils.dF(matrices, var18, var19, var18 + (float) Math.cos(var16 - (Math.PI / 6)) * var7, var19 + (float) Math.sin(var16 - (Math.PI / 6)) * var7, color);
        }
    }

    public void z() {
        this.w.CY();
        this.x = "";
        if (ClickGui.lH().mC.u()) {
            this.y = true;
            this.w.CV(true);
        }
        this.B();
    }

    public boolean mouseClicked(double mouseX, double mouseY, int clickedButton) {
        if (clickedButton == 0) {
            z = true;
        }
        if (ClickGui.lH().md() && ClickGuiController.a().b()) {
            if (ClickGuiController.a().D((int) mouseX, (int) mouseY, clickedButton)) {
                return super.mouseClicked(mouseX, mouseY, clickedButton);
            } else {
                ClickGuiController.a().i();
                return super.mouseClicked(mouseX, mouseY, clickedButton);
            }
        } else {
            boolean var6 = ClickGui.lH().mc();
            int var7 = var6 ? this.x(mouseY) : (ClickGui.lH().mi() ? (int) mouseY : (int) ((float) mouseY - (1.0F - (float) ClickGui.lH().mD) * 20.0F));
            int var8 = var6 ? this.w(mouseX) : (int) mouseX;
            this.y();
            if (clickedButton == 0 || clickedButton == 1) {
                if (this.w.sJ((int) mouseX, var6 ? (int) mouseY : var7)) {
                    this.y = true;
                    this.w.CV(true);
                } else {
                    this.y = false;
                    this.w.CV(false);
                }
            }
            if (!this.y) {
                this.s().forEach(components -> components.cf(var8, var7, clickedButton));
            }
            return super.mouseClicked(mouseX, mouseY, clickedButton);
        }
    }

    private java.util.stream.Stream<mx.addon.gui.setting.SettingsPanel> s() {
        return this.r() ? this.n.stream().filter(c -> c.aZ() == mx.addon.module.Category.HUD) : this.n.stream().filter(c -> c.aZ() != mx.addon.module.Category.HUD);
    }

    static {
        // [deobfuscated] recovered string pool (12 entries)
      D = new Object[] { "MX", "", "左键拖动列 右键展开/折叠", "LMB drag, RMB expand/collapse", "滚轮是上下移动 SHIFT+滚轮是左右移动", "Scroll up/down, SHIFT+scroll left/right", "SHIFT+左键 快捷键按钮 切换功能(按住/松开)触发", "SHIFT+LMB: toggle hold/release", "SHIFT+左键 功能按钮 重置设置", "SHIFT+LMB: reset this setting", "文本设置 右键编辑", "RMB on String setting: edit" };

        z = false;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (ClickGui.lH().md() && ClickGuiController.a().b() && ClickGuiController.a().G(keyCode, scanCode, modifiers)) {
            return ClickGui.lH().mc() || super.keyPressed(keyCode, scanCode, modifiers);
        } else {
            if (this.y) {
                if (keyCode == 256) {
                    this.w.CY();
                    this.x = "";
                    this.y = false;
                    this.B();
                    return super.keyPressed(keyCode, scanCode, modifiers);
                }
                if (keyCode == 259) {
                    if (!this.w.CW().isEmpty()) {
                        this.w.CX(this.w.CW().substring(0, this.w.CW().length() - 1));
                        this.x = this.w.CW();
                        this.B();
                    }
                    return super.keyPressed(keyCode, scanCode, modifiers);
                }
                if (keyCode == 261) {
                    this.w.CY();
                    this.x = "";
                    this.B();
                    return super.keyPressed(keyCode, scanCode, modifiers);
                }
            }
            this.s().forEach(component -> component.ok(keyCode));
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
    }

    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        boolean var5 = ClickGui.lH().mc();
        float var6 = (float) ClickGui.lH().mD;
        boolean var7 = ClickGui.lH().mi();
        float var8 = var7 ? (float) ClickGui.lH().mE : var6;
        if (var7) {
            var6 = var8;
        }
        float var9 = var5 ? (ClickGui.lH().bb() ? 0.965F : 0.985F) + (ClickGui.lH().bb() ? 0.035F : 0.015F) * Math.clamp(var6, 0.0F, 1.0F) : (var7 ? 1.0F : 0.92F + 0.08F * var6);
        float var10 = !var5 && !var7 ? (1.0F - var6) * 20.0F : 0.0F;
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var8);
        mx.addon.gui.setting.SettingSection.yJ = context;
        if (var5) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            mx.addon.render.RenderUtils.ex(context.pose(), context.guiWidth(), context.guiHeight(), Math.clamp(var8, 0.0F, 1.0F));
        } else {
            this.renderBackground(context, mouseX, mouseY, delta);
        }
        ClickGui var11 = ClickGui.lH();
        if (var11 != null && !var5 && var11.mn.al() == ClickGuiColorMode.dB) {
            var11.lR(context.guiHeight());
        }
        if (!this.t && mx.addon.render.MinecraftHolder.Bh != null && mx.addon.render.MinecraftHolder.Bh.getWindow() != null) {
            int var12 = ClickGui.lH() != null ? ClickGui.lH().lB.Q() : 101;
            int var13 = ClickGui.lH() != null ? ClickGui.lH().lA.Q() : 93;
            int var14 = Math.max(var12, var13);
            int var15 = var14 + ClickGui.lH().mg();
            int var16 = this.n.size();
            if (var16 > 0) {
                int var17 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth();
                int var18 = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight();
                int var19 = var16 * var14 + (var16 - 1) * ClickGui.lH().mg();
                int var20 = Math.round(((float) var17 - var19) / 2.0F);
                int var21 = Math.round(var18 / 6.0F);
                int var22 = Math.round(((float) var14 - var13) / 2.0F);
                int var23 = var20 - var15;
                for (mx.addon.gui.setting.SettingsPanel var25 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (this.n)) {
                    var23 += var15;
                    var25.su(var23 + var22);
                    var25.sx(var21);
                }
            }
            this.t = true;
        }
        boolean var83 = false;
        for (mx.addon.gui.setting.SettingsPanel var86 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (this.n)) {
            if (var86.yI) {
                var83 = true;
                break;
            }
        }
        float var85 = 0.0F;
        float var87 = 0.0F;
        if (ClickGui.lH().lO.u() && !var83) {
            float var88 = (var5 ? Math.min(6.0F, ClickGui.lH().lP.P()) : ClickGui.lH().lP.P()) * (float) ClickGui.lH().mD;
            float var90 = context.guiWidth() / 2.0F;
            float var94 = context.guiHeight() / 2.0F;
            float var97 = var90 <= 0.0F ? 0.0F : (mouseX - var90) / var90;
            float var100 = var94 <= 0.0F ? 0.0F : (mouseY - var94) / var94;
            var97 = Math.max(-1.0F, Math.min(1.0F, var97));
            var100 = Math.max(-1.0F, Math.min(1.0F, var100));
            var85 = var97 * var88;
            var87 = var100 * var88;
        }
        float var89 = var5 ? Math.clamp(ClickGui.lH().lQ.P(), 12.0F, 16.0F) : ClickGui.lH().lQ.P();
        if (var89 <= 0.0F) {
            this.o = var85;
            this.p = var87;
        } else {
            float var91 = mx.addon.math.InterpolationUtils.uU() * var89;
            if (var91 < 0.0F) {
                var91 = 0.0F;
            }
            if (var91 > 0.35F) {
                var91 = 0.35F;
            }
            this.o = this.o + (var85 - this.o) * var91;
            this.p = this.p + (var87 - this.p) * var91;
        }
        float var92 = 0.0F;
        float var95 = 0.0F;
        float var99 = 0.0F;
        if (ClickGui.lH().lR.u() && !var83 && mx.addon.render.MinecraftHolder.Bh.player != null) {
            Vec3 var102 = mx.addon.render.MinecraftHolder.Bh.player.getDeltaMovement();
            float var104 = (float) Math.sqrt(var102.x * var102.x + var102.z * var102.z);
            float var107 = var104 > 0.003F ? Math.min(1.0F, var104 * 18.0F) : 0.0F;
            float var109 = mx.addon.math.InterpolationUtils.uU();
            if (var107 > 0.0F) {
                float var111 = ClickGui.lH().lT.P();
                this.s += var109 * var111 * (0.4F + 0.6F * var107);
            }
            float var112 = ClickGui.lH().lS.P() * var107 * (float) ClickGui.lH().mD;
            if (var5) {
                var112 *= 0.15F;
            }
            var99 = (var5 ? Math.min(1.5F, ClickGui.lH().lV.P()) : ClickGui.lH().lV.P()) * (float) ClickGui.lH().mD;
            var92 = (float) Math.sin(this.s) * var112;
            var95 = (float) Math.cos(this.s * 2.0F) * var112 * 0.35F;
            var92 = Math.max(-var99, Math.min(var99, var92));
            var95 = Math.max(-var99, Math.min(var99, var95));
        }
        float var103 = ClickGui.lH().lU.P();
        if (var103 <= 0.0F) {
            this.q = var92;
            this.r = var95;
        } else {
            float var105 = mx.addon.math.InterpolationUtils.uU() * var103;
            if (var105 < 0.0F) {
                var105 = 0.0F;
            }
            if (var105 > 0.35F) {
                var105 = 0.35F;
            }
            this.q = this.q + (var92 - this.q) * var105;
            this.r = this.r + (var95 - this.r) * var105;
        }
        if (var99 > 0.0F) {
            this.q = Math.max(-var99, Math.min(var99, this.q));
            this.r = Math.max(-var99, Math.min(var99, this.r));
        }
        float var106 = this.o + this.q;
        float var108 = this.p + this.r;
        this.n.forEach(c -> c.sI(var106, var108));
        int var110 = Integer.MAX_VALUE;
        int var113 = Integer.MAX_VALUE;
        int var114 = Integer.MIN_VALUE;
        int var115 = Integer.MIN_VALUE;
        for (mx.addon.gui.setting.SettingsPanel var27 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (this.s().toList())) {
            var110 = Math.min(var110, var27.ss());
            var113 = Math.min(var113, var27.sv());
            var114 = Math.max(var114, var27.ss() + var27.sy());
            var115 = Math.max(var115, var27.sv() + var27.lj());
        }
        byte var116 = 16;
        int var117 = Math.max(8, var110 - var116);
        int var28 = Math.max(6, var113 - var116);
        int var29 = Math.min(context.guiWidth() - var117 - 8, var114 - var110 + var116 * 2);
        int var30 = Math.min(context.guiHeight() - var28 - 6, var115 - var113 + var116 * 2 + 24);
        boolean var31 = mouseX >= var117 && mouseX <= var117 + var29 && mouseY >= var28 && mouseY <= var28 + var30;
        int var32 = var31 ? (int) Math.round(242.25) : (int) Math.round(226.95000000000002);
        float var33 = !var7 && !var5 ? 1.0F : Math.max(0.0F, Math.min(1.0F, var8));
        var32 = Math.round(var32 * var33);
        if (!var5 && ClickGui.lH().lW.u()) {
            boolean var34 = !this.r() && (ClickGuiController.a().b() || ClickGuiController.a().c() > 0.001F);
            if (!var34) {
                float var35 = 1.0F + (ClickGui.lH().lY.P() - 1.0F) * (float) ClickGui.lH().mD;
                MxAddon.u.IM(var35, ((BlurType) ClickGui.lH().lX.al()).ordinal());
            }
        }
        if (!var5) {
            this.F(context);
        }
        boolean var119 = var5 || mx.addon.render.RenderUtils.eP();
        if (var119) {
            mx.addon.render.RenderUtils.eo(context, var5 ? Math.clamp(var8, 0.0F, 1.0F) : 1.0F, mx.addon.render.RenderUtils.en());
        }
        try {
            if (ClickGui.lH().mi()) {
                this.D(context, var117, var28, var29, var30);
            }
            context.pose().pushPose();
            context.pose().translate(var117 + var29 / 2.0F, var28 + var30 / 2.0F + var10, 0.0F);
            context.pose().scale(var9, var9, 1.0F);
            context.pose().translate(-(var117 + var29 / 2.0F), -(var28 + var30 / 2.0F), 0.0F);
            int var120 = Math.max(0, Math.min(255, (int) Math.round(var32 * 0.22)));
            context.pose().popPose();
            context.pose().pushPose();
            try {
                this.A = var5 ? var9 : 1.0F;
                this.B = var5 ? context.guiWidth() * 0.5F : 0.0F;
                this.C = var5 ? context.guiHeight() * 0.5F : 0.0F;
                context.pose().translate(this.B, this.C + var10, 0.0F);
                context.pose().scale(var9, var9, 1.0F);
                context.pose().translate(-this.B, -this.C, 0.0F);
                int var36 = var5 ? this.w(mouseX) : mouseX;
                int var37 = var5 ? this.x(mouseY) : mouseY;
                this.s().forEach(c -> c.cd(context, var36, var37, delta));
            } finally {
                context.pose().popPose();
            }
            if (!this.r()) {
                this.C(context, mouseX, mouseY);
            }
            ClickGui var121 = ClickGui.lH();
            if (var121 != null && var121.mg.u() && !this.r() && (!var5 || var32 >= 4)) {
                boolean var122 = mx.addon.manager.FontManager.a();
                boolean var38 = mx.addon.manager.FontManager.b();
                float var39 = var122 ? mx.addon.manager.FontManager.a.aa() : mx.addon.render.TextRenderer.zH();
                float var40 = 6.0F;
                byte var41 = 5;
                float var42 = context.guiHeight() - var40 - var39 * var41;
                byte var43 = 6;
                int var44 = Math.round(var42);
                boolean var45 = ClientSetting.Xp != null && ClientSetting.Xp.chinese.u();
                String var46 = var45 ? "左键拖动列 右键展开/折叠" : "LMB drag, RMB expand/collapse";
                String var47 = var45 ? "滚轮是上下移动 SHIFT+滚轮是左右移动" : "Scroll up/down, SHIFT+scroll left/right";
                String var48 = var45 ? "SHIFT+左键 快捷键按钮 切换功能(按住/松开)触发" : "SHIFT+LMB: toggle hold/release";
                String var49 = var45 ? "SHIFT+左键 功能按钮 重置设置" : "SHIFT+LMB: reset this setting";
                String var50 = var45 ? "文本设置 右键编辑" : "RMB on String setting: edit";
                if (var5) {
                    mx.addon.render.RenderUtils.eu(context.pose(), var43 - 3.0F, var44 - 4.0F, Math.min(context.guiWidth() - 12.0F, 300.0F), var39 * var41 + 8.0F, 9.0F, 0.25F);
                }
                boolean var51 = !var5 && var121.mn.al() == ClickGuiColorMode.dB;
                double var52 = var51 ? var44 * 0.25 : var44 / 10.0;
                Color var54 = var5 ? mx.addon.render.ColorMultiplier.i : var121.lX(var52);
                int var55 = mx.addon.render.ColorGradientUtils.d(var54, var32).getRGB();
                mx.addon.render.TextRenderer.zM(context, var46, var43, var44, var55, var122, var38);
                int var56 = (int) (var44 + var39);
                double var57 = var51 ? var56 * 0.25 : var56 / 10.0;
                Color var59 = var5 ? mx.addon.render.ColorMultiplier.i : var121.lX(var57);
                int var60 = mx.addon.render.ColorGradientUtils.d(var59, var32).getRGB();
                mx.addon.render.TextRenderer.zM(context, var47, var43, var56, var60, var122, var38);
                int var61 = (int) (var44 + var39 * 2.0F);
                double var62 = var51 ? var61 * 0.25 : var61 / 10.0;
                Color var64 = var5 ? mx.addon.render.ColorMultiplier.i : var121.lX(var62);
                int var65 = mx.addon.render.ColorGradientUtils.d(var64, var32).getRGB();
                mx.addon.render.TextRenderer.zM(context, var48, var43, var61, var65, var122, var38);
                int var66 = (int) (var44 + var39 * 3.0F);
                double var67 = var51 ? var66 * 0.25 : var66 / 10.0;
                Color var69 = var5 ? mx.addon.render.ColorMultiplier.i : var121.lX(var67);
                int var70 = mx.addon.render.ColorGradientUtils.d(var69, var32).getRGB();
                mx.addon.render.TextRenderer.zM(context, var49, var43, var66, var70, var122, var38);
                int var71 = (int) (var44 + var39 * 4.0F);
                double var72 = var51 ? var71 * 0.25 : var71 / 10.0;
                Color var74 = var5 ? mx.addon.render.ColorMultiplier.i : var121.lX(var72);
                int var75 = mx.addon.render.ColorGradientUtils.d(var74, var32).getRGB();
                mx.addon.render.TextRenderer.zM(context, var50, var43, var71, var75, var122, var38);
            }
            if (ClickGuiController.a().b() || ClickGuiController.a().c() > 0.001F) {
                ClickGuiController.a().y(context);
                ClickGuiController.a().u(context, mouseX, mouseY);
            }
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            MxAddon.A.EB(mouseX, mouseY, context, delta);
        } finally {
            if (var119) {
                mx.addon.render.RenderUtils.ep();
            }
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public void t() {
        this.v();
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (ClickGui.lH().mc() && ClickGuiController.a().b() && ClickGuiController.a().F((int) mouseX, (int) mouseY, verticalAmount)) {
            return true;
        } else if (this.r()) {
            return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        } else if (ClickGui.lH().md() && ClickGuiController.a().b() && ClickGuiController.a().F((int) mouseX, (int) mouseY, verticalAmount)) {
            return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        } else {
            if (InputConstants.isKeyDown(mx.addon.render.MinecraftHolder.Bh.getWindow().getWindow(), 340)) {
                if (verticalAmount < 0.0) {
                    this.n.forEach(component -> component.su(component.st() - 15));
                } else if (verticalAmount > 0.0) {
                    this.n.forEach(component -> component.su(component.st() + 15));
                }
            } else if (verticalAmount < 0.0) {
                this.n.forEach(component -> component.sx(component.sw() - 15));
            } else if (verticalAmount > 0.0) {
                this.n.forEach(component -> component.sx(component.sw() + 15));
            }
            return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
    }

    private void C(GuiGraphics context, int mouseX, int mouseY) {
        if (mx.addon.render.MinecraftHolder.Bh.getWindow() != null) {
            this.y();
            this.w.cd(context, mouseX, mouseY, 0.0F);
        }
    }

    private static Object V(char var0) {
        return ((Object[]) D)[var0];
    }
}
