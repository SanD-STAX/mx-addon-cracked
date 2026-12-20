/*
 * [去混淆] 原类: a.a.a.b.a.a.e.b
 * [去混淆] 新类: mx.addon.module.WaterMark
 * [去混淆] 真实模块名: WaterMark
 * [去混淆] 角色: HUD 分类模块类（真实模块名: WaterMark）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.opengl.GL11;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WaterMark extends mx.addon.module.Module {

    private final ResourceLocation K;

    private final ResourceLocation J;

    private int N;

    public final mx.addon.setting.ColorSetting H;

    private float S;

    public static WaterMark F;

    private float Q;

    private float V;

    private float R;

    private final ResourceLocation L;

    private final ResourceLocation M;

    private float U;

    private float T;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.EnumSetting G = this.bB(new mx.addon.setting.EnumSetting((String) G((char) 2), WaterMarkMode.kB));

    private final mx.addon.setting.ColorSetting textColor;

    private final float P;

    public static boolean $skidonion$1003884053;

    private float E(float start, float end, float progress) {
        return start + (end - start) * progress;
    }

    private long F() {
        return switch(this.N) {
            case 0 ->
                600L;
            case 1 ->
                800L;
            case 2 ->
                800L;
            case 3 ->
                600L;
            default ->
                1000L;
        };
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        int var3 = MxAddon.A.Pa.h();
        int var4 = MxAddon.A.Pa.i();
        GL11.glTexParameteri(3553, 10240, 9729);
        if (this.G.al() == WaterMarkMode.kC) {
            drawContext.blit(this.J, var3, var4, 0.0F, 0.0F, 88, 24, 88, 24);
        }
        if (this.G.al() == WaterMarkMode.kD) {
            drawContext.blit(this.K, var3, var4, 0.0F, 0.0F, 190, 48, 190, 48);
        }
        if (this.G.al() == WaterMarkMode.kB) {
            boolean var5 = false;
            String var6;
            if (this.Q >= this.S) {
                var6 = "FPS: " + MxAddon.v.b();
            } else {
                var6 = (String) "MXTOP 2.1.4";
                var5 = true;
            }
            this.S = Math.max(mx.addon.render.text.FontRegistry.b.k("FPS: " + MxAddon.v.b()), mx.addon.render.text.FontRegistry.b.k((String) "MXTOP 2.1.4"));
            this.T = mx.addon.render.text.FontRegistry.b.l();
            if (this.O.e(this.F())) {
                this.N = (this.N + 1) % 4;
                this.O.a();
            }
            float var7 = Math.min((float) this.O.c() / (float) this.F(), 1.0F);
            switch(this.N) {
                case 0:
                    this.R = this.E(this.T, 2.0F, var7);
                    this.Q = 2.0F;
                    break;
                case 1:
                    this.Q = this.E(2.0F, this.S, var7);
                    this.R = 2.0F;
                    break;
                case 2:
                    this.R = this.E(2.0F, this.T, var7);
                    this.Q = this.S;
                    break;
                case 3:
                    this.Q = this.E(this.S, 2.0F, var7);
                    this.R = this.T;
            }
            mx.addon.render.RenderUtils.eR(drawContext.pose(), var3, var4, this.Q, this.R);
            if (var5 && var6.length() > 0) {
                String var8 = var6.substring(0, 1);
                String var9 = var6.substring(1);
                float var10 = mx.addon.render.text.FontRegistry.b.k(var8);
                mx.addon.render.text.FontRegistry.b.c(drawContext.pose(), var8, (int) (var3 + this.S / 2.0F - mx.addon.render.text.FontRegistry.b.k(var6) / 2.0F), var4 + 2, this.H.a().getRGB());
                mx.addon.render.text.FontRegistry.b.c(drawContext.pose(), var9, (int) (var3 + this.S / 2.0F - mx.addon.render.text.FontRegistry.b.k(var6) / 2.0F + var10), var4 + 2, this.textColor.a().getRGB());
            } else {
                mx.addon.render.text.FontRegistry.b.c(drawContext.pose(), var6, (int) (var3 + this.S / 2.0F - mx.addon.render.text.FontRegistry.b.k(var6) / 2.0F), var4 + 2, this.textColor.a().getRGB());
            }
        }
    }

    public WaterMark() {
        super((String) "WaterMark", mx.addon.module.Category.HUD);
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(-5013249, true)));
        this.textColor = this.by(new mx.addon.setting.ColorSetting((String) "TextColor", new Color(255, 255, 255)));
        this.J = ResourceLocation.parse((String) "textures/watermarks/vape.png");
        this.K = ResourceLocation.parse((String) "textures/watermarks/wurstclient.png");
        this.L = ResourceLocation.parse((String) "textures/watermarks/rusherhack.png");
        this.M = ResourceLocation.parse((String) "textures/watermarks/pyro.png");
        this.N = 0;
        this.O = new mx.addon.math.CooldownTimer();
        this.P = 2.0F;
        this.aU((String) "水印");
        F = this;
    }

    static {
        NativeLoader.___(13, WaterMark.class);
        NativeRegistration.___13_40(WaterMark.class);
    }

    private static native Object G(char var0);
}
