/*
 * [去混淆] 原类: a.a.a.b.a.a.e.c
 * [去混淆] 新类: mx.addon.module.Potions
 * [去混淆] 真实模块名: Potions
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Potions）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Potions extends mx.addon.module.Module {

    public float be;

    public final mx.addon.setting.BooleanSetting progress;

    public static float aQ;

    public boolean bg;

    public final List bd;

    public static float aI;

    public static float aM;

    public float bf;

    public static long aO;

    public static Color aS;

    public static float aJ;

    public static float aG;

    public final mx.addon.setting.BooleanSetting sortDuration;

    public static float aK;

    public static Color aW;

    public static float aL;

    public static Color aU;

    public static Color aR;

    public static long aN;

    public static float aH;

    public static Color aX;

    public static float aF;

    public static Potions aD;

    public static Color aV;

    public static long aP;

    public static float aE;

    public static Color aT;

    public final mx.addon.setting.DoubleSetting scale = this.bz(new mx.addon.setting.DoubleSetting((String) "Scale", 1.0, 0.6F, 1.6F, 0.05F));

    public final mx.addon.setting.BooleanSetting shadow = this.bA(new mx.addon.setting.BooleanSetting((String) "Shadow", true));

    public final mx.addon.setting.BooleanSetting iconBg;

    public static boolean $skidonion$1800608715;

    public void aD(float tickDelta) {
        float var2 = this.scale.P();
        float var3 = 74.0F * var2;
        float var4 = 8.0F * var2;
        for (PotionStatus var6 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
            var6.g = at(var6.g, var6.f, 220.0F, tickDelta);
            if (var6.l) {
                float var7 = Math.min(1.0F, (float) var6.a() / 180.0F);
                var7 = (float) mx.addon.math.EasingFunction.CubicOut.f(var7);
                var6.h = var6.n * (1.0F - var7);
                var6.i = var6.o + (1.0F - var6.o) * var7;
            } else {
                float var10 = Math.min(1.0F, (float) var6.a() / 155.0F);
                var10 = (float) mx.addon.math.EasingFunction.CubicOut.f(var10);
                var6.h = var6.n + (1.0F - var6.n) * var10;
                var6.i = var6.o * (1.0F - var10);
            }
            float var8 = var6.l ? 0.0F : this.aC(var6);
            var6.j = at(var6.j, var8, 220.0F, tickDelta);
            var6.d = ar(var6.a);
            var6.e = ap(var6.a);
        }
    }

    public void au(GuiGraphics context, PotionStatus entry, float baseX, float baseY, float cardW, float cardH, float scaleFactor) {
        if (!(entry.h <= 0.01F)) {
            float var8 = entry.i * 12.0F * scaleFactor;
            float var9 = baseX + var8;
            float var10 = baseY + entry.g;
            float var11 = Math.min(1.0F, Math.max(0.0F, entry.h));
            float var12 = 16.0F * scaleFactor;
            float var13 = 14.0F * scaleFactor;
            boolean var14 = this.bg;
            boolean var15 = mx.addon.render.RenderUtils.eP();
            if (var15) {
                mx.addon.render.RenderUtils.eW(context.pose(), var9, var10, cardW, cardH, var12, var11);
            } else {
                if (this.shadow.u()) {
                    mx.addon.render.RenderUtils.ed(context.pose(), var9, var10, cardW, cardH, var12, 11.0F * scaleFactor, aF(aU, var11), 0.0F, 3.0F * scaleFactor);
                }
                Color var16 = aF(var14 ? aS : aR, var11);
                mx.addon.render.RenderUtils.fw(context.pose(), var9, var10, cardW, cardH, var12, var16);
                mx.addon.render.RenderUtils.dV(context.pose(), var9, var10, cardW, cardH, var12, aF(aT, var11 * 0.55F), 10, 1.0F);
            }
            float var28 = var10 + (cardH - 10.0F * scaleFactor) / 2.0F;
            float var17 = 34.0F * scaleFactor;
            float var18 = var9 + var13;
            float var19 = var28 - var17 / 2.0F;
            this.av(context, entry, var18, var19, var17, var11);
            float var20 = var18 + var17 + 10.0F * scaleFactor;
            this.aw(context, entry, var20, var9 + cardW - var13, var28, scaleFactor, var11);
            if (this.progress.u() && entry.j >= 0.0F) {
                float var21 = var9 + var13;
                float var22 = cardW - var13 * 2.0F;
                float var23 = var10 + cardH - 10.0F * scaleFactor - 6.0F * scaleFactor;
                float var24 = 6.0F * scaleFactor;
                float var25 = var24 / 2.0F;
                mx.addon.render.RenderUtils.fw(context.pose(), var21, var23, var22, var24, var25, var15 ? mx.addon.render.ColorMultiplier.a(mx.addon.render.ColorMultiplier.i, var11 * 0.16F) : aF(aX, var11));
                float var26 = var22 * entry.j;
                if (var26 > 0.5F) {
                    float var27 = Math.min(var26, var22);
                    if (var27 >= var24) {
                        mx.addon.render.RenderUtils.fw(context.pose(), var21, var23, var27, var24, var25, aF(entry.c, var11));
                    } else {
                        mx.addon.render.RenderUtils.dO(context.pose(), var21 + var27 / 2.0F, var23 + var24 / 2.0F, var27 / 2.0F, aF(entry.c, var11), 24);
                    }
                }
            }
        }
    }

    public PotionStatus aA(MobEffect effect) {
        for (PotionStatus var3 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
            if (var3.b == effect && !var3.l) {
                return var3;
            }
        }
        return null;
    }

    @Override
    public void D(GuiGraphics context, float tickDelta) {
        if (Bh.player != null && !Bh.options.hideGui) {
            this.ay();
            float var3 = this.scale.P();
            float var4 = 200.0F * var3;
            float var5 = 74.0F * var3;
            float var6 = 8.0F * var3;
            this.aB();
            float var7 = this.aH();
            float var8 = this.aI();
            float var9 = 0.0F;
            int var10 = 0;
            for (PotionStatus var12 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
                if (!var12.l) {
                    var12.f = var9;
                    var9 += var5 + var6;
                    var10++;
                }
            }
            float var14 = var9;
            for (PotionStatus var13 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
                if (var13.l) {
                    var13.f = var14;
                }
            }
            this.aD(tickDelta);
            this.bf = var4;
            this.be = var10 == 0 ? var5 : var9 - var6;
            this.bg = this.aG(var7, var8, var4, this.be);
            for (PotionStatus var17 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
                this.au(context, var17, var7, var8, var4, var5, var3);
            }
            this.bd.removeIf(e -> ((PotionStatus) e).l && ((PotionStatus) e).h <= 0.01F && ((PotionStatus) e).i >= 0.999F);
        } else {
            this.aE();
        }
    }

    public void aw(GuiGraphics context, PotionStatus entry, float textX, float cardRight, float contentCenterY, float scaleFactor, float alpha) {
        float var8 = mx.addon.render.text.FontRegistry.a.l();
        float var9 = 3.0F * scaleFactor;
        float var10 = var8 * 2.0F + var9;
        float var11 = Math.max(10.0F, cardRight - textX);
        float var12 = contentCenterY - var10 / 2.0F;
        mx.addon.render.text.FontRegistry.a.c(context.pose(), this.ax(entry.d, var11), textX, var12, aF(mx.addon.render.RenderUtils.eP() ? mx.addon.render.ColorMultiplier.h : aV, alpha).getRGB());
        mx.addon.render.text.FontRegistry.a.c(context.pose(), this.ax(entry.e, var11), textX, var12 + var8 + var9, aF(mx.addon.render.RenderUtils.eP() ? mx.addon.render.ColorMultiplier.i : aW, alpha).getRGB());
    }

    public void av(GuiGraphics context, PotionStatus entry, float x, float y, float size, float alpha) {
        float var7 = x + size / 2.0F;
        float var8 = y + size / 2.0F;
        if (this.iconBg.u()) {
            Color var9 = aF(new Color(entry.c.getRed(), entry.c.getGreen(), entry.c.getBlue(), 34), alpha);
            mx.addon.render.RenderUtils.dO(context.pose(), var7, var8, size / 2.0F, var9, 48);
        }
        float var19 = RenderSystem.getShaderColor()[0];
        float var10 = RenderSystem.getShaderColor()[1];
        float var11 = RenderSystem.getShaderColor()[2];
        float var12 = RenderSystem.getShaderColor()[3];
        context.pose().pushPose();
        context.pose().translate(x, y, 0.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
        try {
            int var13 = Math.round(size);
            context.blit(0, 0, 0, var13, var13, Bh.getMobEffectTextures().get(entry.a.getEffect()));
        } catch (Exception var17) {
        } finally {
            RenderSystem.setShaderColor(var19, var10, var11, var12);
            context.pose().popPose();
        }
    }

    public Potions() {
        super((String) "Potions", mx.addon.module.Category.HUD);
        this.progress = this.bA(new mx.addon.setting.BooleanSetting((String) "Progress", true));
        this.iconBg = this.bA(new mx.addon.setting.BooleanSetting((String) "IconBG", true));
        this.sortDuration = this.bA(new mx.addon.setting.BooleanSetting((String) "SortDuration", false));
        this.bd = new ArrayList();
        this.aU((String) "药水");
        this.scale.Z((String) "缩放");
        this.shadow.D((String) "阴影");
        this.progress.D((String) "进度条");
        this.iconBg.D((String) "图标底色");
        this.sortDuration.D((String) "按时长排序");
        aD = this;
    }

    public static float at(float current, float target, float durationMs, float tickDelta) {
        float var4 = target - current;
        if (Math.abs(var4) < 0.02F) {
            return target;
        } else if (durationMs <= 0.0F) {
            return target;
        } else {
            float var5 = Math.max(tickDelta, 0.0F) * 50.0F;
            float var6 = Math.min(1.0F, var5 / durationMs);
            var6 = (float) mx.addon.math.EasingFunction.CubicOut.f(var6);
            return current + var4 * var6;
        }
    }

    public float az() {
        float var1 = this.scale.P();
        float var2 = 0.0F;
        for (PotionStatus var4 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
            if (!var4.l) {
                var2 = Math.max(var2, var4.g);
            }
        }
        return var2 + 74.0F * var1 + 8.0F * var1;
    }

    public boolean aG(float x, float y, float width, float height) {
        if (Bh.screen != null && MxAddon.A != null) {
            double var5 = MxAddon.A.Ez();
            double var7 = MxAddon.A.EA();
            return var5 >= x && var5 <= x + width && var7 >= y && var7 <= y + height;
        } else {
            return false;
        }
    }

    public int aI() {
        return MxAddon.A.OZ.i();
    }

    static {
        NativeLoader.___(31, Potions.class);
        NativeRegistration.___31_110(Potions.class);
    }

    public void ay() {
        LinkedHashMap var1 = new LinkedHashMap();
        for (MobEffectInstance var3 : Bh.player.getActiveEffects()) {
            var1.put((MobEffect) var3.getEffect().value(), var3);
        }
        for (PotionStatus var8 : (java.lang.Iterable<PotionStatus>) (this.bd)) {
            if (!var1.containsKey(var8.b) && !var8.l) {
                var8.l = true;
                var8.m = System.currentTimeMillis();
                var8.n = var8.h;
                var8.o = var8.i;
            }
        }
        for (MobEffectInstance var9 : (java.lang.Iterable<MobEffectInstance>) (var1.values())) {
            PotionStatus var4 = this.aA((MobEffect) var9.getEffect().value());
            if (var4 == null) {
                PotionStatus var5 = new PotionStatus(var9);
                var5.g = this.az();
                var5.h = 0.0F;
                var5.i = 1.0F;
                var5.j = this.aC(var5);
                this.bd.add(var5);
            } else {
                var4.a = var9;
            }
        }
    }

    public void aE() {
        this.bd.clear();
        this.bf = 200.0F;
        this.be = 74.0F;
    }

    public static String ar(MobEffectInstance pe) {
        String var1 = ((MobEffect) pe.getEffect().value()).getDisplayName().getString();
        return var1 + " " + aq(pe.getAmplifier());
    }

    public static Color as(MobEffectInstance pe) {
        MobEffect var1 = (MobEffect) pe.getEffect().value();
        int var2 = var1.getColor();
        Color var3 = new Color(var2);
        float[] var4 = Color.RGBtoHSB(var3.getRed(), var3.getGreen(), var3.getBlue(), null);
        float var5 = Math.max(var4[1], 0.45F);
        float var6 = Math.min(Math.max(var4[2], 0.55F), 0.92F);
        return new Color(Color.HSBtoRGB(var4[0], var5, var6));
    }

    public static String aq(int amplifier) {
        int var1 = amplifier + 1;
        return switch(var1) {
            case 1 ->
                (String) "I";
            case 2 ->
                (String) "II";
            case 3 ->
                (String) "III";
            case 4 ->
                (String) "IV";
            case 5 ->
                (String) "V";
            case 6 ->
                (String) "VI";
            case 7 ->
                (String) "VII";
            case 8 ->
                (String) "VIII";
            case 9 ->
                (String) "IX";
            case 10 ->
                (String) "X";
            default ->
                String.valueOf(var1);
        };
    }

    public static Color aF(Color color, float factor) {
        int var2 = Math.round(color.getAlpha() * Math.min(1.0F, Math.max(0.0F, factor)));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, var2)));
    }

    public String ax(String text, float maxWidth) {
        if (maxWidth <= 0.0F) {
            return text;
        } else {
            return mx.addon.render.text.FontRegistry.a.k(text) <= maxWidth ? text : mx.addon.render.text.FontRegistry.a.q(text, maxWidth);
        }
    }

    public float aC(PotionStatus entry) {
        MobEffectInstance var2 = entry.a;
        if (var2.isInfiniteDuration()) {
            return -1.0F;
        } else {
            int var3 = var2.getDuration();
            if (var3 > entry.k) {
                entry.k = var3;
            }
            if (entry.k <= 0) {
                return -1.0F;
            } else {
                float var4 = (float) var3 / entry.k;
                return Math.min(1.0F, Math.max(0.0F, var4));
            }
        }
    }

    public void aB() {
        if (this.sortDuration.u()) {
            this.bd.sort(Comparator.comparingInt(e -> ((PotionStatus) e).l ? Integer.MAX_VALUE : -((PotionStatus) e).a.getDuration()));
        } else {
            this.bd.sort(Comparator.comparingInt(e -> ((PotionStatus) e).p));
        }
    }

    public static String ap(MobEffectInstance pe) {
        if (pe.isInfiniteDuration()) {
            return (String) "∞";
        } else {
            int var1 = pe.getDuration() / 20;
            int var2 = var1 / 3600;
            int var3 = var1 % 3600 / 60;
            int var4 = var1 % 60;
            return var2 > 0 ? String.format((String) "%d:%02d:%02d", var2, var3, var4) : String.format((String) "%02d:%02d", var3, var4);
        }
    }

    public int aH() {
        return MxAddon.A.OZ.h();
    }

    public static native Object aM(char var0);
}
