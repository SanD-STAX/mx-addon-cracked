/*
 * [去混淆] 原类: a.a.a.a.b.b.a.c
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline03
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import mx.addon.module.Colors;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RenderPipeline03 {

    public static ManagedCoreShader h;

    private Uniform4f d;

    private Uniform4f e;

    private Uniform4f g;

    private Uniform2f a;

    private Uniform2f b;

    private Uniform1f c;

    private Uniform4f f;

    public static boolean $skidonion$1594928634;

    static {
        NativeLoader.___(175, RenderPipeline03.class);
        NativeRegistration.___175_00(RenderPipeline03.class);
    }

    public void b(float x, float y, float width, float height, float r, float alpha, Color c1, Color c2, Color c3, Color c4) {
        int var11 = (Integer) mx.addon.render.MinecraftHolder.Bh.options.guiScale().get();
        this.c.set(r * var11);
        this.b.set(x * var11, -y * var11 + mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() * var11 - height * var11);
        this.a.set(width * var11, height * var11);
        this.d.set(c1.getRed() / 255.0F, c1.getGreen() / 255.0F, c1.getBlue() / 255.0F, alpha);
        this.e.set(c2.getRed() / 255.0F, c2.getGreen() / 255.0F, c2.getBlue() / 255.0F, alpha);
        this.f.set(c3.getRed() / 255.0F, c3.getGreen() / 255.0F, c3.getBlue() / 255.0F, alpha);
        this.g.set(c4.getRed() / 255.0F, c4.getGreen() / 255.0F, c4.getBlue() / 255.0F, alpha);
    }

    public void c() {
        RenderSystem.setShader(h::getProgram);
    }

    public void a(float x, float y, float width, float height, float r, float alpha) {
        float var7 = (float) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale();
        this.c.set(r * var7);
        this.b.set(x * var7, -y * var7 + mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() * var7 - height * var7);
        this.a.set(width * var7, height * var7);
        Color var8 = Colors.MH.lV(270.0);
        Color var9 = Colors.MH.lV(0.0);
        Color var10 = Colors.MH.lV(180.0);
        Color var11 = Colors.MH.lV(90.0);
        this.d.set(var8.getRed() / 255.0F, var8.getGreen() / 255.0F, var8.getBlue() / 255.0F, alpha);
        this.e.set(var9.getRed() / 255.0F, var9.getGreen() / 255.0F, var9.getBlue() / 255.0F, alpha);
        this.f.set(var10.getRed() / 255.0F, var10.getGreen() / 255.0F, var10.getBlue() / 255.0F, alpha);
        this.g.set(var11.getRed() / 255.0F, var11.getGreen() / 255.0F, var11.getBlue() / 255.0F, alpha);
    }

    protected void d() {
        this.a = h.findUniform2f((String) "uSize");
        this.b = h.findUniform2f((String) "uLocation");
        this.c = h.findUniform1f((String) "radius");
        this.d = h.findUniform4f((String) "color1");
        this.e = h.findUniform4f((String) "color2");
        this.f = h.findUniform4f((String) "color3");
        this.g = h.findUniform4f((String) "color4");
    }

    public RenderPipeline03() {
        this.d();
    }

    private static native Object e(char var0);
}
