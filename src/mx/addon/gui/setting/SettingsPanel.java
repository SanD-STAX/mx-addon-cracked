/*
 * [去混淆] 原类: a.a.a.b.c.b.a
 * [去混淆] 新类: mx.addon.gui.setting.SettingsPanel
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.RenderUtils;
import mx.addon.render.ColorGradientUtils;
import mx.addon.module.Category;
import mx.addon.module.ClickGui;
import mx.addon.gui.ClickGuiScreen;
import mx.addon.gui.setting.SettingBaseWidget;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

public class SettingsPanel extends mx.addon.module.NamedObject {

    private boolean yY;

    private int yW;

    private final List yH = new ArrayList();

    private final EasingAnimator yQ = new EasingAnimator();

    private final EasingAnimator yS;

    private int yK;

    protected GuiGraphics yJ;

    private boolean yX;

    private final EasingAnimator yR = new EasingAnimator();

    private int yV;

    public boolean yI;

    private int yL;

    private boolean kP;

    private int yU;

    private float yP;

    public float yM;

    private float yO;

    public float yN;

    private final Category bs;

    private int yT;

    private final EasingAnimator qp = new EasingAnimator();

    static Object yZ;

    private void so(int mouseX, int mouseY) {
        if (this.yI) {
            this.yK = this.yT + mouseX;
            this.yL = this.yU + mouseY;
            this.yM = this.yK;
            this.yN = this.yL;
        }
    }

    public void sx(int y) {
        this.yL = y;
    }

    public void sA(int height) {
        this.yW = height;
    }

    protected double sq() {
        return this.sv() / 10.0;
    }

    public Category aZ() {
        return this.bs;
    }

    public int sy() {
        return this.yV;
    }

    public void lk(boolean open) {
        this.kP = open;
    }

    public final List sH() {
        return this.yH;
    }

    public void oa(int mouseX, int mouseY, int releaseButton) {
        if (releaseButton == 0) {
            this.yI = false;
            this.yM = this.yK;
            this.yN = this.yL;
        }
        if (this.kP) {
            this.sH().forEach(item -> ((EnumSettingWidget) item).oa(mouseX, mouseY, releaseButton));
        }
    }

    public int sw() {
        return this.yL;
    }

    public int sv() {
        return (int) (this.yN + this.yP);
    }

    public void sC(boolean hidden) {
        this.yX = hidden;
    }

    protected void sM(String text, double x, double y, Color color) {
        this.sN(text, x, y, color.hashCode());
    }

    private static Color sL(Color color) {
        return ColorGradientUtils.d(color, Math.round(color.getAlpha() * ClickGui.lH().mk() * RenderUtils.es()));
    }

    private float sK() {
        if (this.yY) {
            return 0.0F;
        } else {
            float var1 = 0.0F;
            for (mx.addon.gui.setting.EnumSettingWidget var3 : (java.lang.Iterable<mx.addon.gui.setting.EnumSettingWidget>) (this.sH())) {
                if (!var3.sB()) {
                    var3.ce();
                    double var4 = var3.mG.a(var3.Xl ? 1.0 : 0.0, 200L, EasingFunction.CubicInOut);
                    var3.Xm = var3.KE() * var4;
                    var1 += var3.KD() + 1.5F + (float) var3.Xm;
                }
            }
            return var1;
        }
    }

    public void sG() {
        this.qp.b();
    }

    public boolean sD() {
        return this.yY;
    }

    public SettingsPanel(String name, Category category, int x, int y, boolean open) {
        super(name);
        this.yS = new EasingAnimator();
        this.yX = false;
        this.yY = false;
        this.bs = category;
        this.su(x);
        this.sx(y);
        this.yM = this.yK;
        this.yN = this.yL;
        if (ClickGui.lH() != null) {
            this.sz(ClickGui.lH().lA.Q());
            this.sA(ClickGui.lH().mf() + 5);
        } else {
            this.sz(93);
            this.sA(18);
        }
        this.kP = open;
        this.sn();
    }

    private boolean sJ(int mouseX, int mouseY) {
        int var3 = ClickGui.lH().lB.Q();
        int var4 = Math.round(this.ss() + ((float) this.sy() - var3) / 2.0F);
        int var5 = this.sv();
        int var6 = this.lj() - 5;
        return mouseX >= var4 && mouseX <= var4 + var3 && mouseY >= var5 && mouseY <= var5 + var6;
    }

    public void sp() {
        if (ClickGui.lH().lL.u() && !this.yI) {
            int var1 = Math.max(1, ClickGui.lH().lM.Q());
            EasingFunction var2 = (EasingFunction) ClickGui.lH().lN.al();
            this.yM = (float) this.yQ.a(this.yK, var1, var2);
            this.yN = (float) this.yR.a(this.yL, var1, var2);
        } else {
            this.yM = this.yK;
            this.yN = this.yL;
            this.yQ.b = this.yK;
            this.yQ.c = this.yK;
            this.yR.b = this.yL;
            this.yR.c = this.yL;
        }
    }

    protected void sN(String text, double x, double y, int color) {
        if (!ClickGui.lH().mc() || color >>> 24 >= 4) {
            boolean var7 = mx.addon.manager.FontManager.b();
            if (mx.addon.manager.FontManager.a()) {
                mx.addon.manager.FontManager.a.R(this.yJ.pose(), text, (int) x, (int) y, color, var7);
            } else {
                this.yJ.drawString(Bh.font, text, (int) x, (int) y, color, var7);
            }
        }
    }

    public boolean sB() {
        return this.yX;
    }

    public int lj() {
        ClickGui var1 = ClickGui.lH();
        return var1 != null && var1.mc() ? Math.max(this.yW, var1.mf() + 5) : this.yW;
    }

    public void sE(boolean filtered) {
        this.yY = filtered;
    }

    public void su(int x) {
        this.yK = x;
    }

    public void oj(char typedChar, int keyCode) {
        if (this.kP) {
            this.sH().forEach(item -> ((EnumSettingWidget) item).oj(typedChar, keyCode));
        }
    }

    public void ok(int key) {
        if (this.kP) {
            this.sH().forEach(item -> ((EnumSettingWidget) item).ok(key));
        }
    }

    public int ss() {
        return (int) (this.yM + this.yO);
    }

    public void sr(mx.addon.gui.setting.EnumSettingWidget button) {
        this.yH.add(button);
    }

    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY)) {
            if (ClickGui.lH().lO.u()) {
                this.su(this.ss());
                this.sx(this.sv());
                this.yM = this.yK;
                this.yN = this.yL;
                this.yQ.b = this.yK;
                this.yQ.c = this.yK;
                this.yR.b = this.yL;
                this.yR.c = this.yL;
            }
            this.yT = this.ss() - mouseX;
            this.yU = this.sv() - mouseY;
            ClickGuiScreen.o().A().forEach(component -> {
                if (component.yI) {
                    component.yI = false;
                }
            });
            this.yI = true;
        } else if (mouseButton == 1 && this.sJ(mouseX, mouseY)) {
            this.kP = !this.kP;
            SettingSection.uv();
        } else if (this.kP) {
            this.sH().forEach(item -> ((EnumSettingWidget) item).cf(mouseX, mouseY, mouseButton));
        }
    }

    public void sz(int width) {
        this.yV = width;
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      yZ = new Object[] { "…", "" };

    }

    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        this.yJ = context;
        this.so(mouseX, mouseY);
        this.sp();
        int var5 = this.ss();
        int var6 = this.sv();
        int var7 = this.lj();
        float var8 = this.sK() - 2.0F;
        double var9 = this.qp.a(this.kP ? 1.0 : 0.0, ClickGui.lH().mc() ? 220L : 200L, EasingFunction.CubicInOut);
        float var11 = (float) (var8 * var9);
        int var12 = ClickGui.lH().lB.Q();
        float var13 = var5 + ((float) this.yV - var12) / 2.0F;
        float var14 = var6;
        float var15 = var12;
        float var16 = var7 - 5.0F;
        double var17 = this.sq();
        int var19 = ClickGui.lH().mn();
        boolean var20 = ClickGui.lH().mi();
        boolean var21 = ClickGui.lH().mc();
        if (var21) {
            float var22 = (float) this.yS.a(this.sJ(mouseX, mouseY) ? 1.0 : 0.0, 120L, EasingFunction.CubicInOut);
            if (var9 > 0.01 && var11 > 0.0F) {
                RenderUtils.eu(context.pose(), var5, var6, this.yV, var7 + var11, 14.0F, 0.18F);
            }
            RenderUtils.eu(context.pose(), var13, var14, var15, var16, 14.0F, 0.18F + 0.06999999F * var22);
            float var23 = var13 + var15 - 11.0F;
            float var24 = var14 + var16 / 2.0F;
            Color var25 = ColorGradientUtils.a(mx.addon.render.ColorMultiplier.i, mx.addon.render.ColorMultiplier.k, var9);
            RenderUtils.dO(context.pose(), var23, var24, 2.0F + var22 * 0.3F, sL(var25), 20);
        } else if (var20) {
            float var48 = ClickGui.lH().mk();
            int var53 = Math.round(150.0F * var48);
            int var56 = Math.round(60.0F * var48);
            int var58 = Math.round(10.0F * var48);
            int var26 = Math.round(170.0F * var48);
            int var27 = Math.round(180.0F * var48);
            RenderUtils.dI(context.pose(), var13, var14, var15, var16, new Color(10, 22, 32, var53));
            RenderUtils.eA(context.pose(), var13, var14, var15, var16, new Color(0, 229, 255, var56), new Color(0, 229, 255, var58));
            RenderUtils.dU(context.pose(), var13, var14, var15, var16, 2.0F, new Color(0, 229, 255, var26), 8);
            float var28 = (float) (Math.sin(System.currentTimeMillis() / 400.0) * 0.5 + 0.5);
            float var29 = var13 + var15 - 12.0F;
            float var30 = var14 + var16 / 2.0F;
            RenderUtils.dO(context.pose(), var29, var30, 2.5F + var28, new Color(0, 229, 255, var27), 24);
            RenderUtils.dO(context.pose(), var29, var30, 4.5F + var28 * 3.0F, new Color(0, 229, 255, var56), 24);
        } else if (ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
            RenderUtils.dL(context.pose(), var13, var14, var15, var16, ClickGui.lH().lP(), ClickGui.lH().lQ(), var19);
        } else {
            Color var49 = ColorGradientUtils.d(ClickGui.lH().lV(var17), var19);
            RenderUtils.dI(context.pose(), var13, var14, var15, var16, var49);
        }
        if (!var20 && !var21) {
            RenderUtils.dG(context.pose(), var13, var14, var15, var16, new Color(0, 0, 0, 0), new Color(ClickGui.lH().mv.a().getRGB()));
        }
        if (var9 > 0.01) {
            if (var20) {
                float var50 = var6 + var7 + var11 - ((float) var6 + var7 - 5.0F);
                RenderUtils.dI(context.pose(), var5, (float) var6 + var7 - 5.0F, this.yV, var50, new Color(6, 16, 26, Math.round(90.0F * ClickGui.lH().mk())));
            } else if (!var21 && ClickGui.lH().mz.f) {
                RenderUtils.dI(context.pose(), var5, (float) var6 + var7 - 5.0F, this.yV, var6 + var7 + var11 - ((float) var6 + var7 - 5.0F), ColorGradientUtils.d(ClickGui.lH().mz.a(), ClickGui.lH().mo()));
                RenderUtils.dG(context.pose(), var5, (float) var6 + var7 - 5.0F, this.yV, var6 + var7 + var11 - ((float) var6 + var7 - 5.0F), new Color(0, 0, 0, 0), new Color(ClickGui.lH().mv.a().getRGB()));
            }
            if (!var21 && ClickGui.lH().mi.u()) {
                float var51 = (float) var6 + var7 - 5.0F;
                float var54 = var6 + var7 + var11;
                double var31 = 0.25;
                float var60 = var5 + 0.2F;
                float var62 = var5 + this.yV;
                int var65 = ClickGui.lH().mn();
                if (ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
                    float var69 = 1.0F;
                    RenderUtils.dL(context.pose(), var60, var51, var69, var54 - var51, ClickGui.lH().lP(), ClickGui.lH().lQ(), var65);
                    RenderUtils.dL(context.pose(), var62 - var69, var51, var69, var54 - var51, ClickGui.lH().lP(), ClickGui.lH().lQ(), var65);
                } else {
                    float var68 = 2.0F;
                    for (float var72 = var51; var72 < var54; var72 += var68) {
                        float var33 = Math.min(var72 + var68, var54);
                        int var34 = ColorGradientUtils.e(ClickGui.lH().lV(var72 * var31).getRGB(), var65);
                        RenderUtils.dF(context.pose(), var60, var33, var60, var72, var34);
                        RenderUtils.dF(context.pose(), var62, var33, var62, var72, var34);
                    }
                }
                int var70 = ColorGradientUtils.e(ClickGui.lH().lV(var54 * var31).getRGB(), var65);
                RenderUtils.dF(context.pose(), var5, var54, var5 + this.yV, var54, var70);
            }
        }
        float var52 = var14 + (var16 - mx.addon.manager.FontManager.c.aa()) / 2.0F;
        int var55 = var21 ? sL(mx.addon.render.ColorMultiplier.i).getRGB() : SettingBaseWidget.Ir;
        if (!var21 || var55 >>> 24 >= 4) {
            mx.addon.manager.FontManager.c.P(context.pose(), this.bs.j(), var13 + 6.0F, var52, var55);
        }
        float var57 = mx.addon.manager.FontManager.a() ? mx.addon.manager.FontManager.a.aa() : 9.0F;
        float var59 = var14 + (var16 - var57) / 2.0F + ClickGui.lH().lE.Q();
        String var61 = this.gR();
        if (var21) {
            float var63 = Math.max(0.0F, var15 - 38.0F);
            boolean var66;
            for (var66 = false; !var61.isEmpty() && (mx.addon.manager.FontManager.a() ? mx.addon.manager.FontManager.a.Y(var61 + (var66 ? "…" : "")) : Bh.font.width(var61 + (var66 ? "…" : ""))) > var63; var66 = true) {
                var61 = var61.substring(0, var61.offsetByCodePoints(var61.length(), -1));
            }
            if (var66 && !var61.isEmpty()) {
                var61 = var61 + "…";
            }
        }
        this.sN(var61, var13 + 20.0F, var59, var21 ? sL(mx.addon.render.ColorMultiplier.h).getRGB() : SettingBaseWidget.Ir);
        if (var9 > 0.01) {
            int var64 = var5 - 1;
            int var67 = (int) ((float) var6 + var7 - 6.0F);
            int var71 = var5 + this.yV + 1;
            int var73 = (int) Math.round((double) (var6 + var7) + var11) + 1;
            if (var21) {
                RenderUtils.er(context, var64, var67, var71, var73);
            } else {
                context.enableScissor(var64, var67, var71, var73);
            }
            try {
                float var74 = this.sv() + this.lj() - 3.0F;
                for (mx.addon.gui.setting.EnumSettingWidget var35 : (java.lang.Iterable<mx.addon.gui.setting.EnumSettingWidget>) (this.sH())) {
                    if (!var35.sB()) {
                        var35.uu(var5 + 2.0F, var74);
                        var35.sz(this.sy() - 4);
                        if (!(var35.Xm > 0.0) && !var35.Xl) {
                            var35.cd(context, mouseX, mouseY, partialTicks);
                        } else {
                            int var36 = (int) var35.U - 1;
                            int var37 = (int) var35.V - 1;
                            int var38 = (int) (var35.U + var35.sy() + 1.0F);
                            int var39 = (int) (var74 + var35.KD() + 1.5F + var35.Xm) + 1;
                            if (var21) {
                                RenderUtils.er(context, var36, var37, var38, var39);
                            } else {
                                context.enableScissor(var36, var37, var38, var39);
                            }
                            try {
                                var35.cd(context, mouseX, mouseY, partialTicks);
                            } finally {
                                context.disableScissor();
                            }
                        }
                        var74 += var35.KD() + 1.5F + (float) var35.Xm;
                    }
                }
            } finally {
                context.disableScissor();
            }
        }
    }

    public boolean sF() {
        return this.kP;
    }

    public void sn() {
    }

    public void sI(float x, float y) {
        this.yO = x;
        this.yP = y;
    }

    public int st() {
        return this.yK;
    }

    private static Object sT(char var0) {
        return ((Object[]) yZ)[var0];
    }
}
