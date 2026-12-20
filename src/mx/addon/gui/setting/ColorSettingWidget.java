/*
 * [去混淆] 原类: a.a.a.b.c.b.a.c
 * [去混淆] 新类: mx.addon.gui.setting.ColorSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import mx.addon.manager.CommandManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Objects;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.font.TextFieldHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.lwjgl.glfw.GLFW;

public class ColorSettingWidget extends SettingBaseWidget {

    private boolean qD;

    private boolean qA;

    static PoseStack qk;

    private final EasingAnimator qt;

    private final EasingAnimator[] qw;

    boolean qo;

    boolean qn;

    private boolean qC;

    private final EasingAnimator qu;

    private final boolean[] qz;

    boolean qm;

    boolean kP;

    private boolean qB;

    private final String[] qy;

    private final EasingAnimator qs;

    private final EasingAnimator qp = new EasingAnimator();

    private final EasingAnimator qr;

    private final EasingAnimator qq = new EasingAnimator();

    private final mx.addon.setting.ColorSetting ql;

    float[] qx;

    private boolean qv;

    static Object qE;

    public static Color nR(Color color, float alpha) {
        float var2 = color.getRed() / 255.0F;
        float var3 = color.getGreen() / 255.0F;
        float var4 = color.getBlue() / 255.0F;
        return new Color(var2, var3, var4, alpha);
    }

    @Override
    public void ok(int key) {
        for (int var2 = 0; var2 < 4; var2++) {
            if (this.qz[var2]) {
                switch(key) {
                    case 86:
                        if (InputConstants.isKeyDown(Bh.getWindow().getWindow(), 341)) {
                            this.qy[var2] = this.qy[var2] + TextFieldHelper.getClipboardContents(Bh);
                        }
                        break;
                    case 256:
                        this.qz[var2] = false;
                        this.qy[var2] = "";
                        break;
                    case 257:
                    case 335:
                        this.ol(var2);
                        break;
                    case 259:
                        this.qy[var2] = TextSettingWidget.IH(this.qy[var2]);
                }
                return;
            }
        }
    }

    public static int nW(int color, int percentage) {
        int var2 = ((color & 0xFF0000) >> 16) * (100 + percentage) / 100;
        int var3 = ((color & 0xFF00) >> 8) * (100 + percentage) / 100;
        int var4 = (color & 0xFF) * (100 + percentage) / 100;
        return new Color(var2, var3, var4).hashCode();
    }

    @Override
    public boolean cg() {
        return this.ql.f;
    }

    @Override
    public void oj(char typedChar, int keyCode) {
        for (int var3 = 0; var3 < 4; var3++) {
            if (this.qz[var3]) {
                if (this.qy[var3].length() <= 2) {
                    this.om(var3, this.qy[var3] + typedChar);
                }
                return;
            }
        }
    }

    public void og(int x, int y, int width, int height, float red, float green, float blue, float alpha, boolean snap) {
        boolean var10 = true;
        int var11 = mx.addon.module.ClickGui.lH().mc() ? sL(new Color(-1, true)).getRGB() : -1;
        int var12 = mx.addon.module.ClickGui.lH().mc() ? sL(new Color(-7303024, true)).getRGB() : -7303024;
        int var13 = height / 2;
        for (int var14 = -var13; var14 < width; var14 += var13) {
            if (!var10) {
                mx.addon.render.RenderUtils.dy(qk, x + var14, y, x + var14 + var13, y + height, var11);
                mx.addon.render.RenderUtils.dy(qk, x + var14, y + var13, x + var14 + var13, y + height, var12);
                if (var14 < width - var13) {
                    int var15 = x + var14 + var13;
                    int var16 = Math.min(x + width, x + var14 + var13 * 2);
                    mx.addon.render.RenderUtils.dy(qk, var15, y, var16, y + height, var12);
                    mx.addon.render.RenderUtils.dy(qk, var15, y + var13, var16, y + height, var11);
                }
            }
            var10 = !var10;
        }
        nU(x, y, x + width, y + height, new Color(red, green, blue, 1.0F).getRGB(), 0);
        int var20 = (int) (x + width - width * alpha);
        long var17 = snap ? 40L : 120L;
        int var19 = (int) Math.round(this.qt.a(var20, var17, EasingFunction.SineOut));
        if (mx.addon.module.ClickGui.lH().mc()) {
            mx.addon.render.RenderUtils.dZ(qk, var19 - 1.5F, y - 1.0F, 3.0F, height + 2.0F, 1.5F, sL(mx.addon.render.ColorMultiplier.h));
        } else {
            mx.addon.render.RenderUtils.dy(qk, var19 - 1, y - 1.2F, var19 + 1, y + height + 1.2F, -1);
            nZ(var19 - 1.2, y - 1.2, var19 + 1.2, y + height + 1.2, Color.BLACK, 0.1F);
        }
    }

    public static String nY() {
        try {
            return (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        } catch (IOException | UnsupportedFlavorException var1) {
            return null;
        }
    }

    @Override
    public void oa(int mouseX, int mouseY, int releaseButton) {
        this.qo = false;
        this.qn = false;
        this.qm = false;
        this.qA = false;
        this.qB = false;
        this.qC = false;
        this.qD = false;
    }

    public boolean oc(int mouseX, int mouseY) {
        float var3 = this.V + this.yW + 96.0F;
        float var4 = var3 + this.oS();
        int var5 = (int) this.uA(var4, this.oS());
        return nQ((int) ((int) this.U + 2.3F), var5, (int) ((int) this.U + 2.3F) + this.oO("rainbow"), var5 + this.oS(), mouseX, mouseY);
    }

    public static void nX(float left, float top, float right, float bottom, int startColor, int endColor, boolean hovered) {
        if (hovered) {
            startColor = nW(startColor, -20);
            endColor = nW(endColor, -20);
        }
        float var7 = (startColor >> 24 & 0xFF) / 255.0F;
        float var8 = (startColor >> 16 & 0xFF) / 255.0F;
        float var9 = (startColor >> 8 & 0xFF) / 255.0F;
        float var10 = (startColor & 0xFF) / 255.0F;
        float var11 = (endColor >> 24 & 0xFF) / 255.0F;
        float var12 = (endColor >> 16 & 0xFF) / 255.0F;
        float var13 = (endColor >> 8 & 0xFF) / 255.0F;
        float var14 = (endColor & 0xFF) / 255.0F;
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var15 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var15.addVertex(qk.last().pose(), right, top, 0.0F).setColor(var8, var9, var10, var7);
        var15.addVertex(qk.last().pose(), left, top, 0.0F).setColor(var8, var9, var10, var7);
        var15.addVertex(qk.last().pose(), left, bottom, 0.0F).setColor(var12, var13, var14, var11);
        var15.addVertex(qk.last().pose(), right, bottom, 0.0F).setColor(var12, var13, var14, var11);
        BufferUploader.drawWithShader(var15.buildOrThrow());
        RenderSystem.disableBlend();
    }

    private void ol(int index) {
        if (!this.qy[index].isEmpty() && this.gP(this.qy[index])) {
            int var2 = Integer.parseInt(this.qy[index]);
            var2 = Math.min(255, Math.max(0, var2));
            Color var3 = this.ql.a();
            int var4 = var3.getRed();
            int var5 = var3.getGreen();
            int var6 = var3.getBlue();
            int var7 = var3.getAlpha();
            switch(index) {
                case 0:
                    var4 = var2;
                    break;
                case 1:
                    var5 = var2;
                    break;
                case 2:
                    var6 = var2;
                    break;
                case 3:
                    var7 = var2;
            }
            this.ql.b(new Color(var4, var5, var6, var7));
        }
        this.qy[index] = "";
        this.qz[index] = false;
    }

    public static boolean nQ(int minX, int minY, int maxX, int maxY, int mX, int mY) {
        return mX >= minX && mY >= minY && mX <= maxX && mY <= maxY;
    }

    public boolean ob(int mouseX, int mouseY) {
        float var3 = this.V + this.yW + 96.0F;
        int var4 = (int) this.uA(var3, this.oS());
        return nQ((int) ((int) this.U + 2.3F), var4, (int) ((int) this.U + 2.3F) + this.oO("copy"), var4 + this.oS(), mouseX, mouseY);
    }

    public static void nT(int pickerX, int pickerY, int pickerWidth, int pickerHeight, float red, float green, float blue, float alpha) {
        float var8 = nS();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var9 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var9.addVertex(qk.last().pose(), pickerX, pickerY, 0.0F).setColor(1.0F, 1.0F, 1.0F, var8);
        var9.addVertex(qk.last().pose(), pickerX, pickerY + pickerHeight, 0.0F).setColor(1.0F, 1.0F, 1.0F, var8);
        var9.addVertex(qk.last().pose(), pickerX + pickerWidth, pickerY + pickerHeight, 0.0F).setColor(red, green, blue, var8);
        var9.addVertex(qk.last().pose(), pickerX + pickerWidth, pickerY, 0.0F).setColor(red, green, blue, var8);
        BufferUploader.drawWithShader(var9.buildOrThrow());
        RenderSystem.disableBlend();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        var9 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var9.addVertex(qk.last().pose(), pickerX, pickerY, 0.0F).setColor(0.0F, 0.0F, 0.0F, 0.0F);
        var9.addVertex(qk.last().pose(), pickerX, pickerY + pickerHeight, 0.0F).setColor(0.0F, 0.0F, 0.0F, var8);
        var9.addVertex(qk.last().pose(), pickerX + pickerWidth, pickerY + pickerHeight, 0.0F).setColor(0.0F, 0.0F, 0.0F, var8);
        var9.addVertex(qk.last().pose(), pickerX + pickerWidth, pickerY, 0.0F).setColor(0.0F, 0.0F, 0.0F, 0.0F);
        BufferUploader.drawWithShader(var9.buildOrThrow());
        RenderSystem.disableBlend();
    }

    @Override
    public int lj() {
        return this.kP ? super.lj() + 160 : super.lj();
    }

    private boolean gP(String str) {
        return str.matches("-?\\d+");
    }

    public void om(int index, String newString) {
        this.qy[index] = newString;
    }

    public static void nV(int minX, int minY, int maxX, int maxY, int startColor, int endColor, boolean left) {
        float var7 = (startColor >> 24 & 0xFF) / 255.0F * nS();
        float var8 = (startColor >> 16 & 0xFF) / 255.0F;
        float var9 = (startColor >> 8 & 0xFF) / 255.0F;
        float var10 = (startColor & 0xFF) / 255.0F;
        float var11 = (endColor >> 24 & 0xFF) / 255.0F * nS();
        float var12 = (endColor >> 16 & 0xFF) / 255.0F;
        float var13 = (endColor >> 8 & 0xFF) / 255.0F;
        float var14 = (endColor & 0xFF) / 255.0F;
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var15 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var15.addVertex(qk.last().pose(), minX, minY, 0.0F).setColor(var8, var9, var10, var7);
        var15.addVertex(qk.last().pose(), minX, maxY, 0.0F).setColor(var8, var9, var10, var7);
        var15.addVertex(qk.last().pose(), maxX, maxY, 0.0F).setColor(var12, var13, var14, var11);
        var15.addVertex(qk.last().pose(), maxX, minY, 0.0F).setColor(var12, var13, var14, var11);
        BufferUploader.drawWithShader(var15.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public void oe(mx.addon.setting.ColorSetting setting, int pickerX, int pickerY, int hueSliderX, int hueSliderY, int alphaSliderX, int alphaSliderY, int mouseX, int mouseY) {
        int var10 = (int) (this.yV + 7.4F);
        byte var11 = 78;
        byte var12 = 7;
        byte var13 = 7;
        if (this.qm && (GLFW.glfwGetMouseButton(Bh.getWindow().getWindow(), 0) != 1 || !nQ(pickerX, pickerY, pickerX + var10, pickerY + var11, mouseX, mouseY))) {
            this.qm = false;
        }
        if (!this.qm) {
            this.qx = Color.RGBtoHSB(setting.a().getRed(), setting.a().getGreen(), setting.a().getBlue(), null);
        }
        float[] var14 = new float[] { this.qx[0], this.qx[1], this.qx[2], setting.a().getAlpha() / 255.0F };
        if (this.qn && (GLFW.glfwGetMouseButton(Bh.getWindow().getWindow(), 0) != 1 || !nQ(hueSliderX, hueSliderY, hueSliderX + var10, hueSliderY + var12, mouseX, mouseY))) {
            this.qn = false;
        }
        if (this.qo && (GLFW.glfwGetMouseButton(Bh.getWindow().getWindow(), 0) != 1 || !nQ(alphaSliderX, alphaSliderY, alphaSliderX + var10, alphaSliderY + var13, mouseX, mouseY))) {
            this.qo = false;
        }
        if (this.qn) {
            float var15 = Math.min(Math.max(hueSliderX, mouseX), hueSliderX + var10);
            var14[0] = (var15 - hueSliderX) / var10;
        }
        if (this.qo) {
            float var28 = Math.min(Math.max(alphaSliderX, mouseX), alphaSliderX + var10);
            var14[3] = 1.0F - (var28 - alphaSliderX) / var10;
        }
        if (this.qm) {
            float var29 = Math.min(Math.max(pickerX, mouseX), pickerX + var10);
            float var16 = Math.min(Math.max(pickerY, mouseY), pickerY + var11);
            var14[1] = (var29 - pickerX) / var10;
            var14[2] = 1.0F - (var16 - pickerY) / var11;
        }
        int var30 = Color.HSBtoRGB(var14[0], 1.0F, 1.0F);
        float var17 = (var30 >> 16 & 0xFF) / 255.0F;
        float var18 = (var30 >> 8 & 0xFF) / 255.0F;
        float var19 = (var30 & 0xFF) / 255.0F;
        nT(pickerX, pickerY, var10, var11, var17, var18, var19, var14[3]);
        int var20 = (int) (pickerX + var14[1] * var10);
        int var21 = (int) (pickerY + var11 - var14[2] * var11);
        int var22 = (int) (hueSliderX + var10 * var14[0]);
        int var23 = (int) (alphaSliderX + var10 - var10 * var14[3]);
        if (!this.qv) {
            this.qq.b = var20;
            this.qq.c = var20;
            this.qr.b = var21;
            this.qr.c = var21;
            this.qs.b = var22;
            this.qs.c = var22;
            this.qt.b = var23;
            this.qt.c = var23;
            this.qv = true;
        }
        long var24 = this.qm ? 40L : 120L;
        int var26 = (int) Math.round(this.qq.a(var20, var24, EasingFunction.SineOut));
        int var27 = (int) Math.round(this.qr.a(var21, var24, EasingFunction.SineOut));
        this.of(hueSliderX, hueSliderY, var10, var12, var14[0], this.qn);
        setting.b(nR(new Color(Color.HSBtoRGB(var14[0], var14[1], var14[2])), var14[3]));
        if (mx.addon.module.ClickGui.lH().mc()) {
            mx.addon.render.RenderUtils.dO(qk, var26, var27, 3.3F, sL(mx.addon.render.ColorMultiplier.h), 24);
            mx.addon.render.RenderUtils.dO(qk, var26, var27, 2.1F, sL(ColorGradientUtils.d(setting.a(), 255)), 24);
        } else {
            mx.addon.render.RenderUtils.dz(qk, var26, var27, setting.a());
        }
        this.og(alphaSliderX, alphaSliderY, var10 - 1, var13, var17, var18, var19, var14[3], this.qo);
    }

    public boolean od(int mouseX, int mouseY) {
        float var3 = this.V + this.yW + 96.0F;
        int var4 = (int) this.uA(var3, this.oS());
        int var5 = (int) (this.U + this.yV - 2.3F - this.oO("paste") + 11.7F - 4.6F);
        return nQ(var5, var4, var5 + this.oO("paste"), var4 + this.oS(), mouseX, mouseY);
    }

    static {
        // [deobfuscated] recovered string pool (15 entries)
      qE = new Object[] { "", "rainbow", "copy", "-?\\d+", "paste", "Reset Default", "#%02x%02x%02x%02x", "Copied the color to your clipboard.", "#", ",", "§4Bad color format! Use Hex (#FFFFFFFF)", "R", "G", "B", "A" };

    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        qk = context.pose();
        boolean var5 = this.sJ(mouseX, mouseY);
        double var6 = this.qu.a(this.cg() ? 1.0 : 0.0, 160L, EasingFunction.CubicInOut);
        double var8 = this.sq();
        Color var10 = mx.addon.module.ClickGui.lH().lV(var8);
        int var11 = var5 ? mx.addon.module.ClickGui.lH().mm() : mx.addon.module.ClickGui.lH().ml();
        Color var12 = new Color(var5 ? Io : Ip, true);
        float var13 = this.yV + 7.0F;
        float var14 = this.yW - 0.5F;
        boolean var15 = mx.addon.module.ClickGui.lH().mc();
        if (var15) {
            this.yQ(context, var13, var14, this.yO(var5), this.ql.e ? (float) var6 : 0.0F);
            float var16 = Math.min(11.0F, var14 - 4.0F);
            float var17 = this.U + this.yV - var16 - 2.0F;
            float var18 = this.V + (var14 - var16) / 2.0F;
            mx.addon.render.RenderUtils.dZ(qk, var17, var18, var16, var16, 0.0F, sL(ColorGradientUtils.d(this.ql.a(), 255)));
            mx.addon.render.RenderUtils.dV(qk, var17, var18, var16, var16, 0.0F, sL(mx.addon.render.ColorMultiplier.d), 12, 0.7F);
            String var19 = var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340) ? "Reset Default" : this.ql.J();
            this.yS(var19, this.U + 5.0F, this.uA(this.V, var14), var17 - this.U - 10.0F, this.ql.e && !this.cg() ? mx.addon.render.ColorMultiplier.i : mx.addon.render.ColorMultiplier.h);
        } else if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB) {
            if (var6 >= 0.999) {
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var13, var14, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var11);
            } else {
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var13, this.V + var14, var12.getRGB());
                int var38 = (int) Math.round(var11 * var6);
                if (var38 > 0) {
                    mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var13, var14, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var38);
                }
            }
        } else {
            Color var39 = new Color(var10.getRed(), var10.getGreen(), var10.getBlue(), var11);
            Color var41 = ColorGradientUtils.a(var12, var39, var6);
            mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var13, this.V + this.yW - 0.5F, var41.getRGB());
        }
        if (!var15) {
            mx.addon.render.RenderUtils.dy(qk, this.U - 1.5F + this.yV + 0.6F - 0.5F, this.V + 4.0F, this.U + this.yV + 7.0F - 2.5F, this.V + this.yW - 5.0F, ColorGradientUtils.d(this.ql.a(), 255).getRGB());
            float var40 = this.uA(this.V, this.yW - 0.5F);
            if (this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.sN("Reset Default", this.U + 2.3F, var40, Ir);
            } else {
                this.sN(this.ql.J(), this.U + 2.3F, var40, Ir);
            }
        }
        double var20 = this.qp.a(this.kP ? 1.0 : 0.0, 200L, EasingFunction.CubicInOut);
        if (var20 > 0.01) {
            int var42 = (int) this.U - 1;
            int var43 = (int) this.V - 1;
            int var22 = (int) (this.U + this.yV + 7.0F) + 1;
            int var23 = (int) Math.round(this.V + this.yW + 175.0 * var20) + 1;
            if (var15) {
                mx.addon.render.RenderUtils.er(context, var42, var43, var22, var23);
            } else {
                context.enableScissor(var42, var43, var22, var23);
            }
            try {
                if (var15) {
                    mx.addon.render.RenderUtils.eu(qk, this.U, this.V + this.yW, var13, 175.0F, 9.0F, 0.18F);
                }
                int var24 = (int) this.U;
                int var25 = (int) (this.V + this.yW);
                int var26 = (int) (this.yV + 7.4F);
                byte var27 = 78;
                int var28 = var25 + var27 + 4;
                int var29 = var28 + 8;
                this.oe(this.ql, var24, var25, var24, var29, var24, var28, mouseX, mouseY);
                float var30 = var25 + 96.0F;
                float var31 = this.uA(var30, this.oS());
                this.sN("copy", this.U + 2.3F, var31, var15 ? sL(this.ob(mouseX, mouseY) ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i).getRGB() : (this.ob(mouseX, mouseY) ? Ir : Iq));
                this.sN("paste", this.U + this.yV - 2.3F - this.oO("paste") + 11.7F - 4.6F, var31, var15 ? sL(this.od(mouseX, mouseY) ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i).getRGB() : (this.od(mouseX, mouseY) ? Ir : Iq));
                float var32 = var30 + this.oS();
                float var33 = this.uA(var32, this.oS());
                this.sN("rainbow", this.U + 2.3F, var33, var15 ? sL(this.ql.d ? mx.addon.render.ColorMultiplier.k : (this.oc(mouseX, mouseY) ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i)).getRGB() : (this.ql.d ? ColorGradientUtils.d(var10, 255).getRGB() : (this.oc(mouseX, mouseY) ? Ir : Iq)));
                float var34 = var32 + this.oS() + 4.0F;
                this.oh(var24, (int) var34, var26, mouseX, mouseY);
            } finally {
                context.disableScissor();
            }
        }
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0 && this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            this.qm = false;
            this.qn = false;
            this.qo = false;
            this.ql.b(this.ql.i());
            this.ql.d = this.ql.k();
            if (this.ql.e) {
                this.ql.f = this.ql.j();
            }
            uv();
        } else {
            if (mouseButton == 0 && (!mx.addon.module.ClickGui.lH().mc() || this.kP)) {
                int var4 = (int) this.U;
                int var5 = (int) (this.V + this.yW);
                int var6 = (int) (this.yV + 7.4F);
                byte var7 = 78;
                int var8 = var6 + 3;
                byte var9 = 7;
                byte var10 = 7;
                int var11 = var5 + var7 + 4;
                int var12 = var11 + var10 + 1;
                if (nQ(var4, var5, var4 + var6, var5 + var7, mouseX, mouseY)) {
                    this.qm = true;
                }
                if (nQ(var4, var12, var4 + var8, var12 + var9, mouseX, mouseY)) {
                    this.qn = true;
                }
                if (nQ(var4, var11, var4 + var6, var11 + var10, mouseX, mouseY)) {
                    this.qo = true;
                }
                this.oi(var4, var5, var6, mouseX, mouseY);
            }
            if (this.sJ(mouseX, mouseY)) {
                if (mouseButton == 1) {
                    uv();
                    this.kP = !this.kP;
                } else if (mouseButton == 0 && this.ql.e) {
                    uv();
                    boolean var14 = this.ql.f = !this.ql.f;
                }
            }
            if (mouseButton == 0 && this.oc(mouseX, mouseY) && this.kP) {
                boolean var15 = this.ql.d = !this.ql.d;
            }
            if (mouseButton == 0 && this.ob(mouseX, mouseY) && this.kP) {
                uv();
                String var16 = String.format("#%02x%02x%02x%02x", this.ql.a().getAlpha(), this.ql.a().getRed(), this.ql.a().getGreen(), this.ql.a().getBlue());
                StringSelection var19 = new StringSelection(var16);
                Clipboard var21 = Toolkit.getDefaultToolkit().getSystemClipboard();
                var21.setContents(var19, var19);
                CommandManager.bm("Copied the color to your clipboard.");
            }
            if (mouseButton == 0 && this.od(mouseX, mouseY) && this.kP) {
                try {
                    if (nY() != null) {
                        if (Objects.requireNonNull(nY()).startsWith("#")) {
                            String var17 = Objects.requireNonNull(nY());
                            int var20 = Integer.valueOf(var17.substring(1, 3), 16);
                            int var22 = Integer.valueOf(var17.substring(3, 5), 16);
                            int var23 = Integer.valueOf(var17.substring(5, 7), 16);
                            int var24 = Integer.valueOf(var17.substring(7, 9), 16);
                            this.ql.b(new Color(var22, var23, var24, var20));
                        } else {
                            String[] var18 = nY().split(",");
                            this.ql.b(new Color(Integer.parseInt(var18[0]), Integer.parseInt(var18[1]), Integer.parseInt(var18[2])));
                        }
                    }
                } catch (Exception var13) {
                    var13.printStackTrace();
                    CommandManager.bm("§4Bad color format! Use Hex (#FFFFFFFF)");
                    this.ql.c(-1);
                }
            }
        }
    }

    public ColorSettingWidget(mx.addon.setting.ColorSetting setting) {
        super(setting.H());
        this.qr = new EasingAnimator();
        this.qs = new EasingAnimator();
        this.qt = new EasingAnimator();
        this.qu = new EasingAnimator();
        this.qw = new EasingAnimator[] { new EasingAnimator(), new EasingAnimator(), new EasingAnimator(), new EasingAnimator() };
        this.qx = new float[] { 1.0F, 1.0F, 1.0F, 1.0F };
        this.qy = new String[] { "", "", "", "" };
        this.qz = new boolean[] { false, false, false, false };
        this.qA = false;
        this.qB = false;
        this.qC = false;
        this.qD = false;
        this.ql = setting;
        double var2 = this.cg() ? 1.0 : 0.0;
        this.qu.b = var2;
        this.qu.c = var2;
    }

    public void oi(int pickerX, int pickerY, int pickerWidth, int mouseX, int mouseY) {
        byte var6 = 6;
        byte var7 = 24;
        byte var8 = 10;
        byte var9 = 4;
        int var10 = pickerWidth - var8 - var7 - var9 * 3;
        int var11 = (int) (pickerY + 96.0F + this.oS() * 2 + 4.0F);
        Color var12 = this.ql.a();
        int[] var13 = new int[] { var12.getRed(), var12.getGreen(), var12.getBlue(), var12.getAlpha() };
        for (int var14 = 0; var14 < 4; var14++) {
            int var15 = var11 + var14 * (var6 + 5);
            int var16 = pickerX + var8 + var9;
            if (nQ(var16, var15, var16 + var10, var15 + var6, mouseX, mouseY)) {
                switch(var14) {
                    case 0:
                        this.qA = true;
                        break;
                    case 1:
                        this.qB = true;
                        break;
                    case 2:
                        this.qC = true;
                        break;
                    case 3:
                        this.qD = true;
                }
                return;
            }
            int var17 = var16 + var10 + var9;
            int var18 = var15 - 2;
            if (nQ(var17, var18, var17 + var7, var18 + 10, mouseX, mouseY)) {
                if (this.qz[var14]) {
                    this.ol(var14);
                } else {
                    this.qz[var14] = true;
                    this.qy[var14] = String.valueOf(var13[var14]);
                }
                for (int var19 = 0; var19 < 4; var19++) {
                    if (var19 != var14 && this.qz[var19]) {
                        this.ol(var19);
                    }
                }
                return;
            }
        }
        for (int var20 = 0; var20 < 4; var20++) {
            if (this.qz[var20]) {
                this.ol(var20);
            }
        }
    }

    public static void nU(int left, int top, int right, int bottom, int startColor, int endColor) {
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var6 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        var6.addVertex(qk.last().pose(), right, top, 0.0F).setColor((endColor >> 24 & 0xFF) / 255.0F, (endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F * nS());
        var6.addVertex(qk.last().pose(), left, top, 0.0F).setColor((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F * nS());
        var6.addVertex(qk.last().pose(), left, bottom, 0.0F).setColor((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F * nS());
        var6.addVertex(qk.last().pose(), right, bottom, 0.0F).setColor((endColor >> 24 & 0xFF) / 255.0F, (endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F * nS());
        BufferUploader.drawWithShader(var6.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public static void nZ(double left, double top, double right, double bottom, Color color, float lineWidth) {
        if (left < right) {
            double var10 = left;
            left = right;
            right = var10;
        }
        if (top < bottom) {
            double var17 = top;
            top = bottom;
            bottom = var17;
        }
        float var12 = (color.getRGB() >> 24 & 0xFF) / 255.0F;
        float var13 = (color.getRGB() >> 16 & 0xFF) / 255.0F;
        float var14 = (color.getRGB() >> 8 & 0xFF) / 255.0F;
        float var15 = (color.getRGB() & 0xFF) / 255.0F;
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var16 = Tesselator.getInstance().begin(Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);
        var16.addVertex(qk.last().pose(), (float) left, (float) bottom, 0.0F).setColor(var13, var14, var15, var12);
        var16.addVertex(qk.last().pose(), (float) right, (float) bottom, 0.0F).setColor(var13, var14, var15, var12);
        var16.addVertex(qk.last().pose(), (float) right, (float) top, 0.0F).setColor(var13, var14, var15, var12);
        var16.addVertex(qk.last().pose(), (float) left, (float) top, 0.0F).setColor(var13, var14, var15, var12);
        BufferUploader.drawWithShader(var16.buildOrThrow());
        RenderSystem.disableBlend();
    }

    public void oh(int x, int y, int width, int mouseX, int mouseY) {
        Color var6 = this.ql.a();
        int var7 = var6.getRed();
        int var8 = var6.getGreen();
        int var9 = var6.getBlue();
        int var10 = var6.getAlpha();
        byte var11 = 6;
        byte var12 = 24;
        byte var13 = 10;
        byte var14 = 10;
        byte var15 = 4;
        int var16 = width - var14 - var12 - var15 * 3;
        String[] var17 = new String[] { "R", "G", "B", "A" };
        int[] var18 = new int[] { var7, var8, var9, var10 };
        Color[] var19 = new Color[] { Color.RED, Color.GREEN, Color.BLUE, Color.GRAY };
        if (this.qA || this.qB || this.qC || this.qD) {
            int var20 = x + var14 + var15;
            if (GLFW.glfwGetMouseButton(Bh.getWindow().getWindow(), 0) == 1) {
                float var21 = Math.min(1.0F, Math.max(0.0F, (float) (mouseX - var20) / var16));
                int var22 = (int) (var21 * 255.0F);
                if (this.qA) {
                    var7 = var22;
                } else if (this.qB) {
                    var8 = var22;
                } else if (this.qC) {
                    var9 = var22;
                } else if (this.qD) {
                    var10 = var22;
                }
                this.ql.b(new Color(var7, var8, var9, var10));
            } else {
                this.qA = false;
                this.qB = false;
                this.qC = false;
                this.qD = false;
            }
        }
        for (int var33 = 0; var33 < 4; var33++) {
            int var34 = y + var33 * (var11 + 5);
            int var35 = x + var14 + var15;
            float var23 = var18[var33] / 255.0F;
            int var24 = (int) (var16 * var23);
            Color var25 = var19[var33];
            int var26 = var35 + var24;
            int var27 = var35 + var16 + var15;
            int var28 = var34 - 2;
            boolean var29 = this.qz[var33];
            boolean var30 = mx.addon.module.ClickGui.lH().mc();
            if (var30) {
                this.sM(var17[var33], x, var34, sL(mx.addon.render.ColorMultiplier.i));
                mx.addon.render.RenderUtils.dZ(qk, var35, var34 + 1.0F, var16, 4.0F, 2.0F, sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.b, 90)));
                if (var24 > 0) {
                    mx.addon.render.RenderUtils.dZ(qk, var35, var34 + 1.0F, var24, 4.0F, Math.min(2.0F, var24 / 2.0F), sL(ColorGradientUtils.a(mx.addon.render.ColorMultiplier.b, var25, 0.55)));
                }
                mx.addon.render.RenderUtils.dO(qk, var26, var34 + 3.0F, 2.5F, sL(mx.addon.render.ColorMultiplier.h), 20);
                float var31 = (float) this.qw[var33].a(var29 ? 1.0 : 0.0, 140L, EasingFunction.CubicInOut);
                mx.addon.render.RenderUtils.dZ(qk, var27, var28, var12, var13, 3.0F, sL(ColorGradientUtils.d(mx.addon.render.ColorMultiplier.b, 30)));
                mx.addon.render.RenderUtils.dV(qk, var27, var28, var12, var13, 3.0F, sL(ColorGradientUtils.a(mx.addon.render.ColorMultiplier.d, mx.addon.render.ColorMultiplier.k, var31)), 12, 0.7F);
            } else {
                this.sN(var17[var33], x, var34, Iq);
                mx.addon.render.RenderUtils.dy(qk, var35, var34, var35 + var16, var34 + var11, Ip);
                mx.addon.render.RenderUtils.dy(qk, var35, var34, var35 + var24, var34 + var11, var25.getRGB());
                mx.addon.render.RenderUtils.dy(qk, var26 - 1, var34 - 1, var26 + 1, var34 + var11 + 1, -1);
                int var36 = var29 ? Io : Ip;
                mx.addon.render.RenderUtils.dy(qk, var27, var28, var27 + var12, var28 + var13, var36);
            }
            String var37;
            if (var29) {
                var37 = this.qy[var33] + TextSettingWidget.II();
            } else {
                var37 = String.valueOf(var18[var33]);
            }
            int var32 = var29 ? Ir : Iq;
            if (var30) {
                this.yS(var37, var27 + 2.0F, var28 + 1.0F, var12 - 4.0F, var29 ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i);
            } else {
                this.sN(var37, var27 + 2, var28 + 1, var32);
            }
        }
    }

    public void of(int x, int y, int width, int height, float hue, boolean snap) {
        int var7 = 0;
        if (height > width) {
            mx.addon.render.RenderUtils.dy(qk, x, y, x + width, y + 4, -65536);
            y += 4;
            for (int var8 = 0; var8 < 6; var8++) {
                int var9 = Color.HSBtoRGB(var7 / 6.0F, 1.0F, 1.0F);
                int var10 = Color.HSBtoRGB((var7 + 1) / 6.0F, 1.0F, 1.0F);
                nX(x, y + var7 * (height / 6.0F), x + width, y + (var7 + 1) * (height / 6.0F), var9, var10, false);
                var7++;
            }
            int var15 = (int) (y + height * hue) - 4;
            long var11 = snap ? 40L : 120L;
            int var13 = (int) Math.round(this.qs.a(var15, var11, EasingFunction.SineOut));
            mx.addon.render.RenderUtils.dy(qk, x, var13 - 1, x + width, var13 + 1, -1);
            nZ(x, var13 - 1, x + width, var13 + 1, Color.BLACK, 1.0F);
        } else {
            for (int var16 = 0; var16 < 6; var16++) {
                int var18 = Color.HSBtoRGB(var7 / 6.0F, 1.0F, 1.0F);
                int var19 = Color.HSBtoRGB((var7 + 1) / 6.0F, 1.0F, 1.0F);
                nV(x + var7 * (width / 6), y, x + (var7 + 1) * (width / 6) + 3, y + height, var18, var19, true);
                var7++;
            }
            int var17 = (int) (x + width * hue);
            long var20 = snap ? 40L : 120L;
            int var21 = (int) Math.round(this.qs.a(var17, var20, EasingFunction.SineOut));
            if (mx.addon.module.ClickGui.lH().mc()) {
                mx.addon.render.RenderUtils.dZ(qk, var21 - 1.5F, y - 1.0F, 3.0F, height + 2.0F, 1.5F, sL(mx.addon.render.ColorMultiplier.h));
            } else {
                mx.addon.render.RenderUtils.dy(qk, var21 - 1, y - 1.2F, var21 + 1, y + height + 1.2F, -1);
                nZ(var21 - 1.2, y - 1.2, var21 + 1.2, y + height + 1.2, Color.BLACK, 0.1F);
            }
        }
    }

    @Override
    public void ce() {
        this.sC(!this.ql.F());
    }

    private static float nS() {
        return mx.addon.module.ClickGui.lH().mc() ? mx.addon.module.ClickGui.lH().mk() * mx.addon.render.RenderUtils.es() : 1.0F;
    }

    private static Object on(char var0) {
        return ((Object[]) qE)[var0];
    }
}
