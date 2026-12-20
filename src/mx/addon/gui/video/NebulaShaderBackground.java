/*
 * [去混淆] 原类: a.a.a.b.c.a.b
 * [去混淆] 新类: mx.addon.gui.video.NebulaShaderBackground
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.video;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class NebulaShaderBackground {

    private static String i;

    private static String j;

    private long h;

    private static NebulaShaderBackground a;

    private boolean g;

    private int b = -1;

    private int c = -1;

    private int d = -1;

    private int f;

    private int e = -1;

    static Object k;

    static {
        // [deobfuscated] recovered string pool (7 entries)
      k = new Object[] { "#version 150 core\n   uniform float time;\n   uniform vec2  resolution;\n   in  vec2 vUv;\n   out vec4 fragColor;\n   float hash21(vec2 p){vec3 p3=fract(vec3(p.xyx)*.1031);p3+=dot(p3,p3.yzx+33.33);return fract((p3.x+p3.y)*p3.z);}\n   float vnoise(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(hash21(i),hash21(i+vec2(1,0)),f.x),mix(hash21(i+vec2(0,1)),hash21(i+vec2(1,1)),f.x),f.y);}\n   float fbm(vec2 p){float v=0.,a=.5;mat2 rot=mat2(cos(.5),sin(.5),-sin(.5),cos(.5));for(int i=0;i<6;i++){v+=a*vnoise(p);p=rot*p*2.1+vec2(1.7,9.2);a*=.5;}return v;}\n   float warpFbm(vec2 p,float t){vec2 q=vec2(fbm(p+t*.04),fbm(p+vec2(5.2,1.3)+t*.03));vec2 r=vec2(fbm(p+4.*q+vec2(1.7,9.2)+t*.02),fbm(p+4.*q+vec2(8.3,2.8)+t*.02));return fbm(p+4.*r+t*.01);}\n   void main(){\n       vec2 uv=vUv,p=(vUv-.5)*vec2(resolution.x/resolution.y,1.)*2.2;\n       float t=time,f=warpFbm(p*1.1,t);\n       vec3 c0=vec3(.02,.04,.12),c1=vec3(.05,.02,.18),c2=vec3(.1,.28,.55),c3=vec3(.55,.12,.6),c4=vec3(.8,.9,1.);\n       vec3 col;\n       if(f<.2)col=mix(c0,c1,f/.2);else if(f<.5)col=mix(c1,c2,(f-.2)/.3);else if(f<.7)col=mix(c2,c3,(f-.5)/.2);else col=mix(c3,c4,(f-.7)/.3);\n       col+=c4*pow(max(f-.8,0.),2.)*3.;\n       vec2 g1=vec2(sin(t*.22)*.4,cos(t*.17)*.3),g2=vec2(cos(t*.19)*.5,sin(t*.25)*.25);\n       col+=vec3(.08,.35,.9)*(.18/(dot(p-g1,p-g1)+.12));\n       col+=vec3(.6,.1,.85)*(.12/(dot(p-g2,p-g2)+.1));\n       col+=sin(uv.y*resolution.y*1.8+t*5.)*.008;\n       col*=clamp(1.-dot(p*.55,p*.55),0.,1.)*.45+.55;\n       col*=.82;\n       fragColor=vec4(clamp(col,0.,1.),1.);\n   }\n", "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n", "Position", "time", "resolution", "ProjMat", "ModelViewMat" };

        j = "#version 150 core\n   uniform float time;\n   uniform vec2  resolution;\n   in  vec2 vUv;\n   out vec4 fragColor;\n   float hash21(vec2 p){vec3 p3=fract(vec3(p.xyx)*.1031);p3+=dot(p3,p3.yzx+33.33);return fract((p3.x+p3.y)*p3.z);}\n   float vnoise(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(hash21(i),hash21(i+vec2(1,0)),f.x),mix(hash21(i+vec2(0,1)),hash21(i+vec2(1,1)),f.x),f.y);}\n   float fbm(vec2 p){float v=0.,a=.5;mat2 rot=mat2(cos(.5),sin(.5),-sin(.5),cos(.5));for(int i=0;i<6;i++){v+=a*vnoise(p);p=rot*p*2.1+vec2(1.7,9.2);a*=.5;}return v;}\n   float warpFbm(vec2 p,float t){vec2 q=vec2(fbm(p+t*.04),fbm(p+vec2(5.2,1.3)+t*.03));vec2 r=vec2(fbm(p+4.*q+vec2(1.7,9.2)+t*.02),fbm(p+4.*q+vec2(8.3,2.8)+t*.02));return fbm(p+4.*r+t*.01);}\n   void main(){\n       vec2 uv=vUv,p=(vUv-.5)*vec2(resolution.x/resolution.y,1.)*2.2;\n       float t=time,f=warpFbm(p*1.1,t);\n       vec3 c0=vec3(.02,.04,.12),c1=vec3(.05,.02,.18),c2=vec3(.1,.28,.55),c3=vec3(.55,.12,.6),c4=vec3(.8,.9,1.);\n       vec3 col;\n       if(f<.2)col=mix(c0,c1,f/.2);else if(f<.5)col=mix(c1,c2,(f-.2)/.3);else if(f<.7)col=mix(c2,c3,(f-.5)/.2);else col=mix(c3,c4,(f-.7)/.3);\n       col+=c4*pow(max(f-.8,0.),2.)*3.;\n       vec2 g1=vec2(sin(t*.22)*.4,cos(t*.17)*.3),g2=vec2(cos(t*.19)*.5,sin(t*.25)*.25);\n       col+=vec3(.08,.35,.9)*(.18/(dot(p-g1,p-g1)+.12));\n       col+=vec3(.6,.1,.85)*(.12/(dot(p-g2,p-g2)+.1));\n       col+=sin(uv.y*resolution.y*1.8+t*5.)*.008;\n       col*=clamp(1.-dot(p*.55,p*.55),0.,1.)*.45+.55;\n       col*=.82;\n       fragColor=vec4(clamp(col,0.,1.),1.);\n   }\n";
        i = "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n";
    }

    public void c() {
        if (this.g) {
            Minecraft var1 = Minecraft.getInstance();
            int var2 = var1.getWindow().getWidth();
            int var3 = var1.getWindow().getHeight();
            float var4 = (float) (System.currentTimeMillis() - this.h) / 1000.0F;
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.enableBlend();
            GL20.glUseProgram(this.b);
            if (this.e >= 0) {
                GL20.glUniform1f(this.e, var4);
            }
            if (this.f >= 0) {
                GL20.glUniform2f(this.f, var2, var3);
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

    public static NebulaShaderBackground a() {
        if (a == null) {
            a = new NebulaShaderBackground();
        }
        return a;
    }

    private NebulaShaderBackground() {
        this.f = -1;
        this.g = false;
    }

    public void b() {
        if (!this.g) {
            try {
                int var1 = this.d(35633, "#version 150 core\nin vec3 Position;\nuniform mat4 ProjMat;\nuniform mat4 ModelViewMat;\nout vec2 vUv;\nvoid main() {\n    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);\n    vUv = Position.xy;\n}\n");
                int var2 = this.d(35632, "#version 150 core\n   uniform float time;\n   uniform vec2  resolution;\n   in  vec2 vUv;\n   out vec4 fragColor;\n   float hash21(vec2 p){vec3 p3=fract(vec3(p.xyx)*.1031);p3+=dot(p3,p3.yzx+33.33);return fract((p3.x+p3.y)*p3.z);}\n   float vnoise(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(hash21(i),hash21(i+vec2(1,0)),f.x),mix(hash21(i+vec2(0,1)),hash21(i+vec2(1,1)),f.x),f.y);}\n   float fbm(vec2 p){float v=0.,a=.5;mat2 rot=mat2(cos(.5),sin(.5),-sin(.5),cos(.5));for(int i=0;i<6;i++){v+=a*vnoise(p);p=rot*p*2.1+vec2(1.7,9.2);a*=.5;}return v;}\n   float warpFbm(vec2 p,float t){vec2 q=vec2(fbm(p+t*.04),fbm(p+vec2(5.2,1.3)+t*.03));vec2 r=vec2(fbm(p+4.*q+vec2(1.7,9.2)+t*.02),fbm(p+4.*q+vec2(8.3,2.8)+t*.02));return fbm(p+4.*r+t*.01);}\n   void main(){\n       vec2 uv=vUv,p=(vUv-.5)*vec2(resolution.x/resolution.y,1.)*2.2;\n       float t=time,f=warpFbm(p*1.1,t);\n       vec3 c0=vec3(.02,.04,.12),c1=vec3(.05,.02,.18),c2=vec3(.1,.28,.55),c3=vec3(.55,.12,.6),c4=vec3(.8,.9,1.);\n       vec3 col;\n       if(f<.2)col=mix(c0,c1,f/.2);else if(f<.5)col=mix(c1,c2,(f-.2)/.3);else if(f<.7)col=mix(c2,c3,(f-.5)/.2);else col=mix(c3,c4,(f-.7)/.3);\n       col+=c4*pow(max(f-.8,0.),2.)*3.;\n       vec2 g1=vec2(sin(t*.22)*.4,cos(t*.17)*.3),g2=vec2(cos(t*.19)*.5,sin(t*.25)*.25);\n       col+=vec3(.08,.35,.9)*(.18/(dot(p-g1,p-g1)+.12));\n       col+=vec3(.6,.1,.85)*(.12/(dot(p-g2,p-g2)+.1));\n       col+=sin(uv.y*resolution.y*1.8+t*5.)*.008;\n       col*=clamp(1.-dot(p*.55,p*.55),0.,1.)*.45+.55;\n       col*=.82;\n       fragColor=vec4(clamp(col,0.,1.),1.);\n   }\n");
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
                this.h = System.currentTimeMillis();
                this.g = true;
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
        return ((Object[]) k)[var0];
    }
}
