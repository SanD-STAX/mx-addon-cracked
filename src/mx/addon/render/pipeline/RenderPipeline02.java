/*
 * [去混淆] 原类: a.a.a.a.b.b.a.b
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline02
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import mx.addon.module.Colors;
import mx.addon.module.HudEditor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RenderPipeline02 {

    private Uniform1f d;

    private Uniform4f i;

    private Uniform4f k;

    private Uniform1f e;

    private Uniform1f g;

    public static ManagedCoreShader l;

    private Uniform4f j;

    private Uniform1f f;

    private Uniform4f h;

    private Uniform2f b;

    private Uniform1f c;

    private Uniform2f a;

    public static boolean $skidonion$71710990;

    public void b() {
        RenderSystem.setShader(l::getProgram);
    }

    public void c() {
        this.a = l.findUniform2f((String) "uSize");
        this.b = l.findUniform2f((String) "uLocation");
        this.c = l.findUniform1f((String) "radius");
        this.d = l.findUniform1f((String) "blend");
        this.e = l.findUniform1f((String) "alpha");
        this.h = l.findUniform4f((String) "color1");
        this.i = l.findUniform4f((String) "color2");
        this.j = l.findUniform4f((String) "color3");
        this.k = l.findUniform4f((String) "color4");
        this.f = l.findUniform1f((String) "outline");
        this.g = l.findUniform1f((String) "glow");
    }

    public void a(float x, float y, float width, float height, float r, float externalAlpha, float internalAlpha) {
        float var8 = (float) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale();
        this.c.set(r * var8);
        this.b.set(x * var8, -y * var8 + mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() * var8 - height * var8);
        this.a.set(width * var8, height * var8);
        Color var9 = Colors.MH.lV(270.0);
        Color var10 = Colors.MH.lV(0.0);
        Color var11 = Colors.MH.lV(180.0);
        Color var12 = Colors.MH.lV(90.0);
        this.h.set(var9.getRed() / 255.0F, var9.getGreen() / 255.0F, var9.getBlue() / 255.0F, externalAlpha);
        this.i.set(var10.getRed() / 255.0F, var10.getGreen() / 255.0F, var10.getBlue() / 255.0F, externalAlpha);
        this.j.set(var11.getRed() / 255.0F, var11.getGreen() / 255.0F, var11.getBlue() / 255.0F, externalAlpha);
        this.k.set(var12.getRed() / 255.0F, var12.getGreen() / 255.0F, var12.getBlue() / 255.0F, externalAlpha);
        this.d.set(HudEditor.rD.rI.P());
        this.f.set(HudEditor.rD.rJ.P());
        this.g.set(HudEditor.rD.rK.P());
        this.e.set(internalAlpha);
    }

    public RenderPipeline02() {
        this.c();
    }

    static {
        NativeLoader.___(124, RenderPipeline02.class);
        NativeRegistration.___124_40(RenderPipeline02.class);
    }

    private static native Object d(char var0);
}
