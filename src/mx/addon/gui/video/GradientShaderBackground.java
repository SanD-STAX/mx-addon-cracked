/*
 * [去混淆] 原类: a.a.a.b.c.a.c
 * [去混淆] 新类: mx.addon.gui.video.GradientShaderBackground
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.video;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class GradientShaderBackground {

    private boolean i;

    private int c;

    private static GradientShaderBackground a;

    private int f;

    private static String n;

    private int e;

    private static float[][] k;

    private static float[][] l;

    private int d;

    private long j;

    private int g;

    private int b = -1;

    private int h;

    private static String m;

    static Object o;

    static {
        // [deobfuscated] recovered string pool (9 entries)
      o = new Object[] { "#version 150 core\nuniform float time;\nuniform vec2 resolution;\nuniform vec4 colorA;\nuniform vec4 colorB;\nin vec2 vUv;\nout vec4 fragColor;\nvoid main() {\n    vec2 uv = vUv;\n    float y = uv.y;\n    float base = smoothstep(0.0, 1.0, y);\n    vec3 col = mix(colorA.rgb, colorB.rgb, base);\n    float wave = sin(uv.x * 14.0 + time * 2.2) * 0.04 + sin(uv.x * 5.0 - time * 1.4) * 0.02;\n    col += mix(colorA.rgb, colorB.rgb, smoothstep(0.0, 1.0, y + wave)) * 0.25;\n    float glow = exp(-pow((uv.x - 0.5) * 3.0, 2.0)) * 0.08;\n    col += glow * mix(colorA.rgb, colorB.rgb, base);\n    fragColor = vec4(col, 1.0);\n}\n", "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n", "Position", "time", "resolution", "colorA", "colorB", "ProjMat", "ModelViewMat" };

        n = "#version 150 core\nuniform float time;\nuniform vec2 resolution;\nuniform vec4 colorA;\nuniform vec4 colorB;\nin vec2 vUv;\nout vec4 fragColor;\nvoid main() {\n    vec2 uv = vUv;\n    float y = uv.y;\n    float base = smoothstep(0.0, 1.0, y);\n    vec3 col = mix(colorA.rgb, colorB.rgb, base);\n    float wave = sin(uv.x * 14.0 + time * 2.2) * 0.04 + sin(uv.x * 5.0 - time * 1.4) * 0.02;\n    col += mix(colorA.rgb, colorB.rgb, smoothstep(0.0, 1.0, y + wave)) * 0.25;\n    float glow = exp(-pow((uv.x - 0.5) * 3.0, 2.0)) * 0.08;\n    col += glow * mix(colorA.rgb, colorB.rgb, base);\n    fragColor = vec4(col, 1.0);\n}\n";
        m = "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n";
        k = new float[][] { { 0.02F, 0.05F, 0.18F }, { 0.3F, 0.08F, 0.55F } };
        l = new float[][] { { 0.16F, 0.03F, 0.22F }, { 0.6F, 0.25F, 0.15F } };
    }

    public void c(int schemeIndex) {
        if (this.i) {
            Minecraft var2 = Minecraft.getInstance();
            int var3 = var2.getWindow().getWidth();
            int var4 = var2.getWindow().getHeight();
            float var5 = (float) (System.currentTimeMillis() - this.j) / 1000.0F;
            float[][] var6 = schemeIndex == 1 ? l : k;
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            GL20.glUseProgram(this.b);
            if (this.e >= 0) {
                GL20.glUniform1f(this.e, var5);
            }
            if (this.f >= 0) {
                GL20.glUniform2f(this.f, var3, var4);
            }
            if (this.g >= 0) {
                GL20.glUniform4f(this.g, var6[0][0], var6[0][1], var6[0][2], 1.0F);
            }
            if (this.h >= 0) {
                GL20.glUniform4f(this.h, var6[1][0], var6[1][1], var6[1][2], 1.0F);
            }
            GL30.glBindVertexArray(this.c);
            GL11.glDrawArrays(4, 0, 6);
            GL30.glBindVertexArray(0);
            GL20.glUseProgram(0);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
        }
    }

    private int d(int type, String source) {
        int var3 = GL20.glCreateShader(type);
        GL20.glShaderSource(var3, source);
        GL20.glCompileShader(var3);
        if (GL20.glGetShaderi(var3, 35713) == 0) {
            throw new RuntimeException("Shader compile error: " + GL20.glGetShaderInfoLog(var3));
        } else {
            return var3;
        }
    }

    public static GradientShaderBackground a() {
        if (a == null) {
            a = new GradientShaderBackground();
        }
        return a;
    }

    private GradientShaderBackground() {
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = false;
    }

    public void b() {
        if (!this.i) {
            try {
                int var1 = this.d(35633, "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n");
                int var2 = this.d(35632, "#version 150 core\nuniform float time;\nuniform vec2 resolution;\nuniform vec4 colorA;\nuniform vec4 colorB;\nin vec2 vUv;\nout vec4 fragColor;\nvoid main() {\n    vec2 uv = vUv;\n    float y = uv.y;\n    float base = smoothstep(0.0, 1.0, y);\n    vec3 col = mix(colorA.rgb, colorB.rgb, base);\n    float wave = sin(uv.x * 14.0 + time * 2.2) * 0.04 + sin(uv.x * 5.0 - time * 1.4) * 0.02;\n    col += mix(colorA.rgb, colorB.rgb, smoothstep(0.0, 1.0, y + wave)) * 0.25;\n    float glow = exp(-pow((uv.x - 0.5) * 3.0, 2.0)) * 0.08;\n    col += glow * mix(colorA.rgb, colorB.rgb, base);\n    fragColor = vec4(col, 1.0);\n}\n");
                this.b = GL20.glCreateProgram();
                GL20.glAttachShader(this.b, var1);
                GL20.glAttachShader(this.b, var2);
                GL20.glBindAttribLocation(this.b, 0, "Position");
                GL20.glLinkProgram(this.b);
                if (GL20.glGetProgrami(this.b, 35714) == 0) {
                    throw new RuntimeException("Shader link error: " + GL20.glGetProgramInfoLog(this.b));
                }
                GL20.glDeleteShader(var1);
                GL20.glDeleteShader(var2);
                this.e = GL20.glGetUniformLocation(this.b, "time");
                this.f = GL20.glGetUniformLocation(this.b, "resolution");
                this.g = GL20.glGetUniformLocation(this.b, "colorA");
                this.h = GL20.glGetUniformLocation(this.b, "colorB");
                this.c = GL30.glGenVertexArrays();
                this.d = GL30.glGenBuffers();
                GL30.glBindVertexArray(this.c);
                GL30.glBindBuffer(34962, this.d);
                float[] var3 = new float[] { 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F };
                GL30.glBufferData(34962, var3, 35044);
                GL20.glEnableVertexAttribArray(0);
                GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
                GL30.glBindVertexArray(0);
                GL20.glUseProgram(this.b);
                this.e();
                GL20.glUseProgram(0);
                this.j = System.currentTimeMillis();
                this.i = true;
            } catch (Exception var4) {
                var4.printStackTrace();
            }
        }
    }

    private void e() {
        Matrix4f var1 = new Matrix4f().ortho(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
        Matrix4f var2 = new Matrix4f().identity();
        float[] var3 = new float[16];
        float[] var4 = new float[16];
        var1.get(var3);
        var2.get(var4);
        int var5 = GL20.glGetUniformLocation(this.b, "ProjMat");
        int var6 = GL20.glGetUniformLocation(this.b, "ModelViewMat");
        if (var5 >= 0) {
            GL20.glUniformMatrix4fv(var5, false, var3);
        }
        if (var6 >= 0) {
            GL20.glUniformMatrix4fv(var6, false, var4);
        }
    }

    private static Object f(char var0) {
        return ((Object[]) o)[var0];
    }
}
