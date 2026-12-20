/*
 * [去混淆] 原类: a.a.a.a.b.b.a.e
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline05
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.pipeline.TextureTarget;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import org.lwjgl.opengl.GL30;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RenderPipeline05 {

    private RenderTarget i;

    public static ManagedCoreShader j;

    private SamplerUniform h;

    private Uniform2f a;

    private Uniform4f g;

    private Uniform2f b;

    private Uniform1f c;

    private Uniform2f d;

    private Uniform1f f;

    private Uniform1f e;

    public static boolean $skidonion$1937531665;

    static {
        NativeLoader.___(339, RenderPipeline05.class);
        NativeRegistration.___339_00(RenderPipeline05.class);
    }

    public void b() {
        RenderTarget var1 = Minecraft.getInstance().getMainRenderTarget();
        this.i.bindWrite(false);
        GL30.glBindFramebuffer(36008, var1.frameBufferId);
        GL30.glBlitFramebuffer(0, 0, var1.width, var1.height, 0, 0, var1.width, var1.height, 16384, 9729);
        var1.bindWrite(false);
        if (this.i != null && (this.i.width != mx.addon.render.MinecraftHolder.Bh.getWindow().getWidth() || this.i.height != mx.addon.render.MinecraftHolder.Bh.getWindow().getHeight())) {
            this.i.resize(mx.addon.render.MinecraftHolder.Bh.getWindow().getWidth(), mx.addon.render.MinecraftHolder.Bh.getWindow().getHeight(), Minecraft.ON_OSX);
        }
        this.d.set(var1.width, var1.height);
        this.h.set(this.i.getColorTextureId());
        RenderSystem.setShader(j::getProgram);
    }

    protected void c() {
        this.d = j.findUniform2f((String) "InputResolution");
        this.e = j.findUniform1f((String) "Brightness");
        this.f = j.findUniform1f((String) "Quality");
        this.g = j.findUniform4f((String) "color1");
        this.a = j.findUniform2f((String) "uSize");
        this.b = j.findUniform2f((String) "uLocation");
        this.c = j.findUniform1f((String) "radius");
        this.h = j.findSampler((String) "InputSampler");
        mx.addon.render.WindowResizeCallback.a.register((mx.addon.render.WindowResizeCallback) (client, window) -> {
            if (this.i != null) {
                this.i.resize(window.getWidth(), window.getHeight(), Minecraft.ON_OSX);
            }
        });
    }

    public void a(float x, float y, float width, float height, float r, Color c1, float blurStrenth, float blurOpacity) {
        if (this.i == null) {
            this.i = new TextureTarget(mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth(), mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight(), false, Minecraft.ON_OSX);
        }
        float var9 = (float) mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScale();
        this.c.set(r * var9);
        this.b.set(x * var9, -y * var9 + mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() * var9 - height * var9);
        this.a.set(width * var9, height * var9);
        this.e.set(blurOpacity);
        this.f.set(blurStrenth);
        this.g.set(c1.getRed() / 255.0F, c1.getGreen() / 255.0F, c1.getBlue() / 255.0F, 1.0F);
        this.h.set(this.i.getColorTextureId());
    }

    public RenderPipeline05() {
        this.c();
    }

    private static native Object e(char var0);
}
