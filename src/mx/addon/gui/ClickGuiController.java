/*
 * [去混淆] 原类: a.a.a.b.c.d
 * [去混淆] 新类: mx.addon.gui.ClickGuiController
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import mx.addon.module.ClickGui;
import mx.addon.module.BlurType;
import mx.addon.gui.setting.SliderSettingWidget;
import mx.addon.manager.FontManager;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public final class ClickGuiController {

    private mx.addon.module.Module h;

    private boolean s;

    private final List r;

    private long p;

    private static int f;

    private static float d;

    private float l;

    private static float e;

    private float o;

    private float n;

    private boolean k = false;

    private static ClickGuiController a;

    private float i;

    private float m;

    private static int g;

    private boolean u;

    private float j;

    private float t;

    private boolean q;

    private static float b;

    private long v;

    private static float c;

    static Object w;

    public mx.addon.module.Module e() {
        return this.h;
    }

    public boolean D(int mouseX, int mouseY, int mouseButton) {
        if (!this.b()) {
            return false;
        } else if (mouseButton == 0 && this.C(mouseX, mouseY)) {
            this.i();
            return true;
        } else if (mouseButton == 0 && this.A(mouseX, mouseY)) {
            this.k = true;
            this.l = this.i - mouseX;
            this.m = this.j - mouseY;
            return true;
        } else if (mx.addon.module.ClickGui.lH().mc() && !this.B(mouseX, mouseY)) {
            return this.z(mouseX, mouseY);
        } else {
            boolean var4 = false;
            List var5 = this.h != null ? this.h.bF() : Collections.emptyList();
            for (int var6 = 0; var6 < this.r.size() && var6 < var5.size(); var6++) {
                mx.addon.gui.setting.SettingSection var7 = (mx.addon.gui.setting.SettingSection) this.r.get(var6);
                if (!this.t((mx.addon.setting.Setting) var5.get(var6))) {
                    var7.cf(mouseX, mouseY, mouseButton);
                }
            }
            if (this.z(mouseX, mouseY)) {
                var4 = true;
            }
            return var4;
        }
    }

    public void u(GuiGraphics context, int mouseX, int mouseY) {
        this.d();
        if (this.h != null) {
            float var4 = (float) mx.addon.module.ClickGui.lH().mj();
            float var5 = var4 * this.t;
            if (!(var5 <= 0.01F)) {
                if (this.k) {
                    this.i = this.l + mouseX;
                    this.j = this.m + mouseY;
                }
                this.q = this.z(mouseX, mouseY);
                List var6 = this.h != null ? this.h.bF() : Collections.emptyList();
                for (int var7 = 0; var7 < this.r.size() && var7 < var6.size(); var7++) {
                    ((mx.addon.gui.setting.SettingSection) this.r.get(var7)).ce();
                }
                this.s();
                if (mx.addon.module.ClickGui.lH().mc()) {
                    this.v(context, mouseX, mouseY, var6, var4);
                } else {
                    float var42 = 0.75F + 0.25F * (float) Math.sin(System.currentTimeMillis() / 900.0);
                    float var8 = this.o();
                    float var9 = this.l();
                    float var10 = this.q();
                    float var11 = (this.q ? 1.0F : 0.85F) * var5;
                    float var12 = 0.965F + 0.035F * this.t;
                    float var13 = this.i + var8 * 0.5F;
                    float var14 = this.j + var10 * 0.5F;
                    this.w(context, var5);
                    context.pose().pushPose();
                    try {
                        context.pose().translate(var13, var14, 0.0F);
                        context.pose().scale(var12, var12, 1.0F);
                        context.pose().translate(-var13, -var14, 0.0F);
                        mx.addon.render.RenderUtils.dI(context.pose(), this.i, this.j, var8, var10, new Color(8, 16, 26, (int) (228.0F * var11)));
                        int var15 = (int) this.i;
                        int var16 = (int) (this.j + var9);
                        int var17 = (int) (this.i + var8);
                        int var18 = (int) (this.j + var10);
                        context.enableScissor(var15, var16, var17, var18);
                        try {
                            mx.addon.render.RenderUtils.dI(context.pose(), this.i, this.j + var9, var8, var10 - var9, new Color(6, 16, 26, (int) (90.0F * var11)));
                            this.x(context.pose(), (int) this.i, (int) (this.j + var9), (int) var8, (int) (var10 - var9), var42);
                            mx.addon.gui.setting.SettingSection.yJ = context;
                            for (int var19 = 0; var19 < this.r.size() && var19 < var6.size(); var19++) {
                                mx.addon.gui.setting.SettingSection var20 = (mx.addon.gui.setting.SettingSection) this.r.get(var19);
                                if (!var20.sB()) {
                                    var20.cd(context, mouseX, mouseY, 0.0F);
                                }
                            }
                        } finally {
                            context.disableScissor();
                        }
                        mx.addon.render.RenderUtils.eA(context.pose(), this.i, this.j, var8, var9, new Color(0, 229, 255, (int) (60.0F * var42)), new Color(0, 229, 255, (int) (10.0F * var42)));
                        mx.addon.render.RenderUtils.dU(context.pose(), this.i, this.j, var8, var9, 2.0F, new Color(0, 229, 255, (int) (170.0F * var42)), 8);
                        float var43 = this.j + (var9 - mx.addon.manager.FontManager.c.aa()) / 2.0F;
                        String var44 = this.h.aZ() != null ? this.h.aZ().j() : "";
                        mx.addon.manager.FontManager.c.P(context.pose(), var44, this.i + 6.0F, var43, mx.addon.gui.setting.SettingBaseWidget.Ir);
                        float var21 = mx.addon.manager.FontManager.a() ? mx.addon.manager.FontManager.a.aa() : 9.0F;
                        float var22 = this.j + (var9 - var21) / 2.0F;
                        this.H(context, this.h.aX(), this.i + 20.0F, var22, new Color(0, 229, 255, (int) (255.0F * var11)));
                        float var23 = (float) (Math.sin(System.currentTimeMillis() / 400.0) * 0.5 + 0.5);
                        float var24 = this.i + var8 - 18.0F;
                        float var25 = this.j + var9 / 2.0F;
                        mx.addon.render.RenderUtils.dO(context.pose(), var24, var25, 2.5F + var23, new Color(0, 229, 255, (int) (180.0F * var11)), 24);
                        mx.addon.render.RenderUtils.dO(context.pose(), var24, var25, 4.5F + var23 * 3.0F, new Color(0, 229, 255, (int) (60.0F * var11)), 24);
                        float var26 = this.i + var8 - 8.0F;
                        float var27 = this.j + var9 / 2.0F;
                        this.s = mouseX >= var26 - 5.0F && mouseX <= var26 + 5.0F && mouseY >= var27 - 5.0F && mouseY <= var27 + 5.0F;
                        int var28 = this.s ? new Color(255, 255, 255, (int) (230.0F * var11)).getRGB() : new Color(0, 229, 255, (int) (170.0F * var11)).getRGB();
                        mx.addon.render.RenderUtils.dF(context.pose(), var26 - 3.0F, var27 - 3.0F, var26 + 3.0F, var27 + 3.0F, var28);
                        mx.addon.render.RenderUtils.dF(context.pose(), var26 - 3.0F, var27 + 3.0F, var26 + 3.0F, var27 - 3.0F, var28);
                        float var29 = this.n();
                        if (var29 > this.p()) {
                            float var30 = var10 - var9 - 6.0F;
                            float var31 = Math.max(18.0F, var30 * (this.p() / var29));
                            float var32 = var29 - this.p();
                            float var33 = this.j + var9 + 3.0F + (var30 - var31) * (var32 <= 0.0F ? 0.0F : this.n / var32);
                            float var34 = this.i + var8 - 2.5F - 1.5F;
                            mx.addon.render.RenderUtils.dZ(context.pose(), var34, this.j + var9 + 3.0F, 2.5F, var30, 1.25F, new Color(0, 229, 255, (int) (34.0F * var11)));
                            mx.addon.render.RenderUtils.dZ(context.pose(), var34, var33, 2.5F, var31, 1.25F, new Color(0, 229, 255, (int) (170.0F * var11)));
                        }
                        mx.addon.render.RenderUtils.dU(context.pose(), this.i, this.j, var8, var10, 2.0F, new Color(0, 229, 255, (int) (170.0F * var42 * var5)), 8);
                    } finally {
                        context.pose().popPose();
                    }
                }
            }
        }
    }

    private float p() {
        return !mx.addon.module.ClickGui.lH().mc() ? 220.0F : Math.max(40.0F, Math.min(220.0F, mx.addon.gui.setting.SettingSection.Bh.getWindow().getGuiScaledHeight() - this.l() - 18.0F));
    }

    private boolean t(mx.addon.setting.Setting setting) {
        return !setting.F();
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      w = new Object[] { "", "Settings" };

        g = 150;
        f = 150;
        e = 2.5F;
        d = 9.0F;
        c = 220.0F;
        b = 150.0F;
        a = new ClickGuiController();
    }

    public boolean F(int mouseX, int mouseY, double verticalAmount) {
        if (this.b() && this.z(mouseX, mouseY)) {
            float var5 = this.n();
            float var6 = Math.max(0.0F, var5 - this.p());
            if (var6 <= 0.0F) {
                return true;
            } else {
                this.o -= (float) (verticalAmount * 16.0);
                if (this.o > var6) {
                    this.o = var6;
                }
                if (this.o < 0.0F) {
                    this.o = 0.0F;
                }
                return true;
            }
        } else {
            return false;
        }
    }

    private void r() {
        long var1 = System.currentTimeMillis();
        if (this.p == 0L) {
            this.p = var1;
        }
        float var3 = Math.min(0.05F, (float) (var1 - this.p) / 1000.0F);
        this.p = var1;
        float var4 = (float) (1.0 - Math.exp(-14.0 * var3));
        float var5 = this.o - this.n;
        if (Math.abs(var5) < 0.05F) {
            this.n = this.o;
        } else {
            this.n += var5 * var4;
        }
    }

    private float q() {
        return this.l() + this.p() + 6.0F;
    }

    public List f() {
        return this.r;
    }

    public boolean b() {
        return this.h != null && mx.addon.module.ClickGui.lH().md();
    }

    public void k(float x, float y) {
        float var3 = this.o();
        float var4 = this.q();
        int var5 = mx.addon.gui.setting.SettingSection.Bh.getWindow().getGuiScaledWidth();
        int var6 = mx.addon.gui.setting.SettingSection.Bh.getWindow().getGuiScaledHeight();
        if (x + var3 > var5) {
            x = var5 - var3 - 2.0F;
        }
        if (y + var4 > var6) {
            y = var6 - var4 - 2.0F;
        }
        if (x < 2.0F) {
            x = 2.0F;
        }
        if (y < 2.0F) {
            y = 2.0F;
        }
        this.i = x;
        this.j = y;
        this.k = false;
    }

    private float m() {
        return mx.addon.module.ClickGui.lH().me();
    }

    public static ClickGuiController a() {
        return a;
    }

    private float o() {
        return 150.0F;
    }

    private void s() {
        float var1 = this.l();
        float var2 = this.m();
        float var3 = 2.0F;
        float var4 = 0.0F;
        float var5 = this.o();
        float var6 = this.n();
        float var7 = Math.max(0.0F, var6 - this.p());
        if (this.o > var7) {
            this.o = var7;
        }
        if (this.o < 0.0F) {
            this.o = 0.0F;
        }
        this.r();
        List var8 = this.h != null ? this.h.bF() : Collections.emptyList();
        for (int var9 = 0; var9 < this.r.size() && var9 < var8.size(); var9++) {
            mx.addon.gui.setting.SettingSection var10 = (mx.addon.gui.setting.SettingSection) this.r.get(var9);
            var10.sA((int) var2);
            var10.sz((int) (var5 - 6.0F - 9.0F));
            var10.uu(this.i + 3.0F, this.j + var1 + var4 - this.n);
            float var11 = (float) var10.uy();
            var4 += var11 + (var11 > 0.5F ? var3 : 0.0F);
        }
    }

    private boolean C(int mouseX, int mouseY) {
        if (!this.b()) {
            return false;
        } else {
            float var3 = this.o();
            float var4 = this.l();
            float var5 = this.i + var3 - 8.0F;
            float var6 = this.j + var4 / 2.0F;
            return mouseX >= var5 - 5.0F && mouseX <= var5 + 5.0F && mouseY >= var6 - 5.0F && mouseY <= var6 + 5.0F;
        }
    }

    private void H(GuiGraphics context, String text, float x, float y, Color color) {
        if (!mx.addon.module.ClickGui.lH().mc() || color.getAlpha() >= 4) {
            boolean var6 = !mx.addon.module.ClickGui.lH().mc() && mx.addon.manager.FontManager.b();
            if (mx.addon.manager.FontManager.a()) {
                mx.addon.manager.FontManager.a.R(context.pose(), text, (int) x, (int) y, color.getRGB(), var6);
            } else {
                context.drawString(mx.addon.gui.setting.SettingSection.Bh.font, text, (int) x, (int) y, color.getRGB(), var6);
            }
        }
    }

    private boolean A(int mouseX, int mouseY) {
        if (!this.b()) {
            return false;
        } else {
            float var3 = this.o();
            float var4 = this.l();
            boolean var5 = mx.addon.module.ClickGui.lH().mc() ? mouseY < this.j + var4 : mouseY <= this.j + var4;
            return mouseX >= this.i && mouseX <= this.i + var3 && mouseY >= this.j && var5;
        }
    }

    public boolean G(int keyCode, int scanCode, int modifiers) {
        if (!this.b()) {
            return false;
        } else if (keyCode == 256) {
            this.i();
            return true;
        } else {
            boolean var4 = false;
            for (mx.addon.gui.setting.SettingSection var6 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.r)) {
                if (!var6.sB()) {
                    var6.ok(keyCode);
                    var4 = true;
                }
            }
            return var4;
        }
    }

    public void g() {
        if (MxAddon.j != null) {
            for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
                if (var2 != null) {
                    for (mx.addon.setting.Setting var4 : (java.lang.Iterable<mx.addon.setting.Setting>) (var2.bF())) {
                        if (var4 instanceof mx.addon.setting.BooleanSetting var5 && var5.A() && var5.y()) {
                            var5.z(false);
                        }
                    }
                }
            }
        }
        for (mx.addon.gui.setting.SettingSection var8 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.r)) {
            if (var8 instanceof mx.addon.gui.setting.PageSettingWidget var10) {
                var10.lk(false);
            }
        }
        if (mx.addon.gui.ClickGuiScreen.o() != null) {
            for (mx.addon.gui.setting.SettingsPanel var9 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
                for (mx.addon.gui.setting.EnumSettingWidget var12 : (java.lang.Iterable<mx.addon.gui.setting.EnumSettingWidget>) (var9.sH())) {
                    var12.KO();
                }
            }
        }
    }

    private float l() {
        return mx.addon.module.ClickGui.lH().mf();
    }

    private void d() {
        long var1 = System.currentTimeMillis();
        float var3 = this.v == 0L ? 0.016F : Math.min(0.1F, (float) (var1 - this.v) / 1000.0F);
        if (mx.addon.module.ClickGui.lH().mc() && this.v != 0L) {
            var3 = Math.max(0.0F, (float) (var1 - this.v) / 1000.0F);
        }
        this.v = var1;
        float var4 = this.u ? 0.0F : (this.h != null ? 1.0F : 0.0F);
        int var5;
        if (this.u) {
            var5 = 150;
        } else if (mx.addon.module.ClickGui.lH().mc()) {
            var5 = 150;
        } else {
            var5 = Math.max(150, mx.addon.module.ClickGui.lH().lJ.Q());
        }
        float var6 = var3 / (var5 / 1000.0F);
        if (this.t < var4) {
            this.t = Math.min(var4, this.t + var6);
        } else if (this.t > var4) {
            this.t = Math.max(var4, this.t - var6);
        }
        if (this.u && this.t <= 0.001F) {
            this.u = false;
            this.h = null;
            this.r.clear();
            this.n = 0.0F;
            this.o = 0.0F;
            this.k = false;
            this.q = false;
        }
    }

    public void y(GuiGraphics context) {
        if (!mx.addon.module.ClickGui.lH().mc()) {
            if (this.b()) {
                if (mx.addon.module.ClickGui.lH().lW.u()) {
                    float var2 = 14.0F;
                    try {
                        MxAddon.u.IM(var2, ((BlurType) mx.addon.module.ClickGui.lH().lX.al()).ordinal());
                    } catch (Throwable var4) {
                    }
                }
            }
        }
    }

    private void w(GuiGraphics context, float fade) {
        int var3 = mx.addon.gui.setting.SettingSection.Bh.getWindow().getGuiScaledWidth();
        int var4 = mx.addon.gui.setting.SettingSection.Bh.getWindow().getGuiScaledHeight();
        int var5 = Math.max(0, Math.min(255, (int) (140.0F * fade)));
        if (var5 > 0) {
            Color var6 = new Color(6, 14, 24, var5);
            float var7 = 0.965F + 0.035F * this.t;
            float var8 = this.o() * var7;
            float var9 = this.q() * var7;
            float var10 = this.i + this.o() * 0.5F;
            float var11 = this.j + this.q() * 0.5F;
            float var12 = var10 - var8 * 0.5F;
            float var13 = var11 - var9 * 0.5F;
            float var14 = var10 + var8 * 0.5F;
            float var15 = var11 + var9 * 0.5F;
            PoseStack var16 = context.pose();
            if (var13 > 0.0F) {
                mx.addon.render.RenderUtils.dI(var16, 0.0F, 0.0F, var3, var13, var6);
            }
            if (var15 < var4) {
                mx.addon.render.RenderUtils.dI(var16, 0.0F, var15, var3, var4 - var15, var6);
            }
            float var17 = Math.max(0.0F, var13);
            float var18 = Math.min((float) var4, var15);
            if (var18 > var17) {
                if (var12 > 0.0F) {
                    mx.addon.render.RenderUtils.dI(var16, 0.0F, var17, var12, var18 - var17, var6);
                }
                if (var14 < var3) {
                    mx.addon.render.RenderUtils.dI(var16, var14, var17, var3 - var14, var18 - var17, var6);
                }
            }
        }
    }

    private float n() {
        float var1 = 2.0F;
        float var2 = 0.0F;
        if (this.h == null) {
            return var2;
        } else {
            List var3 = this.h.bF();
            for (int var4 = 0; var4 < this.r.size() && var4 < var3.size(); var4++) {
                if (!this.t((mx.addon.setting.Setting) var3.get(var4))) {
                    var2 += ((mx.addon.gui.setting.SettingSection) this.r.get(var4)).lj() + var1;
                }
            }
            return var2;
        }
    }

    public boolean h(mx.addon.module.Module module) {
        if (module == null) {
            return false;
        } else {
            if (mx.addon.module.ClickGui.lH().mc()) {
                this.v = System.currentTimeMillis();
            }
            this.h = module;
            this.r.clear();
            for (mx.addon.setting.Setting var3 : (java.lang.Iterable<mx.addon.setting.Setting>) (module.bF())) {
                if (var3 instanceof mx.addon.setting.ActionSetting) {
                    this.r.add(new mx.addon.gui.setting.ExpandableSettingWidget((mx.addon.setting.ActionSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.BooleanSetting) {
                    this.r.add(new SliderSettingWidget((mx.addon.setting.BooleanSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.KeybindSetting) {
                    this.r.add(new mx.addon.gui.setting.KeybindSettingWidget((mx.addon.setting.KeybindSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.StringSetting) {
                    this.r.add(new mx.addon.gui.setting.TextSettingWidget((mx.addon.setting.StringSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.DoubleSetting) {
                    this.r.add(new mx.addon.gui.setting.NumberSettingWidget((mx.addon.setting.DoubleSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.EnumSetting) {
                    this.r.add(new mx.addon.gui.setting.PageSettingWidget((mx.addon.setting.EnumSetting) var3));
                }
                if (var3 instanceof mx.addon.setting.ColorSetting) {
                    this.r.add(new mx.addon.gui.setting.ColorSettingWidget((mx.addon.setting.ColorSetting) var3));
                }
            }
            this.n = 0.0F;
            this.o = 0.0F;
            this.p = 0L;
            this.k = false;
            this.q = true;
            this.u = false;
            float var5 = this.m();
            for (mx.addon.gui.setting.SettingSection var4 : (java.lang.Iterable<mx.addon.gui.setting.SettingSection>) (this.r)) {
                var4.sA((int) var5);
                var4.ce();
                var4.uz();
            }
            return true;
        }
    }

    public boolean z(int mouseX, int mouseY) {
        if (!this.b()) {
            return false;
        } else {
            float var3 = this.o();
            float var4 = this.q();
            return mouseX >= this.i && mouseX <= this.i + var3 && mouseY >= this.j && mouseY <= this.j + var4;
        }
    }

    public void j() {
        this.u = false;
        this.t = 0.0F;
        this.h = null;
        this.r.clear();
        this.k = false;
        this.n = 0.0F;
        this.o = 0.0F;
        this.p = 0L;
        this.q = false;
    }

    private void x(PoseStack matrices, int x, int y, int w, int h, float breathe) {
        if (w > 0 && h > 0) {
            byte var7 = 14;
            float var8 = (float) System.currentTimeMillis() / 100.0F % var7;
            int var9 = (int) (26.0F * breathe);
            var9 = Math.max(0, Math.min(255, var9));
            int var10 = new Color(0, 229, 255, var9).getRGB();
            for (float var11 = x - var8; var11 < x + w; var11 += var7) {
                mx.addon.render.RenderUtils.dF(matrices, var11, y, var11, y + h, var10);
            }
            for (float var13 = y - var8; var13 < y + h; var13 += var7) {
                mx.addon.render.RenderUtils.dF(matrices, x, var13, x + w, var13, var10);
            }
        }
    }

    public boolean E(int mouseX, int mouseY, int releaseButton) {
        if (!this.b()) {
            return false;
        } else if (releaseButton == 0 && this.k) {
            this.k = false;
            return true;
        } else {
            boolean var4 = this.z(mouseX, mouseY);
            boolean var5 = mx.addon.module.ClickGui.lH().mc();
            if (var4 || var5) {
                List var6 = this.h != null ? this.h.bF() : Collections.emptyList();
                for (int var7 = 0; var7 < this.r.size() && var7 < var6.size(); var7++) {
                    mx.addon.gui.setting.SettingSection var8 = (mx.addon.gui.setting.SettingSection) this.r.get(var7);
                    if (var5 || !this.t((mx.addon.setting.Setting) var6.get(var7))) {
                        var8.oa(mouseX, mouseY, releaseButton);
                    }
                }
            }
            return var4;
        }
    }

    private void v(GuiGraphics context, int mouseX, int mouseY, List settings, float guiAlpha) {
        float var6 = Math.max(0.0F, Math.min(1.0F, this.t));
        float var7 = var6 * var6 * (3.0F - 2.0F * var6);
        float var8 = Math.max(0.0F, Math.min(1.0F, guiAlpha * var7));
        if (!(var8 <= 0.001F)) {
            float var9 = this.o();
            float var10 = this.q();
            float var11 = this.l();
            PoseStack var12 = context.pose();
            float var13 = mx.addon.render.RenderUtils.et(var7);
            try {
                var12.pushPose();
                try {
                    mx.addon.render.RenderUtils.ew(var12, this.i, this.j, var9, var10, 14.0F, 0.18F, 6.0F, 1.2F, 0.85F, 0.55F, mx.addon.render.ColorMultiplier.a);
                    int var14 = (int) Math.ceil(this.i + 3.0F);
                    int var15 = (int) Math.ceil(this.j + var11);
                    int var16 = (int) Math.floor(this.i + var9 - 4.0F);
                    int var17 = (int) Math.floor(this.j + var11 + this.p());
                    context.enableScissor(var14, var15, var16, var17);
                    try {
                        mx.addon.gui.setting.SettingSection.yJ = context;
                        boolean var18 = this.B(mouseX, mouseY);
                        for (int var19 = 0; var19 < this.r.size() && var19 < settings.size(); var19++) {
                            mx.addon.gui.setting.SettingSection var20 = (mx.addon.gui.setting.SettingSection) this.r.get(var19);
                            if (!var20.sB()) {
                                if (!var18) {
                                    var20.oa(mouseX, mouseY, 0);
                                }
                                var20.cd(context, mouseX, var18 ? mouseY : -1073741824, 0.0F);
                            }
                        }
                    } finally {
                        context.disableScissor();
                    }
                    Color var55 = mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.i, var8);
                    float var56 = this.j + (var11 - mx.addon.manager.FontManager.c.aa()) / 2.0F;
                    String var57 = this.h.aZ() != null ? this.h.aZ().j() : "";
                    mx.addon.manager.FontManager.c.P(var12, var57, this.i + 8.0F, var56, var55.getRGB());
                    float var21 = mx.addon.manager.FontManager.a() ? mx.addon.manager.FontManager.a.aa() : 9.0F;
                    float var22 = this.i + var9 - 8.0F;
                    float var23 = this.j + var11 / 2.0F;
                    context.enableScissor((int) Math.ceil(this.i + 24.0F), (int) Math.ceil(this.j + 3.0F), (int) Math.floor(var22 - 8.0F), (int) Math.floor(this.j + var11 - 3.0F));
                    try {
                        this.H(context, this.h.aX(), this.i + 24.0F, this.j + 6.0F, mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.h, var8));
                        this.H(context, "Settings", this.i + 24.0F, this.j + var11 - var21 - 6.0F, var55);
                    } finally {
                        context.disableScissor();
                    }
                    this.s = this.C(mouseX, mouseY);
                    if (this.s) {
                        mx.addon.render.RenderUtils.dZ(var12, var22 - 5.0F, var23 - 5.0F, 10.0F, 10.0F, 4.0F, mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.f, 0.1F * var8));
                    }
                    int var24 = mx.addon.render.ColorMultiplier.a(this.s ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i, var8).getRGB();
                    mx.addon.render.RenderUtils.dF(var12, var22 - 2.5F, var23 - 2.5F, var22 + 2.5F, var23 + 2.5F, var24);
                    mx.addon.render.RenderUtils.dF(var12, var22 - 2.5F, var23 + 2.5F, var22 + 2.5F, var23 - 2.5F, var24);
                    float var25 = this.n();
                    if (var25 > this.p()) {
                        float var26 = this.p() - 6.0F;
                        float var27 = Math.max(18.0F, var26 * (this.p() / var25));
                        float var28 = var25 - this.p();
                        float var29 = Math.max(0.0F, Math.min(1.0F, this.n / var28));
                        float var30 = this.j + var11 + 3.0F;
                        float var31 = var30 + (var26 - var27) * var29;
                        float var32 = this.i + var9 - 2.5F - 1.5F;
                        mx.addon.render.RenderUtils.dZ(var12, var32, var30, 2.5F, var26, 1.25F, mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.i, 0.1F * var8));
                        mx.addon.render.RenderUtils.dZ(var12, var32, var31, 2.5F, var27, 1.25F, mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.i, (this.q ? 0.55F : 0.35F) * var8));
                    }
                } finally {
                    var12.popPose();
                }
            } finally {
                mx.addon.render.RenderUtils.et(var13);
            }
        }
    }

    private boolean B(int mouseX, int mouseY) {
        return this.b() && mouseX >= (int) Math.ceil(this.i + 3.0F) && mouseX < (int) Math.floor(this.i + this.o() - 4.0F) && mouseY >= (int) Math.ceil(this.j + this.l()) && mouseY < (int) Math.floor(this.j + this.l() + this.p());
    }

    public float c() {
        return this.t;
    }

    public void i() {
        if (this.h != null || this.u) {
            this.u = true;
            this.k = false;
            this.q = false;
        }
    }

    private ClickGuiController() {
        this.n = 0.0F;
        this.o = 0.0F;
        this.p = 0L;
        this.q = false;
        this.r = new ArrayList();
        this.s = false;
        this.t = 0.0F;
        this.u = false;
        this.v = 0L;
    }

    private static Object I(char var0) {
        return ((Object[]) w)[var0];
    }
}
