/*
 * [去混淆] 原类: a.a.a.a.b.b.a.a
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline01
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.ShaderEffectManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.slf4j.Logger;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class RenderPipeline01 implements AutoCloseable {

    private boolean C;

    private boolean z;

    private ShaderInstance D;

    private int u;

    private int r;

    private int E;

    private boolean A;

    private final int[] p = new int[2];

    private int s;

    private int F;

    private static Logger m;

    private int w;

    private int t;

    private final ManagedCoreShader o;

    private boolean y;

    private int x;

    private boolean B;

    private static float n;

    private int v;

    private final int[] q = new int[2];

    public static boolean $skidonion$2087901376;

    public void v(float blurStrength) {
        RenderSystem.assertOnRenderThread();
        if (this.B) {
            throw new IllegalStateException((String) "LiquidGlassBackground has been closed");
        } else if (this.x++ == 0) {
            if (!this.z || !this.A) {
                this.A = true;
                this.y = false;
                RenderTarget var2 = Minecraft.getInstance().getMainRenderTarget();
                if (var2 != null && var2.frameBufferId >= 0 && var2.width > 0 && var2.height > 0) {
                    if (this.v != var2.width || this.w != var2.height) {
                        this.C = false;
                    }
                    this.v = var2.width;
                    this.w = var2.height;
                    ShaderInstance var3 = this.o.getProgram();
                    if (var3 != null && !this.C) {
                        try (RenderPipeline06 var4 = new RenderPipeline06()) {
                            GL13.glActiveTexture(33984);
                            if (var4.aF) {
                                GL33.glBindSampler(0, 0);
                            }
                            GL15.glBindBuffer(35052, 0);
                            this.C((this.v + 1) / 2, (this.w + 1) / 2);
                            this.D();
                            this.B(var3);
                            GL11.glDisable(3089);
                            GL30.glDisablei(3042, 0);
                            GL11.glDisable(2929);
                            GL11.glDisable(2960);
                            GL11.glDisable(2884);
                            GL11.glDisable(3058);
                            GL11.glDisable(36281);
                            GL11.glDisable(35977);
                            GL11.glDepthMask(false);
                            GL30.glColorMaski(0, true, true, true, true);
                            GL11.glPolygonMode(1032, 6914);
                            GL30.glBindFramebuffer(36008, var2.frameBufferId);
                            GL30.glBindFramebuffer(36009, this.q[0]);
                            GL30.glBlitFramebuffer(0, 0, this.v, this.w, 0, 0, this.t, this.u, 16384, 9729);
                            GL11.glViewport(0, 0, this.t, this.u);
                            GL20.glUseProgram(var3.getId());
                            GL20.glUniform1i(this.E, 0);
                            GL30.glBindVertexArray(this.r);
                            float var5 = Float.isFinite(blurStrength) ? Math.max(0.0F, Math.min(32.0F, blurStrength)) : 0.0F;
                            float var6 = var5 / 8.0F;
                            this.E(this.p[0], this.q[1], var6 / this.t, 0.0F);
                            this.E(this.p[1], this.q[0], 0.0F, var6 / this.u);
                            this.y = true;
                        } catch (RuntimeException var9) {
                            this.y = false;
                            this.C = true;
                            m.warn((String) "Liquid glass background unavailable until resize/resource reload", var9);
                        }
                    }
                }
            }
        }
    }

    private void C(int targetWidth, int targetHeight) {
        if (this.t != targetWidth || this.u != targetHeight || this.p[0] == 0) {
            int var3 = GL11.glGetInteger(3379);
            if (targetWidth <= var3 && targetHeight <= var3) {
                this.t = 0;
                this.u = 0;
                for (int var4 = 0; var4 < this.p.length; var4++) {
                    if (this.p[var4] == 0) {
                        this.p[var4] = GL11.glGenTextures();
                    }
                    if (this.q[var4] == 0) {
                        this.q[var4] = GL30.glGenFramebuffers();
                    }
                    GL11.glBindTexture(3553, this.p[var4]);
                    GL11.glTexParameteri(3553, 10241, 9729);
                    GL11.glTexParameteri(3553, 10240, 9729);
                    GL11.glTexParameteri(3553, 10242, 33071);
                    GL11.glTexParameteri(3553, 10243, 33071);
                    GL11.glTexParameteri(3553, 33085, 0);
                    GL11.glTexImage2D(3553, 0, 32856, targetWidth, targetHeight, 0, 6408, 5121, (ByteBuffer) null);
                    GL30.glBindFramebuffer(36160, this.q[var4]);
                    GL30.glFramebufferTexture2D(36160, 36064, 3553, this.p[var4], 0);
                    GL11.glReadBuffer(36064);
                    GL11.glDrawBuffer(36064);
                    int var5 = GL30.glCheckFramebufferStatus(36160);
                    if (var5 != 36053) {
                        throw new IllegalStateException("Incomplete liquid glass framebuffer: 0x" + Integer.toHexString(var5));
                    }
                }
                this.t = targetWidth;
                this.u = targetHeight;
            } else {
                throw new IllegalStateException((String) "Liquid glass background exceeds GL_MAX_TEXTURE_SIZE");
            }
        }
    }

    public int y() {
        return this.x() ? this.p[0] : 0;
    }

    public void u() {
        RenderSystem.assertOnRenderThread();
        if (!this.B) {
            this.x = 0;
            this.z = true;
            this.y = false;
            this.A = false;
        }
    }

    static {
        NativeLoader.___(76, RenderPipeline01.class);
        NativeRegistration.___76_40(RenderPipeline01.class);
    }

    public RenderPipeline01() {
        this.o = ShaderEffectManager.getInstance().manageCoreShader(ResourceLocation.fromNamespaceAndPath((String) "mx", (String) "liquidglass_blur"), DefaultVertexFormat.POSITION, shader -> {
            this.D = null;
            this.y = false;
            this.C = false;
        });
    }

    public int z() {
        return this.v;
    }

    private void B(ShaderInstance program) {
        if (this.D != program) {
            int var2 = GL20.glGetUniformLocation(program.getId(), (String) "InputSampler");
            int var3 = GL20.glGetUniformLocation(program.getId(), (String) "TexelStep");
            if (var2 >= 0 && var3 >= 0) {
                this.E = var2;
                this.F = var3;
                this.D = program;
            } else {
                throw new IllegalStateException((String) "Liquid glass blur shader is missing its sampler/step uniform");
            }
        }
    }

    private void D() {
        if (this.r == 0) {
            this.r = GL30.glGenVertexArrays();
            this.s = GL15.glGenBuffers();
            GL30.glBindVertexArray(this.r);
            GL15.glBindBuffer(34962, this.s);
            GL15.glBufferData(34962, new float[] { -1.0F, -1.0F, 0.0F, 3.0F, -1.0F, 0.0F, -1.0F, 3.0F, 0.0F }, 35044);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
        }
    }

    public boolean x() {
        return !this.B && this.x > 0 && this.y;
    }

    public void w() {
        RenderSystem.assertOnRenderThread();
        if (this.x > 0 && --this.x == 0 && !this.z) {
            this.y = false;
        }
    }

    @Override
    public void close() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (!this.B) {
            this.B = true;
            this.x = 0;
            this.F();
            ShaderEffectManager.getInstance().dispose(this.o);
        }
    }

    public void F() {
        RenderSystem.assertOnRenderThreadOrInit();
        if (this.x == 0) {
            this.y = false;
            this.C = false;
            for (int var1 = 0; var1 < this.p.length; var1++) {
                if (this.q[var1] != 0) {
                    GL30.glDeleteFramebuffers(this.q[var1]);
                    this.q[var1] = 0;
                }
                if (this.p[var1] != 0) {
                    RenderSystem.deleteTexture(this.p[var1]);
                    this.p[var1] = 0;
                }
            }
            if (this.r != 0) {
                GL30.glDeleteVertexArrays(this.r);
                this.r = 0;
            }
            if (this.s != 0) {
                GL15.glDeleteBuffers(this.s);
                this.s = 0;
            }
            this.v = this.w = this.t = this.u = 0;
            this.D = null;
        }
    }

    public int A() {
        return this.w;
    }

    private void E(int inputTexture, int outputFramebuffer, float stepX, float stepY) {
        GL30.glBindFramebuffer(36009, outputFramebuffer);
        GL11.glBindTexture(3553, inputTexture);
        GL20.glUniform2f(this.F, stepX, stepY);
        GL11.glDrawArrays(4, 0, 3);
    }

    private static native Object H(char var0);
}
