/*
 * [去混淆] 原类: a.a.a.b.c.b.a.b
 * [去混淆] 新类: mx.addon.gui.setting.PageSettingWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.math.EasingAnimator;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import java.awt.Color;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.InputConstants;

public class PageSettingWidget extends SettingBaseWidget {

    private boolean kP;

    private final Map<Enum<?>, EasingAnimator> kQ = new HashMap<>();

    public final mx.addon.setting.EnumSetting kO;

    static Object kR;

    @Override
    public int lj() {
        return super.lj() + (this.kP ? 11 * this.kO.al().getDeclaringClass().getEnumConstants().length : 0);
    }

    static {
        // [deobfuscated] recovered string pool (6 entries)
      kR = new Object[] { "Page", "Reset Page", "Reset Default", "v", ">", "getDisplayName" };

    }

    public void lk(boolean open) {
        this.kP = open;
    }

    @Override
    public boolean cg() {
        return true;
    }

    @Override
    public void bd() {
        this.kO.aj();
    }

    @Override
    public void ce() {
        this.sC(!this.kO.F());
    }

    public PageSettingWidget(mx.addon.setting.EnumSetting setting) {
        super(setting.H());
        this.kO = setting;
    }

    @Override
    public void cd(GuiGraphics context, int mouseX, int mouseY, float partialTicks) {
        boolean var5 = this.sJ(mouseX, mouseY);
        double var6 = this.sq();
        float var8 = this.yV + 7.0F;
        float var9 = this.yW - 0.5F;
        if (mx.addon.module.ClickGui.lH().mc()) {
            float var22 = this.yO(var5);
            this.yQ(context, var8, var9, var22, this.kP ? 0.3F : 0.0F);
            float var23 = this.uA(this.V, var9);
            if (var5 && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.yS(this.kO.H().equalsIgnoreCase("Page") ? "Reset Page" : "Reset Default", this.U + 5.0F, var23, var8 - 19.0F, mx.addon.render.ColorMultiplier.h);
            } else {
                String var24 = li(this.kO.al());
                float var26 = Math.min((float) this.oO(var24), Math.max(0.0F, var8 * 0.5F - 12.0F));
                this.yS(this.kO.J(), this.U + 5.0F, var23, var8 - var26 - 25.0F, mx.addon.render.ColorMultiplier.h);
                this.yS(var24, this.U + var8 - var26 - 14.0F, var23, var26, mx.addon.render.ColorMultiplier.i);
            }
            this.sM(this.kP ? "v" : ">", this.U + this.yV - 5.0F, var23, sL(mx.addon.render.ColorMultiplier.i));
            if (this.kP) {
                Enum[] var25 = (Enum[]) this.kO.al().getDeclaringClass().getEnumConstants();
                float var27 = (int) this.V + this.yW + 1.0F;
                mx.addon.render.RenderUtils.eu(context.pose(), this.U, var27, this.yV, var25.length * 11.0F, 9.0F, 0.18F);
                for (int var28 = 0; var28 < var25.length; var28++) {
                    Enum var29 = var25[var28];
                    float var30 = var27 + var28 * 11.0F;
                    boolean var31 = mouseX > this.U && mouseX < this.U + this.yV && mouseY >= var30 && mouseY < var30 + 11.0F;
                    float var18 = (float) this.kQ.computeIfAbsent(var29, key -> new EasingAnimator()).a(var31 ? 1.0 : 0.0, 120L, EasingFunction.CubicInOut);
                    boolean var19 = this.kO.al() == var29;
                    mx.addon.render.RenderUtils.dZ(context.pose(), this.U + 1.0F, var30, this.yV - 2.0F, 11.0F, 4.0F, sL(ColorGradientUtils.d(var19 ? mx.addon.render.ColorMultiplier.k : mx.addon.render.ColorMultiplier.b, Math.round((var19 ? 26.0F : 0.0F) + var18 * 18.0F))));
                    this.yS(li(var29), this.U + 6.0F, this.uA(var30, 11.0F), this.yV - 12.0F, var19 ? mx.addon.render.ColorMultiplier.h : mx.addon.render.ColorMultiplier.i);
                }
            }
        } else {
            if (mx.addon.module.ClickGui.lH().mn.al() == mx.addon.module.ClickGuiColorMode.dB && this.cg()) {
                int var20 = var5 ? mx.addon.module.ClickGui.lH().mm() : mx.addon.module.ClickGui.lH().ml();
                mx.addon.render.RenderUtils.dL(context.pose(), this.U, this.V, var8, var9, mx.addon.module.ClickGui.lH().lP(), mx.addon.module.ClickGui.lH().lQ(), var20);
            } else {
                Color var10 = mx.addon.module.ClickGui.lH().lV(var6);
                mx.addon.render.RenderUtils.dy(context.pose(), this.U, this.V, this.U + var8, this.V + this.yW - 0.5F, this.cg() ? (!var5 ? ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().ml()).getRGB() : ColorGradientUtils.d(var10, mx.addon.module.ClickGui.lH().mm()).getRGB()) : (!var5 ? Ip : Io));
            }
            float var21 = this.uA(this.V, this.yW - 0.5F);
            if (this.sJ(mouseX, mouseY) && InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
                this.sN(this.kO.H().equalsIgnoreCase("Page") ? "Reset Page" : "Reset Default", this.U + 2.3F, var21, Ir);
            } else {
                this.sN(this.kO.J() + " " + ChatFormatting.GRAY + li(this.kO.al()), this.U + 2.3F, var21, this.cg() ? Ir : Iq);
            }
            if (this.kP) {
                int var11 = (int) this.V;
                for (Enum var15 : (Enum[]) this.kO.al().getDeclaringClass().getEnumConstants()) {
                    String var16 = li(var15);
                    float var17 = this.uA((float) var11 + this.yW + 1.0F, 11.0F);
                    this.sN(var16, this.yV / 2.0F - this.oO(var16) / 2.0F + 2.0F + this.U, var17, this.kO.al() == var15 ? Ir : Iq);
                    var11 += 11;
                }
            }
        }
    }

    @Override
    public void cf(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton != 0 || !this.sJ(mouseX, mouseY) || !InputConstants.isKeyDown(Bh.getWindow().getWindow(), 340)) {
            super.cf(mouseX, mouseY, mouseButton);
            if (mouseButton == 1 && this.sJ(mouseX, mouseY)) {
                this.kP = !this.kP;
                uv();
            } else if (mouseButton == 0 && this.kP) {
                int var10 = (int) this.V;
                for (Enum var14 : (Enum[]) this.kO.al().getDeclaringClass().getEnumConstants()) {
                    if (mouseX > this.U && mouseX < this.U + this.yV && mouseY >= var10 + this.yW + 1 && mouseY < var10 + this.yW + 11 + 1) {
                        this.kO.an(String.valueOf(var14));
                        uv();
                    }
                    var10 += 11;
                }
            }
        } else if (!this.kO.H().equalsIgnoreCase("Page")) {
            Enum var9 = this.kO.ar();
            this.kO.an(var9.name());
            uv();
        } else {
            boolean var4 = false;
            for (mx.addon.gui.setting.SettingsPanel var6 : (java.lang.Iterable<mx.addon.gui.setting.SettingsPanel>) (mx.addon.gui.ClickGuiScreen.o().A())) {
                for (EnumSettingWidget var8 : (java.lang.Iterable<EnumSettingWidget>) (var6.sH())) {
                    if (var8.KN().bF().contains(this.kO)) {
                        var8.KI(this.kO);
                        var4 = true;
                        break;
                    }
                }
                if (var4) {
                    break;
                }
            }
            uv();
        }
    }

    private static String li(Enum e) {
        try {
            Method var1 = e.getClass().getMethod("getDisplayName");
            if (var1.invoke(e) instanceof String var3 && !var3.isEmpty()) {
                return var3;
            }
        } catch (Throwable var4) {
        }
        return e.name();
    }

    private static Object lm(char var0) {
        return ((Object[]) kR)[var0];
    }
}
