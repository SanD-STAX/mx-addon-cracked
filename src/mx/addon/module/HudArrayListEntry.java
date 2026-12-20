/*
 * [去混淆] 原类: a.a.a.b.a.a.i.A
 * [去混淆] 新类: mx.addon.module.HudArrayListEntry
 * [去混淆] 运行语义名: HudArrayListEntry（helper；依据: HUD array-list entry: constructor(HUD, Callable info, BooleanSupplier drawn, int color)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HudArrayListEntry {
    // [field-restore] restored from original class
    mx.addon.module.HUD n;


    static double i;

    public String c;

    public Integer a;

    public boolean f;

    public double e;

    static int k;

    static boolean l;

    public final BooleanSupplier d;

    static double j;

    public final mx.addon.math.EasingAnimator g;

    public final Callable b;

    public final mx.addon.math.EasingAnimator h;

    static double m;

    static {
        NativeLoader.___(280, HudArrayListEntry.class);
        NativeRegistration.___280_00(HudArrayListEntry.class);
    }

    public static void b(List list, boolean sort) {
        for (HudArrayListEntry var3 : (java.lang.Iterable<HudArrayListEntry>) (list)) {
            var3.c();
        }
        if (sort) {
            list.sort(Comparator.comparingInt((HudArrayListEntry info) -> info.c == null ? 0 : -HUD.rV.oO(info.c)));
        }
    }

    public void c() {
        this.f = this.d.getAsBoolean();
        if (this.f) {
            try {
                this.c = this.n.rX.u() ? ((String) this.b.call()).toLowerCase() : (String) this.b.call();
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }
    }

    public HudArrayListEntry(final HUD this$0, Callable info, BooleanSupplier drawn) {
        this.n = this$0;
        this.a = null;
        this.e = 0.0;
        this.g = new mx.addon.math.EasingAnimator();
        this.h = new mx.addon.math.EasingAnimator();
        this.b = info;
        this.d = drawn;
        try {
            this.c = (String) this.b.call();
        } catch (Exception var5) {
        }
    }

    public HudArrayListEntry(final HUD this$0, Callable info, BooleanSupplier drawn, int color) {
        this(this$0, info, drawn);
        this.a = color | 0xFF000000;
    }

    public static void a(GuiGraphics context, List list, boolean fromUp) {
        m = 20.0;
        l = fromUp;
        i = HUD.rV.oS();
        j = fromUp ? 1.0 + HUD.rV.sa.O() : mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() - i - 1.0 - (mx.addon.render.MinecraftHolder.Bh.screen instanceof ChatScreen && HUD.rV.sa.O() < 12.0 ? 12.0 - HUD.rV.sa.O() + HUD.rV.sb.O() / 2.0 : 0.0) - HUD.rV.sa.O();
        k = mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth();
        for (HudArrayListEntry var4 : (java.lang.Iterable<HudArrayListEntry>) (list)) {
            var4.d(context);
        }
    }

    public void d(GuiGraphics context) {
        if (this.e > 0.0 || this.f) {
            this.e = this.g.a(this.f ? this.n.oO(this.c) + 1 : 0.0, this.f ? this.n.sc.Q() : this.n.sd.Q(), (mx.addon.math.EasingFunction) this.n.lK.al());
            double var2 = this.e + this.n.rZ.P();
            double var4 = this.h.a(this.f ? 1.0 : 0.0, this.n.se.Q(), (mx.addon.math.EasingFunction) this.n.lK.al());
            if (var4 > 0.04) {
                int var6 = mx.addon.render.ColorGradientUtils.e(this.n.oQ(m = m + (l ? var4 : -var4)), (int) (this.n.H.a().getAlpha() * var4));
                if (this.n.lW.u()) {
                    MxAddon.u.IK((float) (this.n.lY.O() * var4), (float) (k - var2 - this.n.sz.P() / 2.0F), (float) j - 1.0F - this.n.sb.P() / 2.0F, (float) var2 + this.n.sz.P() - this.n.rZ.P(), (float) i + this.n.sb.P());
                }
                if (this.n.backGround.u()) {
                    mx.addon.render.RenderUtils.dH(context.pose(), (float) (k - var2 - this.n.sz.P() / 2.0F), (float) j - 1.0F - this.n.sb.P() / 2.0F, (float) var2 + this.n.sz.P() - this.n.rZ.P(), (float) i + this.n.sb.P(), mx.addon.render.ColorGradientUtils.e(this.n.bgColor.d ? var6 : this.n.bgColor.a().getRGB(), (int) (this.n.bgColor.a().getAlpha() * var4)));
                }
                if (this.n.glow.f) {
                    mx.addon.render.RenderUtils.dN(context.pose(), (float) (k - var2 - this.n.sz.P() / 2.0F), (float) j - 1.0F - this.n.sb.P() / 2.0F, (float) var2 + this.n.sz.P() - this.n.rZ.P(), (float) i + this.n.sb.P(), mx.addon.render.ColorGradientUtils.e(this.n.glow.d ? var6 : this.n.glow.a().getRGB(), (int) (this.n.glow.a().getAlpha() * var4)));
                }
                mx.addon.render.TextRenderer.zM(context, this.c, k - var2, j + this.n.lD.P(), this.a != null ? this.a : var6, this.n.jZ.u(), this.n.aZ.u());
                if (this.n.rect.f) {
                    mx.addon.render.RenderUtils.dH(context.pose(), k + this.n.sz.P() / 2.0F - this.n.rZ.P(), (float) j - 1.0F - this.n.sb.P() / 2.0F, 1.0F, (float) i + this.n.sb.P(), this.n.rect.d ? var6 : mx.addon.render.ColorGradientUtils.d(this.n.rect.a(), (int) (this.n.rect.a().getAlpha() * var4)).getRGB());
                }
                j = j + (l ? (i + this.n.sb.O()) * var4 : -(i + this.n.sb.O()) * var4);
            }
        }
    }
}
