/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.g
 * [去混淆] 新类: mx.addon.module.SkyboxShaderRenderer
 * [去混淆] 运行语义名: SkyboxShaderRenderer（module；依据: Skybox shader uniform/vertex renderer (ManagedCoreShader/Uniform1f/Uniform3f)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexBuffer.Usage;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.uniform.Uniform1f;
import org.ladysnake.satin.api.managed.uniform.Uniform3f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SkyboxShaderRenderer {

    private VertexBuffer q;

    private float n;

    private final int r;

    private final Uniform1f i;

    private final Uniform3f f;

    private final int s;

    private float o;

    private final Uniform3f d;

    private final Uniform3f g;

    private final float t;

    public static ManagedCoreShader a;

    private final Uniform1f k;

    private final Uniform1f h;

    private final Uniform1f c;

    private float m;

    private long l = -1L;

    private float p;

    private final Uniform3f b;

    private final Uniform1f j;

    private final Uniform3f e;

    public static boolean $skidonion$455452395;

    public void c(float v) {
        this.o = v;
    }

    public void b(float v) {
        this.n = v;
    }

    private void f() {
        if (this.q == null) {
            Tesselator var1 = Tesselator.getInstance();
            BufferBuilder var2 = var1.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
            for (int var3 = 0; var3 < 24; var3++) {
                float var4 = var3 / 24.0F * (float) (Math.PI / 2);
                float var5 = (var3 + 1) / 24.0F * (float) (Math.PI / 2);
                for (int var6 = 0; var6 < 48; var6++) {
                    float var7 = var6 / 48.0F * (float) (Math.PI * 2);
                    float var8 = (var6 + 1) / 48.0F * (float) (Math.PI * 2);
                    float var9 = var6 / 48.0F;
                    float var10 = (var6 + 1) / 48.0F;
                    float var11 = 1.0F - var3 / 24.0F;
                    float var12 = 1.0F - (var3 + 1) / 24.0F;
                    Vector3f var13 = this.g(var4, var7);
                    Vector3f var14 = this.g(var4, var8);
                    Vector3f var15 = this.g(var5, var8);
                    Vector3f var16 = this.g(var5, var7);
                    var2.addVertex(var13.x, var13.y, var13.z).setUv(var9, var11);
                    var2.addVertex(var14.x, var14.y, var14.z).setUv(var10, var11);
                    var2.addVertex(var15.x, var15.y, var15.z).setUv(var10, var12);
                    var2.addVertex(var16.x, var16.y, var16.z).setUv(var9, var12);
                }
            }
            MeshData var17 = var2.buildOrThrow();
            this.q = new VertexBuffer(Usage.STATIC);
            this.q.bind();
            this.q.upload(var17);
            VertexBuffer.unbind();
        }
    }

    public void e(PoseStack matrices, Matrix4f projectionMatrix, Vec3 cameraPos) {
        if (cameraPos != null) {
            if (this.l < 0L) {
                this.l = System.currentTimeMillis();
            }
            float var4 = (float) (System.currentTimeMillis() - this.l) / 1000.0F;
            long var5 = mx.addon.render.MinecraftHolder.Bh.level != null ? mx.addon.render.MinecraftHolder.Bh.level.getDayTime() : 6000L;
            float var7 = (float) (var5 % 24000L / 24000.0 * Math.PI * 2.0);
            float var8 = (float) Math.cos(var7);
            float var9 = (float) Math.sin(var7);
            float var10 = 0.3F;
            float var11 = (float) Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
            this.e.set(var8 / var11, var9 / var11, var10 / var11);
            this.b.set((float) cameraPos.x, (float) cameraPos.y, (float) cameraPos.z);
            this.c.set(var4);
            this.d.set(1.0F, 0.0F, 0.5F);
            this.f.set(1.0F, 1.0F, 1.0F);
            this.g.set(0.55F, 0.6F, 0.7F);
            this.h.set(this.m);
            this.i.set(this.n);
            this.j.set(this.o);
            this.k.set(this.p);
            this.f();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.setShader(a::getProgram);
            this.q.bind();
            this.q.drawWithShader(matrices.last().pose(), projectionMatrix, a.getProgram());
            VertexBuffer.unbind();
            RenderSystem.depthMask(true);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();
        }
    }

    public void d(float v) {
        this.p = v;
    }

    private Vector3f g(float phi, float theta) {
        float var3 = (float) (Math.sin(phi) * Math.cos(theta));
        float var4 = (float) Math.cos(phi);
        float var5 = (float) (Math.sin(phi) * Math.sin(theta));
        return new Vector3f(var3 * 800.0F, var4 * 800.0F, var5 * 800.0F);
    }

    static {
        NativeLoader.___(440, SkyboxShaderRenderer.class);
        NativeRegistration.___440_60(SkyboxShaderRenderer.class);
    }

    public void a(float v) {
        this.m = v;
    }

    public SkyboxShaderRenderer() {
        this.m = 0.45F;
        this.n = 1.0F;
        this.o = 100.0F;
        this.p = 40.0F;
        this.r = 24;
        this.s = 48;
        this.t = 800.0F;
        this.b = a.findUniform3f((String) "camPos");
        this.c = a.findUniform1f((String) "uTime");
        this.d = a.findUniform3f((String) "uWind");
        this.e = a.findUniform3f((String) "sunDir");
        this.f = a.findUniform3f((String) "uColorA");
        this.g = a.findUniform3f((String) "uColorB");
        this.h = a.findUniform1f((String) "coverage");
        this.i = a.findUniform1f((String) "density");
        this.j = a.findUniform1f((String) "cloudAltitude");
        this.k = a.findUniform1f((String) "cloudThickness");
    }

    private static native Object h(char var0);
}
