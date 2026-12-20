/*
 * [去混淆] 原类: a.a.a.a.b.b.a.d
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline04
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.ShaderEffectManager;
import org.ladysnake.satin.api.managed.uniform.SamplerUniform;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform2f;
import org.ladysnake.satin.api.managed.uniform.Uniform4f;
import org.ladysnake.satin.api.managed.uniform.UniformMat4;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class RenderPipeline04 implements AutoCloseable {

    private final Uniform1f ab;

    private final Uniform1f ad;

    private final SamplerUniform aj;

    private final Uniform4f ag;

    private final Uniform1f Y;

    private final Uniform2f S;

    private final Uniform2f T;

    private final Uniform1f W;

    private final ManagedCoreShader Q;

    private final Uniform1f ac;

    private final Uniform1f X;

    private final UniformMat4 R;

    private final Uniform1f ae;

    private final Uniform4f ah;

    private final long aa = System.nanoTime();

    private final Uniform1f V;

    private boolean B;

    private boolean al;

    private final Uniform1f Z;

    private final Matrix4f ak = new Matrix4f();

    private final Uniform4f af;

    private final Uniform4f ai;

    private final Uniform2f U;

    public static float P;

    public static boolean $skidonion$194436361;

    @Override
    public void close() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (!this.B) {
            this.B = true;
            ShaderEffectManager.getInstance().dispose(this.Q);
        }
    }

    static {
        NativeLoader.___(256, RenderPipeline04.class);
        NativeRegistration.___256_10(RenderPipeline04.class);
    }

    private static float am(float value, float fallback) {
        return Float.isFinite(value) ? value : fallback;
    }

    private static float al(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, am(value, minimum)));
    }

    private static void ak(Uniform4f uniform, Color tint, float red, float green, float blue, float amount) {
        float var6 = 1.0F - amount;
        uniform.set(tint.getRed() / 255.0F * var6 + red * amount, tint.getGreen() / 255.0F * var6 + green * amount, tint.getBlue() / 255.0F * var6 + blue * amount, 1.0F);
    }

    public boolean x() {
        return !this.B && this.Q.getProgram() != null;
    }

    public RenderPipeline04() {
        this.al = true;
        this.Q = ShaderEffectManager.getInstance().manageCoreShader(ResourceLocation.fromNamespaceAndPath((String) "mx", (String) "liquidglass"), DefaultVertexFormat.POSITION);
        this.R = this.Q.findUniformMat4((String) "InversePose");
        this.S = this.Q.findUniform2f((String) "Location");
        this.T = this.Q.findUniform2f((String) "Size");
        this.U = this.Q.findUniform2f((String) "InputResolution");
        this.V = this.Q.findUniform1f((String) "Radius");
        this.W = this.Q.findUniform1f((String) "SurfaceAlpha");
        this.X = this.Q.findUniform1f((String) "Opacity");
        this.Y = this.Q.findUniform1f((String) "BlurStrength");
        this.Z = this.Q.findUniform1f((String) "Time");
        this.ab = this.Q.findUniform1f((String) "Refraction");
        this.ac = this.Q.findUniform1f((String) "BorderThickness");
        this.ad = this.Q.findUniform1f((String) "HighlightStrength");
        this.ae = this.Q.findUniform1f((String) "BackgroundReady");
        this.af = this.Q.findUniform4f((String) "TintTopLeft");
        this.ag = this.Q.findUniform4f((String) "TintTopRight");
        this.ah = this.Q.findUniform4f((String) "TintBottomLeft");
        this.ai = this.Q.findUniform4f((String) "TintBottomRight");
        this.aj = this.Q.findSampler((String) "InputSampler");
    }

    public void ah(PoseStack matrices, float x, float y, float width, float height, float radius, float alpha, float blurStrength, float refraction, float borderThickness, float highlightStrength, Color tint, RenderPipeline01 background) {
        RenderSystem.assertOnRenderThread();
        if (this.B) {
            throw new IllegalStateException((String) "LiquidGlassShader has been closed");
        } else {
            Objects.requireNonNull(matrices, (String) "matrices");
            Objects.requireNonNull(tint, (String) "tint");
            this.ak.set(matrices.last().pose());
            float var14 = this.ak.determinant();
            this.al = Float.isFinite(var14) && Math.abs(var14) > 1.0E-8F && Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(width) && Float.isFinite(height) && width > 0.0F && height > 0.0F;
            if (this.al) {
                this.ak.invert();
            } else {
                this.ak.identity();
            }
            this.R.set(this.ak);
            this.S.set(am(x, 0.0F), am(y, 0.0F));
            float var15 = Math.max(0.001F, am(width, 0.001F));
            float var16 = Math.max(0.001F, am(height, 0.001F));
            this.T.set(var15, var16);
            this.V.set(al(radius, 0.0F, Math.min(var15, var16) * 0.5F));
            this.W.set(al(alpha, 0.0F, 1.0F));
            this.X.set(this.al ? 1.0F : 0.0F);
            this.Y.set(al(blurStrength, 0.0F, 32.0F));
            double var17 = (System.nanoTime() - this.aa) * 1.0E-9 * 0.32;
            this.Z.set((float) (var17 % (Math.PI * 2)));
            this.ab.set(al(refraction, 0.0F, 8.0F));
            this.ac.set(al(borderThickness, 0.0F, 4.0F));
            this.ad.set(al(highlightStrength, 0.0F, 2.0F));
            ak(this.af, tint, 0.9F, 0.95F, 1.0F, 0.18F);
            ak(this.ag, tint, 0.77F, 0.86F, 1.0F, 0.1F);
            ak(this.ah, tint, 0.66F, 0.77F, 0.94F, 0.07F);
            ak(this.ai, tint, 0.92F, 0.84F, 0.98F, 0.12F);
            boolean var19 = background != null && background.x();
            this.ae.set(var19 ? 1.0F : 0.0F);
            this.aj.set(var19 ? background.y() : 0);
            if (var19) {
                this.U.set(Math.max(1, background.z()), Math.max(1, background.A()));
            } else {
                RenderTarget var20 = Minecraft.getInstance().getMainRenderTarget();
                this.U.set(var20 == null ? 1.0F : Math.max(1, var20.width), var20 == null ? 1.0F : Math.max(1, var20.height));
            }
        }
    }

    public void aj() {
        RenderSystem.assertOnRenderThread();
        ShaderInstance var1 = this.B ? null : this.Q.getProgram();
        if (var1 == null) {
            throw new IllegalStateException((String) "Liquid glass shader is not loaded");
        } else {
            RenderSystem.setShader(() -> var1);
        }
    }

    public void ai(float value) {
        RenderSystem.assertOnRenderThread();
        this.X.set(this.al ? al(value, 0.0F, 1.0F) : 0.0F);
    }

    private static native Object ao(char var0);
}
