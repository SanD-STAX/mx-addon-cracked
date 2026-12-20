/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.c
 * [去混淆] 新类: mx.addon.module.SkyboxRenderer
 * [去混淆] 运行语义名: SkyboxRenderer（module；依据: static renderer used by Skybox module (static final ModuleSupport71 Ui; GL/shader matrix fields)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SkyboxRenderer {

    private int c;

    private boolean q;

    private float u;

    private int e;

    private float D;

    private long r;

    private float K;

    private float A;

    private float C;

    private int h;

    private int p;

    private int o;

    private float w;

    private static String O;

    private float M;

    private float I;

    private float H;

    private float G;

    private float B;

    private float L;

    private float x;

    private int a = -1;

    private float F;

    private int d;

    private float J;

    private float v;

    private static int t;

    private float y;

    private int n;

    private int i;

    private float N;

    private int j;

    private int l;

    private int k;

    private int g;

    private static int s;

    private static String P;

    private int f;

    private float z;

    private int b = -1;

    private float E;

    private int m;

    public static boolean $skidonion$2116008929;

    static {
        NativeLoader.___(219, SkyboxRenderer.class);
        NativeRegistration.___219_00(SkyboxRenderer.class);
    }

    private Vector3f n(float phi, float theta) {
        float var3 = (float) (Math.sin(phi) * Math.cos(theta));
        float var4 = (float) Math.cos(phi);
        float var5 = (float) (Math.sin(phi) * Math.sin(theta));
        return new Vector3f(var3, var4, var5);
    }

    public void a(float v) {
        this.u = v;
    }

    private void l() {
        ArrayList var1 = new ArrayList();
        for (int var2 = 0; var2 < 32; var2++) {
            float var3 = var2 / 32.0F * (float) Math.PI;
            float var4 = (var2 + 1) / 32.0F * (float) Math.PI;
            for (int var5 = 0; var5 < 64; var5++) {
                float var6 = var5 / 64.0F * (float) (Math.PI * 2);
                float var7 = (var5 + 1) / 64.0F * (float) (Math.PI * 2);
                Vector3f var8 = this.n(var3, var6);
                Vector3f var9 = this.n(var3, var7);
                Vector3f var10 = this.n(var4, var7);
                Vector3f var11 = this.n(var4, var6);
                this.m(var1, var8);
                this.m(var1, var9);
                this.m(var1, var10);
                this.m(var1, var8);
                this.m(var1, var10);
                this.m(var1, var11);
            }
        }
        float[] var12 = new float[var1.size()];
        for (int var13 = 0; var13 < var12.length; var13++) {
            var12[var13] = (Float) var1.get(var13);
        }
        this.d = var12.length / 3;
        this.b = GL30.glGenVertexArrays();
        this.c = GL30.glGenBuffers();
        GL30.glBindVertexArray(this.b);
        GL30.glBindBuffer(34962, this.c);
        GL30.glBufferData(34962, var12, 35044);
        GL20.glEnableVertexAttribArray(0);
        GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
        GL30.glBindVertexArray(0);
    }

    private void k() {
        if (!this.q) {
            try {
                int var1 = this.o(35633, (String) "#version 150 core");
                int var2 = this.o(35632, (String) "#version 150 core");
                this.a = GL20.glCreateProgram();
                GL20.glAttachShader(this.a, var1);
                GL20.glAttachShader(this.a, var2);
                GL20.glBindAttribLocation(this.a, 0, (String) "Position");
                GL20.glLinkProgram(this.a);
                if (GL20.glGetProgrami(this.a, 35714) == 0) {
                    throw new RuntimeException("Shader link error: " + GL20.glGetProgramInfoLog(this.a));
                }
                GL20.glDeleteShader(var1);
                GL20.glDeleteShader(var2);
                this.e = GL20.glGetUniformLocation(this.a, (String) "ProjMat");
                this.f = GL20.glGetUniformLocation(this.a, (String) "ViewRotMat");
                this.g = GL20.glGetUniformLocation(this.a, (String) "uTime");
                this.h = GL20.glGetUniformLocation(this.a, (String) "uSunDir");
                this.i = GL20.glGetUniformLocation(this.a, (String) "uBeamStrength");
                this.j = GL20.glGetUniformLocation(this.a, (String) "uCloudCoverage");
                this.k = GL20.glGetUniformLocation(this.a, (String) "uCloudScale");
                this.l = GL20.glGetUniformLocation(this.a, (String) "uZenithColor");
                this.m = GL20.glGetUniformLocation(this.a, (String) "uHorizonColor");
                this.n = GL20.glGetUniformLocation(this.a, (String) "uNadirColor");
                this.o = GL20.glGetUniformLocation(this.a, (String) "uSunColor");
                this.p = GL20.glGetUniformLocation(this.a, (String) "uBeamColor");
                this.l();
                this.r = System.currentTimeMillis();
                this.q = true;
                System.out.println("[SunsetSky] 着色器初始化成功, program=" + this.a + ", vertexCount=" + this.d + ", uProjMat=" + this.e + ", uRotMat=" + this.f);
            } catch (Exception var3) {
                System.err.println("[SunsetSky] 着色器初始化失败: " + var3.getMessage());
                var3.printStackTrace();
                this.q = false;
            }
        }
    }

    public void g(float r, float g, float b) {
        this.C = r;
        this.D = g;
        this.E = b;
    }

    public void d(float v) {
        this.x = v;
    }

    public void b(float v) {
        this.v = v;
    }

    public void i(float r, float g, float b) {
        this.I = r;
        this.J = g;
        this.K = b;
    }

    public void p(PoseStack matrices, Matrix4f projectionMatrix) {
        this.k();
        if (this.q && this.a >= 0) {
            float var3 = (float) (System.currentTimeMillis() - this.r) / 1000.0F;
            Matrix4f var4 = new Matrix4f();
            if (mx.addon.render.MinecraftHolder.Bh.gameRenderer.getMainCamera() != null) {
                Quaternionf var5 = new Quaternionf(mx.addon.render.MinecraftHolder.Bh.gameRenderer.getMainCamera().rotation());
                var4.rotation(var5).invert();
            } else {
                var4.identity();
            }
            float var12 = this.u * (float) (Math.PI / 2);
            float var6 = this.v * (float) (Math.PI * 2);
            float var7 = (float) (Math.cos(var12) * Math.sin(var6));
            float var8 = (float) Math.sin(var12);
            float var9 = (float) (Math.cos(var12) * Math.cos(var6));
            float var10 = (float) Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
            if (var10 < 0.001F) {
                var10 = 1.0F;
            }
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
            GL20.glUseProgram(this.a);
            if (this.g >= 0) {
                GL20.glUniform1f(this.g, var3);
            }
            if (this.e >= 0) {
                float[] var11 = new float[16];
                projectionMatrix.get(var11);
                GL20.glUniformMatrix4fv(this.e, false, var11);
            }
            if (this.f >= 0) {
                float[] var13 = new float[16];
                var4.get(var13);
                GL20.glUniformMatrix4fv(this.f, false, var13);
            }
            if (this.h >= 0) {
                GL20.glUniform3f(this.h, var7 / var10, var8 / var10, var9 / var10);
            }
            if (this.i >= 0) {
                GL20.glUniform1f(this.i, this.w);
            }
            if (this.j >= 0) {
                GL20.glUniform1f(this.j, this.x);
            }
            if (this.k >= 0) {
                GL20.glUniform1f(this.k, this.y);
            }
            if (this.l >= 0) {
                GL20.glUniform3f(this.l, this.z, this.A, this.B);
            }
            if (this.m >= 0) {
                GL20.glUniform3f(this.m, this.C, this.D, this.E);
            }
            if (this.n >= 0) {
                GL20.glUniform3f(this.n, this.F, this.G, this.H);
            }
            if (this.o >= 0) {
                GL20.glUniform3f(this.o, this.I, this.J, this.K);
            }
            if (this.p >= 0) {
                GL20.glUniform3f(this.p, this.L, this.M, this.N);
            }
            GL30.glBindVertexArray(this.b);
            GL11.glDrawArrays(4, 0, this.d);
            GL30.glBindVertexArray(0);
            GL20.glUseProgram(0);
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private void m(ArrayList verts, Vector3f p) {
        verts.add(p.x);
        verts.add(p.y);
        verts.add(p.z);
    }

    private int o(int type, String source) {
        int var3 = GL20.glCreateShader(type);
        GL20.glShaderSource(var3, source);
        GL20.glCompileShader(var3);
        if (GL20.glGetShaderi(var3, 35713) == 0) {
            String var4 = GL20.glGetShaderInfoLog(var3);
            GL20.glDeleteShader(var3);
            throw new RuntimeException("Shader compile error: " + var4);
        } else {
            return var3;
        }
    }

    public void e(float v) {
        this.y = v;
    }

    public void c(float v) {
        this.w = v;
    }

    public void j(float r, float g, float b) {
        this.L = r;
        this.M = g;
        this.N = b;
    }

    public void f(float r, float g, float b) {
        this.z = r;
        this.A = g;
        this.B = b;
    }

    public void h(float r, float g, float b) {
        this.F = r;
        this.G = g;
        this.H = b;
    }

    public SkyboxRenderer() {
        this.c = -1;
        this.d = 0;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = false;
        this.r = -1L;
        this.u = 0.2F;
        this.v = 0.5F;
        this.w = 0.15F;
        this.x = 0.55F;
        this.y = 0.6F;
        this.z = 0.28F;
        this.A = 0.16F;
        this.B = 0.38F;
        this.C = 1.0F;
        this.D = 0.62F;
        this.E = 0.25F;
        this.F = 0.55F;
        this.G = 0.25F;
        this.H = 0.15F;
        this.I = 1.0F;
        this.J = 0.85F;
        this.K = 0.5F;
        this.L = 1.0F;
        this.M = 0.85F;
        this.N = 0.45F;
    }

    private static native Object q(char var0);
}
