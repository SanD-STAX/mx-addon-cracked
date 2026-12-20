/*
 * [去混淆] 原类: a.a.a.b.a.a.e.k
 * [去混淆] 新类: mx.addon.module.DynamicIsland
 * [去混淆] 真实模块名: DynamicIsland
 * [去混淆] 角色: HUD 分类模块类（真实模块名: DynamicIsland）
 */
package mx.addon.module;

import mx.addon.math.AnimationTimer;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.PlayerInfo;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class DynamicIsland extends mx.addon.module.Module {

    private String zG;

    private double zD;

    private final mx.addon.setting.StringSetting name = this.bx(new mx.addon.setting.StringSetting((String) "Name", (String) "mxaddon"));

    private double zB;

    private final ResourceLocation zA;

    public static Map zw;

    private final mx.addon.setting.DoubleSetting glowScale;

    public final mx.addon.setting.ColorSetting H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(-5013249)));

    private final AnimationTimer zy;

    private boolean zF;

    private double zC;

    private double zE;

    private final mx.addon.setting.DoubleSetting maxNotifications;

    private final mx.addon.setting.BooleanSetting glow = this.bA(new mx.addon.setting.BooleanSetting((String) "Glow", false).B());

    private final float zz;

    private final mx.addon.setting.EnumSetting ease;

    private final Map zx;

    public static DynamicIsland zt;

    public static boolean $skidonion$719906075;

    private void td(GuiGraphics ctx, int x, int y, NotificationEntry notify, float height) {
        float var6 = mx.addon.render.text.FontRegistry.b.k(notify.b);
        float var7 = mx.addon.render.text.FontRegistry.a.k(notify.c);
        float var8 = mx.addon.render.text.FontRegistry.b.l();
        float var9 = mx.addon.render.text.FontRegistry.a.l();
        float var10 = var8 + 7.0F + var9;
        int var11 = y + (int) ((height - var10) / 2.0F) - 6;
        mx.addon.render.text.FontRegistry.b.c(ctx.pose(), notify.b, x + (int) (this.zB - var6) / 2.0F, var11, -1);
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), notify.c, x + (int) (this.zB - var7) / 2.0F, var11 + var8 + 7.0F, -1);
    }

    @Override
    public void am() {
        this.zG = " | " + Bh.getUser().getName() + " | " + MxAddon.v.b() + "FPS | " + this.ta() + "ms";
        this.ce();
        int var1 = (int) this.maxNotifications.O();
        while (zw.size() > var1) {
            boolean var2 = false;
            Iterator var3 = zw.entrySet().iterator();
            while (var3.hasNext()) {
                Entry var4 = (Entry) var3.next();
                NotificationEntry var5 = (NotificationEntry) var4.getValue();
                if (var5.a != NotificationType.bn && var5.f <= 0) {
                    var3.remove();
                    var2 = true;
                    break;
                }
            }
            if (!var2) {
                var3 = zw.entrySet().iterator();
                while (var3.hasNext()) {
                    Entry var10 = (Entry) var3.next();
                    NotificationEntry var11 = (NotificationEntry) var10.getValue();
                    if (var11.a != NotificationType.bn) {
                        var3.remove();
                        var2 = true;
                        break;
                    }
                }
            }
        }
        for (NotificationEntry var9 : (java.lang.Iterable<NotificationEntry>) (new ArrayList(zw.values()))) {
            if (var9.a == NotificationType.bn) {
                var9.h--;
                if (var9.h <= 0) {
                    zw.remove(var9.e != null ? var9.e : String.valueOf(var9.hashCode()));
                }
            } else {
                var9.f--;
                if (var9.f <= 0) {
                    zw.remove(var9.e != null ? var9.e : String.valueOf(var9.hashCode()));
                }
            }
        }
    }

    public DynamicIsland() {
        super((String) "DynamicIsland", mx.addon.module.Category.HUD);
        this.glowScale = this.bz(new mx.addon.setting.DoubleSetting((String) "GlowScale", 30, 1, 50, this.glow::y));
        this.maxNotifications = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxNotifications", 5, 1, 10));
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));
        this.zx = new HashMap();
        this.zy = new AnimationTimer(300L);
        this.zz = 0.55F;
        this.zA = ResourceLocation.parse((String) "textures/opai.png");
        this.zB = 100.0;
        this.zC = 20.0;
        this.zD = 100.0;
        this.zE = 20.0;
        this.zF = false;
        this.zG = (String) "";
        this.aU((String) "灵动岛");
        zt = this;
    }

    private void ce() {
        if (!bG()) {
            double var1 = 100.0;
            double var3 = 0.0;
            if (!zw.isEmpty()) {
                double var5 = 0.0;
                byte var7 = 5;
                for (NotificationEntry var9 : (java.lang.Iterable<NotificationEntry>) (zw.values())) {
                    double var14;
                    double var16;
                    switch(var9.a) {
                        case bm:
                            float var30 = mx.addon.render.text.FontRegistry.b.k(var9.b);
                            float var31 = mx.addon.render.text.FontRegistry.a.k(var9.c);
                            float var32 = mx.addon.render.text.FontRegistry.b.l() + 10.0F + mx.addon.render.text.FontRegistry.a.l();
                            var14 = Math.max(100.0F, Math.max(var30, var31) + 20.0F);
                            var16 = var32 + 20.0F;
                            break;
                        case bn:
                        case bk:
                            float var29 = mx.addon.render.text.FontRegistry.d.k(var9.d);
                            float var11 = mx.addon.render.text.FontRegistry.a.k(var9.c);
                            float var12 = var29 + var11 + 12.0F;
                            float var13 = Math.max(mx.addon.render.text.FontRegistry.d.l(), mx.addon.render.text.FontRegistry.a.l());
                            var14 = Math.max(100.0F, var12 + 20.0F);
                            var16 = var13 + 20.0F;
                            break;
                        case bl:
                        default:
                            float var10 = mx.addon.render.text.FontRegistry.a.k(var9.c);
                            var14 = Math.max(100.0F, var10 + 20.0F);
                            var16 = mx.addon.render.text.FontRegistry.a.l() + 20.0F;
                    }
                    if (var14 > var5) {
                        var5 = var14;
                    }
                    var3 += var16 + var7;
                }
                if (!zw.isEmpty()) {
                    var3 -= var7;
                }
                var1 = var5;
            } else {
                var1 = Math.max(100.0F, mx.addon.render.text.FontRegistry.a.k(this.name.ab()) + mx.addon.render.text.FontRegistry.a.k(this.zG) + 25.0F);
                var3 = 20.0;
            }
            if (var1 == this.zD && var3 == this.zE) {
                this.zF = false;
            } else if (!this.zF) {
                this.zy.a();
                this.zD = this.zB;
                this.zE = this.zC;
                this.zF = true;
            }
            double var25 = this.zy.g((mx.addon.math.EasingFunction) this.ease.al());
            this.zB = this.tb(this.zD, var1, var25);
            this.zC = this.tb(this.zE, var3, var25);
            if (var25 >= 1.0) {
                this.zB = var1;
                this.zC = var3;
                this.zD = var1;
                this.zE = var3;
                this.zF = false;
            }
            int var26 = 20;
            for (NotificationEntry var28 : (java.lang.Iterable<NotificationEntry>) (zw.values())) {
                float var18 = var26;
                String var19 = var28.e != null ? var28.e : String.valueOf(var28.hashCode());
                float var20 = (Float) this.zx.getOrDefault(var19, (float) var26);
                float var21 = var20 + (var18 - var20) * 0.55F;
                this.zx.put(var19, var21);
                double var22 = switch(var28.a) {
                    case bm ->
                        mx.addon.render.text.FontRegistry.b.l() + 10.0F + mx.addon.render.text.FontRegistry.a.l() + 20.0F;
                    case bn, bk ->
                        Math.max(mx.addon.render.text.FontRegistry.d.l(), mx.addon.render.text.FontRegistry.a.l()) + 20.0F;
                    default ->
                        mx.addon.render.text.FontRegistry.a.l() + 20.0F;
                };
                var26 += (int) (var22 + 5.0);
            }
        }
    }

    static {
        NativeLoader.___(194, DynamicIsland.class);
        NativeRegistration.___194_40(DynamicIsland.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        this.ce();
    }

    private void tf(GuiGraphics ctx, int x, int y, NotificationEntry notify, float height) {
        float var6 = mx.addon.render.text.FontRegistry.a.k(notify.c);
        int var7 = x + (int) ((this.zB - var6) / 2.0);
        int var8 = y + (int) ((height - mx.addon.render.text.FontRegistry.a.l()) / 2.0F) - 6;
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), notify.c, var7, var8, -1);
    }

    private void tg(GuiGraphics ctx, int x, int y) {
        float var4 = 16.0F;
        float var5 = mx.addon.render.text.FontRegistry.a.k(this.name.ab());
        float var6 = mx.addon.render.text.FontRegistry.a.k(this.zG);
        int var7 = x + (int) var4 + 2;
        int var8 = var7 + (int) var5;
        int var9 = y + (int) ((this.zC - mx.addon.render.text.FontRegistry.a.l()) / 2.0);
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), this.name.ab(), var7, var9 + 3, this.H.a().getRGB());
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), this.zG, var8, var9 + 3, new Color(255, 255, 255, 255).getRGB());
        RenderSystem.setShaderColor(this.H.a().getRed() / 255.0F, this.H.a().getGreen() / 255.0F, this.H.a().getBlue() / 255.0F, this.H.a().getAlpha() / 255.0F);
        ctx.blit(this.zA, x + 2, y + (mx.addon.module.HudEditor.rD.rE.al() == mx.addon.module.HudStyle.at ? 2 : 1), 0, 0.0F, 0.0F, (int) var4, (int) var4, (int) var4, (int) var4);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private double tb(double start, double end, double progress) {
        double var7 = Math.min(progress, 1.0);
        return start + var7 * (end - start);
    }

    private void te(GuiGraphics ctx, int x, int y, NotificationEntry notify, float height) {
        float var6 = mx.addon.render.text.FontRegistry.d.k(notify.d);
        float var7 = mx.addon.render.text.FontRegistry.a.k(notify.c);
        float var8 = var6 + var7 + 12.0F;
        float var9 = mx.addon.render.text.FontRegistry.d.l();
        float var10 = mx.addon.render.text.FontRegistry.a.l();
        float var11 = Math.max(var9, var10);
        int var12 = x + (int) ((this.zB - var8) / 2.0);
        int var13 = y + (int) ((height - var11) / 2.0F) - 6;
        mx.addon.render.text.FontRegistry.d.c(ctx.pose(), notify.d, var12, var13, -1);
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), notify.c, var12 + (int) var6 + 12, var13, -1);
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        this.ce();
        if (!Bh.options.keyPlayerList.isDown() || Bh.isLocalServer()) {
            int var3 = Bh.getWindow().getGuiScaledWidth();
            int var4 = (int) ((var3 - this.zB) / 2.0);
            byte var5 = 10;
            if (this.glow.u()) {
                mx.addon.render.RenderUtils.fa(drawContext.pose(), var4, var5, (float) this.zB, (float) this.zC, this.glowScale.Q(), this.H.a());
            }
            mx.addon.render.RenderUtils.eS(drawContext.pose(), var4, var5, (float) this.zB, (float) this.zC, 10.0F);
            if (!zw.isEmpty()) {
                Iterator var6 = zw.values().iterator();
                while (var6.hasNext()) {
                    NotificationEntry var7 = (NotificationEntry) var6.next();
                    String var8 = var7.e != null ? var7.e : String.valueOf(var7.hashCode());
                    float var9 = (Float) this.zx.getOrDefault(var8, 20.0F);
                    double var10 = switch(var7.a) {
                        case bm ->
                            mx.addon.render.text.FontRegistry.b.l() + 10.0F + mx.addon.render.text.FontRegistry.a.l() + 20.0F;
                        case bn, bk ->
                            Math.max(mx.addon.render.text.FontRegistry.d.l(), mx.addon.render.text.FontRegistry.a.l()) + 20.0F;
                        default ->
                            mx.addon.render.text.FontRegistry.a.l() + 20.0F;
                    };
                    try {
                        switch(var7.a) {
                            case bm:
                                this.td(drawContext, var4, (int) var9, var7, (float) var10);
                                break;
                            case bn:
                                this.te(drawContext, var4, (int) var9, var7, (float) var10);
                                break;
                            case bl:
                            default:
                                this.tf(drawContext, var4, (int) var9, var7, (float) var10);
                                break;
                            case bk:
                                this.tc(drawContext, var4, (int) var9, var7, (float) var10);
                        }
                    } catch (Exception var13) {
                        var13.printStackTrace();
                        var6.remove();
                        this.zx.remove(var8);
                    }
                }
            } else {
                this.tg(drawContext, var4, var5);
            }
        }
    }

    private int ta() {
        if (Bh.getConnection() != null && Bh.player != null) {
            PlayerInfo var1 = Bh.getConnection().getPlayerInfo(Bh.player.getGameProfile().getId());
            if (var1 != null) {
                return var1.getLatency();
            }
        }
        return 0;
    }

    private void tc(GuiGraphics ctx, int x, int y, NotificationEntry notify, float height) {
        float var6 = mx.addon.render.text.FontRegistry.d.k(notify.d);
        float var7 = mx.addon.render.text.FontRegistry.a.k(notify.c);
        float var8 = var6 + var7 + 12.0F;
        float var9 = mx.addon.render.text.FontRegistry.d.l();
        float var10 = mx.addon.render.text.FontRegistry.a.l();
        float var11 = Math.max(var9, var10);
        int var12 = x + (int) ((this.zB - var8) / 2.0);
        int var13 = y + (int) ((height - var11) / 2.0F) - 10;
        mx.addon.render.text.FontRegistry.d.c(ctx.pose(), notify.d, var12, var13, -1);
        mx.addon.render.text.FontRegistry.a.c(ctx.pose(), notify.c, var12 + (int) var6 + 12, var13, -1);
        float var14 = (float) notify.h / notify.g;
        if (notify.i) {
            var14 = 1.0F - var14;
        }
        mx.addon.render.RenderUtils.fw(ctx.pose(), (float) (x + (this.zB - var8) / 2.0), y + height - 20.0F, var8 * var14, 3.0F, 1.0F, new Color(255, 255, 255, 255));
    }

    @Override
    public void z() {
        zw.clear();
        this.zx.clear();
    }

    private static native Object th(char var0);
}
