/*
 * [去混淆] 原类: a.a.a.a.b.b.a.f
 * [去混淆] 新类: mx.addon.render.pipeline.RenderPipeline06
 * [去混淆] 角色: RenderPipeline helper
 */
package mx.addon.render.pipeline;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class RenderPipeline06 implements AutoCloseable {

    public final int aG;

    public final boolean aw;

    public final boolean aC;

    public final int[] at;

    public final boolean aD;

    public final int[] au;

    public final boolean[] aE;

    public final boolean aF;

    public final boolean ax;

    public final int r;

    public final boolean av;

    public final int ar;

    public final int an;

    public final boolean az;

    public final boolean aB;

    public final int aH;

    public final boolean ay;

    public final int ap;

    public final int aq;

    public final boolean aA;

    public final int[] as;

    public final int ao;

    public final int am = GL11.glGetInteger(36010);

    @Override
    public void close() {
        GL30.glBindFramebuffer(36008, this.am);
        GL30.glBindFramebuffer(36009, this.an);
        GL11.glViewport(this.as[0], this.as[1], this.as[2], this.as[3]);
        GL11.glScissor(this.at[0], this.at[1], this.at[2], this.at[3]);
        GL20.glUseProgram(this.ao);
        GL30.glBindVertexArray(this.r);
        GL15.glBindBuffer(34962, this.aq);
        GL15.glBindBuffer(35052, this.ar);
        GL13.glActiveTexture(33984);
        GL11.glBindTexture(3553, this.aG);
        if (this.aF) {
            GL33.glBindSampler(0, this.aH);
        }
        GL13.glActiveTexture(this.ap);
        GL11.glDepthMask(this.aD);
        GL30.glColorMaski(0, this.aE[0], this.aE[1], this.aE[2], this.aE[3]);
        if (this.au[1] != 0 && this.au[0] != this.au[1]) {
            GL11.glPolygonMode(1028, this.au[0]);
            GL11.glPolygonMode(1029, this.au[1]);
        } else {
            GL11.glPolygonMode(1032, this.au[0]);
        }
        if (this.av) {
            GL30.glEnablei(3042, 0);
        } else {
            GL30.glDisablei(3042, 0);
        }
        ao(2929, this.aw);
        ao(2960, this.ax);
        ao(2884, this.ay);
        ao(3089, this.az);
        ao(3058, this.aA);
        ao(36281, this.aB);
        ao(35977, this.aC);
    }

    public RenderPipeline06() {
        this.an = GL11.glGetInteger(36006);
        this.ao = GL11.glGetInteger(35725);
        this.ap = GL11.glGetInteger(34016);
        this.r = GL11.glGetInteger(34229);
        this.aq = GL11.glGetInteger(34964);
        this.ar = GL11.glGetInteger(35055);
        this.as = new int[4];
        this.at = new int[4];
        this.au = new int[2];
        this.av = GL30.glIsEnabledi(3042, 0);
        this.aw = GL11.glIsEnabled(2929);
        this.ax = GL11.glIsEnabled(2960);
        this.ay = GL11.glIsEnabled(2884);
        this.az = GL11.glIsEnabled(3089);
        this.aA = GL11.glIsEnabled(3058);
        this.aB = GL11.glIsEnabled(36281);
        this.aC = GL11.glIsEnabled(35977);
        this.aD = GL11.glGetBoolean(2930);
        this.aE = new boolean[4];
        this.aF = GL.getCapabilities().OpenGL33 || GL.getCapabilities().GL_ARB_sampler_objects;
        GL11.glGetIntegerv(2978, this.as);
        GL11.glGetIntegerv(3088, this.at);
        GL11.glGetIntegerv(2880, this.au);
        MemoryStack var1 = MemoryStack.stackPush();
        try {
            ByteBuffer var2 = var1.malloc(4);
            GL30.glGetBooleani_v(3107, 0, var2);
            for (int var3 = 0; var3 < this.aE.length; var3++) {
                this.aE[var3] = var2.get(var3) != 0;
            }
        } catch (Throwable var10) {
            if (var1 != null) {
                try {
                    var1.close();
                } catch (Throwable var8) {
                    var10.addSuppressed(var8);
                }
            }
            throw var10;
        }
        if (var1 != null) {
            var1.close();
        }
        GL13.glActiveTexture(33984);
        try {
            this.aG = GL11.glGetInteger(32873);
            this.aH = this.aF ? GL30.glGetIntegeri(35097, 0) : 0;
        } finally {
            GL13.glActiveTexture(this.ap);
        }
    }

    static {
        NativeLoader.___(438, RenderPipeline06.class);
        NativeRegistration.___438_20(RenderPipeline06.class);
    }

    public static void ao(int capability, boolean enabled) {
        if (enabled) {
            GL11.glEnable(capability);
        } else {
            GL11.glDisable(capability);
        }
    }
}
