/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.d
 * [去混淆] 新类: mx.addon.module.SkyboxMeshBuilder
 * [去混淆] 运行语义名: SkyboxMeshBuilder（module；依据: Skybox mesh/vertex-buffer builder used only by Skybox module）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.level.Level;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.FogRenderer;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexBuffer.Usage;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SkyboxMeshBuilder {

    private boolean r;

    private Vector3f o;

    private static ResourceLocation b;

    private VertexBuffer m;

    private VertexBuffer l;

    private VertexBuffer h;

    private static ResourceLocation e;

    private static ResourceLocation c;

    private VertexBuffer j;

    private Vector3f q;

    private Vector3f n;

    private Vector3f p;

    private VertexBuffer f;

    private static ResourceLocation d;

    private VertexBuffer k;

    private VertexBuffer g;

    private VertexBuffer i;

    private static ResourceLocation a;

    public static boolean $skidonion$837514278;

    private void e() {
        Tesselator var1 = Tesselator.getInstance();
        this.i = this.f(var1, this.i, 0.1F, 0.3F, 3500, 41315L, this::i);
        this.j = this.f(var1, this.j, 0.1F, 0.35F, 2000, 35151L, this::i);
        this.k = this.f(var1, this.k, 0.4F, 1.2F, 1000, 61354L, this::j);
        this.l = this.f(var1, this.l, 0.4F, 1.2F, 1000, 61355L, this::j);
        this.f = this.f(var1, this.f, 40.0F, 60.0F, 30, 11515L, this::k);
        this.g = this.f(var1, this.g, 40.0F, 60.0F, 10, 14151L, this::k);
        this.h = this.g(var1, this.h);
        this.m = this.h(var1, this.m);
    }

    private void d(PoseStack matrices, Matrix4f matrix4f, VertexBuffer buffer, VertexFormat format, float r, float g, float b, float a) {
        RenderSystem.setShaderColor(r, g, b, a);
        buffer.bind();
        if (format == DefaultVertexFormat.POSITION) {
            buffer.drawWithShader(matrices.last().pose(), matrix4f, GameRenderer.getPositionShader());
        } else {
            buffer.drawWithShader(matrices.last().pose(), matrix4f, GameRenderer.getPositionTexShader());
        }
        VertexBuffer.unbind();
    }

    private VertexBuffer h(Tesselator tessellator, VertexBuffer buffer) {
        return this.f(tessellator, buffer, 0.0F, 0.0F, 0, 0L, (_builder, _minSize, _maxSize, _count, _seed) -> this.l(_builder, 16, 50.0F, 70.0F));
    }

    public void b(Level world, float tickDelta, Matrix4f positionMatrix, Matrix4f projectionMatrix) {
        this.c(world, tickDelta, null, positionMatrix, projectionMatrix);
    }

    private float m(float min, float max, LegacyRandomSource random) {
        return min + random.nextFloat() * (max - min);
    }

    private BufferBuilder k(Tesselator tessellator, float minSize, float maxSize, int count, long seed) {
        LegacyRandomSource var7 = new LegacyRandomSource(seed);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferBuilder var8 = tessellator.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        for (int var9 = 0; var9 < count; var9++) {
            float var10 = var7.nextFloat() * 2.0F - 1.0F;
            float var11 = var7.nextFloat() - 0.5F;
            float var12 = var7.nextFloat() * 2.0F - 1.0F;
            float var13 = this.m(minSize, maxSize, var7);
            float var14 = var10 * var10 + var11 * var11 + var12 * var12;
            float var15 = 2.0F;
            if (var14 < 1.0F && var14 > 0.001F) {
                var14 = var15 / (float) Math.sqrt(var14);
                var13 *= var15;
                float var37;
                float var16 = (var37 = var10 * var14) * 100.0F;
                float var38;
                float var17 = (var38 = var11 * var14) * 100.0F;
                float var39;
                float var18 = (var39 = var12 * var14) * 100.0F;
                float var19 = (float) Math.atan2(var37, var39);
                float var20 = (float) Math.sin(var19);
                float var21 = (float) Math.cos(var19);
                var19 = (float) Math.atan2((float) Math.sqrt(var37 * var37 + var39 * var39), var38);
                float var22 = (float) Math.sin(var19);
                float var23 = (float) Math.cos(var19);
                var19 = var7.nextFloat() * (float) Math.PI * 2.0F;
                float var24 = (float) Math.sin(var19);
                float var25 = (float) Math.cos(var19);
                for (int var26 = 0; var26 < 4; var26++) {
                    float var27 = ((var26 & 2) - 1) * var13;
                    float var28 = ((var26 + 1 & 2) - 1) * var13;
                    float var29 = var27 * var25 - var28 * var24;
                    float var30 = var28 * var25 + var27 * var24;
                    float var31 = var29 * var22;
                    float var32 = -var29 * var23;
                    float var33 = var32 * var20 - var30 * var21;
                    float var34 = var30 * var20 + var32 * var21;
                    float var35 = var26 >> 1 & 1;
                    float var36 = var26 + 1 >> 1 & 1;
                    var8.addVertex(var16 + var33, var17 + var31, var18 + var34).setUv(var35, var36);
                }
            }
        }
        return var8;
    }

    static {
        NativeLoader.___(232, SkyboxMeshBuilder.class);
        NativeRegistration.___232_70(SkyboxMeshBuilder.class);
    }

    private BufferBuilder l(Tesselator tessellator, int segments, float height, float radius) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferBuilder var5 = tessellator.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        for (int var6 = 0; var6 < segments; var6++) {
            float var7 = var6 * (float) Math.PI * 2.0F / segments;
            float var8 = (var6 + 1) * (float) Math.PI * 2.0F / segments;
            float var9 = (float) Math.sin(var7) * radius;
            float var10 = (float) Math.cos(var7) * radius;
            float var11 = (float) Math.sin(var8) * radius;
            float var12 = (float) Math.cos(var8) * radius;
            float var13 = (float) var6 / segments;
            float var14 = (float) (var6 + 1) / segments;
            var5.addVertex(var9, -height, var10).setUv(var13, 0.0F);
            var5.addVertex(var9, height, var10).setUv(var13, 1.0F);
            var5.addVertex(var11, height, var12).setUv(var14, 1.0F);
            var5.addVertex(var11, -height, var12).setUv(var14, 0.0F);
        }
        return var5;
    }

    private VertexBuffer f(Tesselator tessellator, VertexBuffer vertexBuffer, float minSize, float maxSize, int count, long seed, SkyboxStarField fkt) {
        if (vertexBuffer != null) {
            vertexBuffer.close();
        }
        vertexBuffer = new VertexBuffer(Usage.STATIC);
        BufferBuilder var9 = fkt.a(tessellator, minSize, maxSize, count, seed);
        MeshData var10 = var9.buildOrThrow();
        vertexBuffer.bind();
        vertexBuffer.upload(var10);
        return vertexBuffer;
    }

    private VertexBuffer g(Tesselator tessellator, VertexBuffer buffer) {
        return this.f(tessellator, buffer, 0.0F, 0.0F, 0, 0L, (_builder, _minSize, _maxSize, _count, _seed) -> this.l(_builder, 16, 50.0F, 100.0F));
    }

    private BufferBuilder i(Tesselator tessellator, float minSize, float maxSize, int count, long seed) {
        LegacyRandomSource var7 = new LegacyRandomSource(seed);
        RenderSystem.setShader(GameRenderer::getPositionShader);
        BufferBuilder var8 = tessellator.begin(Mode.QUADS, DefaultVertexFormat.POSITION);
        for (int var9 = 0; var9 < count; var9++) {
            float var10 = var7.nextFloat() * 2.0F - 1.0F;
            float var11 = var7.nextFloat() * 2.0F - 1.0F;
            float var12 = var7.nextFloat() * 2.0F - 1.0F;
            float var13 = this.m(minSize, maxSize, var7);
            float var14 = var10 * var10 + var11 * var11 + var12 * var12;
            if (var14 < 1.0F && var14 > 0.001F) {
                var14 = 1.0F / (float) Math.sqrt(var14);
                float var34;
                float var15 = (var34 = var10 * var14) * 100.0F;
                float var35;
                float var16 = (var35 = var11 * var14) * 100.0F;
                float var36;
                float var17 = (var36 = var12 * var14) * 100.0F;
                float var18 = (float) Math.atan2(var34, var36);
                float var19 = (float) Math.sin(var18);
                float var20 = (float) Math.cos(var18);
                var18 = (float) Math.atan2((float) Math.sqrt(var34 * var34 + var36 * var36), var35);
                float var21 = (float) Math.sin(var18);
                float var22 = (float) Math.cos(var18);
                var18 = var7.nextFloat() * (float) Math.PI * 2.0F;
                float var23 = (float) Math.sin(var18);
                float var24 = (float) Math.cos(var18);
                for (int var25 = 0; var25 < 4; var25++) {
                    float var26 = ((var25 & 2) - 1) * var13;
                    float var27 = ((var25 + 1 & 2) - 1) * var13;
                    float var28 = var26 * var24 - var27 * var23;
                    float var29 = var27 * var24 + var26 * var23;
                    float var30 = var28 * var21;
                    float var31 = -var28 * var22;
                    float var32 = var31 * var19 - var29 * var20;
                    float var33 = var29 * var19 + var31 * var20;
                    var8.addVertex(var15 + var32, var16 + var30, var17 + var33);
                }
            }
        }
        return var8;
    }

    private void a() {
        if (!this.r) {
            this.e();
            LegacyRandomSource var1 = new LegacyRandomSource(131L);
            this.n = new Vector3f(var1.nextFloat(), var1.nextFloat(), var1.nextFloat());
            this.o = new Vector3f(var1.nextFloat(), var1.nextFloat(), var1.nextFloat());
            this.p = new Vector3f(var1.nextFloat(), var1.nextFloat(), var1.nextFloat());
            this.q = new Vector3f(var1.nextFloat(), var1.nextFloat(), var1.nextFloat());
            this.n.normalize();
            this.o.normalize();
            this.p.normalize();
            this.q.normalize();
            this.r = true;
        }
    }

    private void c(Level world, float tickDelta, PoseStack inputMatrices, Matrix4f positionMatrix, Matrix4f projectionMatrix) {
        Skybox var6 = mx.addon.module.Skybox.TC;
        if (var6 != null && var6.bb()) {
            this.a();
            PoseStack var7 = inputMatrices;
            if (inputMatrices == null) {
                var7 = new PoseStack();
                var7.mulPose(positionMatrix);
            }
            float var8 = (float) world.getDayTime() + tickDelta;
            var8 %= 360000.0F;
            var8 *= 1.7453292E-5F;
            float var9 = var8 * 2.0F;
            float var10 = var8 * 3.0F;
            FogRenderer.levelFogColor();
            RenderSystem.enableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
            float var11 = 1.0F - mx.addon.module.SkyboxMeshState.e;
            float var12 = var11 * 0.2F;
            float var13 = var11 * 0.6F;
            Color var14 = var6.TD.a();
            Color var15 = var6.TE.a();
            Color var16 = var6.TF.a();
            Color var17 = var6.TG.a();
            Color var18 = var6.TH.a();
            Color var19 = var6.TI.a();
            Color var20 = var6.TJ.a();
            if (var11 > 0.0F) {
                var7.pushPose();
                var7.mulPose(new Quaternionf().rotationXYZ(0.0F, var8, 0.0F));
                RenderSystem.setShaderTexture(0, c);
                this.d(var7, projectionMatrix, this.h, DefaultVertexFormat.POSITION_TEX, var14.getRed() / 255.0F, var14.getGreen() / 255.0F, var14.getBlue() / 255.0F, 0.7F * var11);
                var7.popPose();
                var7.pushPose();
                var7.mulPose(new Quaternionf().rotationXYZ(0.0F, -var8, 0.0F));
                RenderSystem.setShaderTexture(0, a);
                this.d(var7, projectionMatrix, this.f, DefaultVertexFormat.POSITION_TEX, var15.getRed() / 255.0F, var15.getGreen() / 255.0F, var15.getBlue() / 255.0F, var12);
                var7.popPose();
                var7.pushPose();
                var7.mulPose(new Quaternionf().rotationXYZ(0.0F, var9, 0.0F));
                RenderSystem.setShaderTexture(0, b);
                this.d(var7, projectionMatrix, this.g, DefaultVertexFormat.POSITION_TEX, var16.getRed() / 255.0F, var16.getGreen() / 255.0F, var16.getBlue() / 255.0F, var12);
                var7.popPose();
                if (var6.TK.u()) {
                    RenderSystem.setShaderTexture(0, d);
                    var7.pushPose();
                    var7.mulPose(new Quaternionf().setAngleAxis(var8, this.p.x, this.p.y, this.p.z));
                    this.d(var7, projectionMatrix, this.k, DefaultVertexFormat.POSITION_TEX, var17.getRed() / 255.0F, var17.getGreen() / 255.0F, var17.getBlue() / 255.0F, var13);
                    var7.popPose();
                    var7.pushPose();
                    var7.mulPose(new Quaternionf().setAngleAxis(var9, this.q.x, this.q.y, this.q.z));
                    this.d(var7, projectionMatrix, this.l, DefaultVertexFormat.POSITION_TEX, var18.getRed() / 255.0F, var18.getGreen() / 255.0F, var18.getBlue() / 255.0F, var13);
                    var7.popPose();
                }
            }
            float var21 = mx.addon.module.SkyboxMeshState.d - 1.0F;
            if (var21 > 0.0F) {
                if (var21 > 1.0F) {
                    var21 = 1.0F;
                }
                RenderSystem.setShaderTexture(0, e);
                this.d(var7, projectionMatrix, this.m, DefaultVertexFormat.POSITION_TEX, mx.addon.module.SkyboxMeshState.a, mx.addon.module.SkyboxMeshState.b, mx.addon.module.SkyboxMeshState.c, var21);
            }
            if (var11 > 0.0F && var6.TK.u()) {
                var7.pushPose();
                var7.mulPose(new Quaternionf().setAngleAxis(var10, this.n.x, this.n.y, this.n.z));
                this.d(var7, projectionMatrix, this.i, DefaultVertexFormat.POSITION, var19.getRed() / 255.0F, var19.getGreen() / 255.0F, var19.getBlue() / 255.0F, var13);
                var7.popPose();
                var7.pushPose();
                var7.mulPose(new Quaternionf().setAngleAxis(var9, this.o.x, this.o.y, this.o.z));
                this.d(var7, projectionMatrix, this.j, DefaultVertexFormat.POSITION, var20.getRed() / 255.0F, var20.getGreen() / 255.0F, var20.getBlue() / 255.0F, var13);
                var7.popPose();
            }
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private BufferBuilder j(Tesselator tessellator, float minSize, float maxSize, int count, long seed) {
        LegacyRandomSource var7 = new LegacyRandomSource(seed);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        BufferBuilder var8 = tessellator.begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        for (int var9 = 0; var9 < count; var9++) {
            float var10 = var7.nextFloat() * 2.0F - 1.0F;
            float var11 = var7.nextFloat() * 2.0F - 1.0F;
            float var12 = var7.nextFloat() * 2.0F - 1.0F;
            float var13 = this.m(minSize, maxSize, var7);
            float var14 = var10 * var10 + var11 * var11 + var12 * var12;
            if (var14 < 1.0F && var14 > 0.001F) {
                var14 = 1.0F / (float) Math.sqrt(var14);
                float var37;
                float var15 = (var37 = var10 * var14) * 100.0F;
                float var38;
                float var16 = (var38 = var11 * var14) * 100.0F;
                float var39;
                float var17 = (var39 = var12 * var14) * 100.0F;
                float var18 = (float) Math.atan2(var37, var39);
                float var19 = (float) Math.sin(var18);
                float var20 = (float) Math.cos(var18);
                var18 = (float) Math.atan2((float) Math.sqrt(var37 * var37 + var39 * var39), var38);
                float var21 = (float) Math.sin(var18);
                float var22 = (float) Math.cos(var18);
                var18 = var7.nextFloat() * (float) Math.PI * 2.0F;
                float var23 = (float) Math.sin(var18);
                float var24 = (float) Math.cos(var18);
                float var25 = var7.nextInt(4) / 4.0F;
                for (int var26 = 0; var26 < 4; var26++) {
                    float var27 = ((var26 & 2) - 1) * var13;
                    float var28 = ((var26 + 1 & 2) - 1) * var13;
                    float var29 = var27 * var24 - var28 * var23;
                    float var30 = var28 * var24 + var27 * var23;
                    float var31 = var29 * var21;
                    float var32 = -var29 * var22;
                    float var33 = var32 * var19 - var30 * var20;
                    float var34 = var30 * var19 + var32 * var20;
                    float var35 = var26 >> 1 & 1;
                    float var36 = (var26 + 1 >> 1 & 1) / 4.0F + var25;
                    var8.addVertex(var15 + var33, var16 + var31, var17 + var34).setUv(var35, var36);
                }
            }
        }
        return var8;
    }

    private static native Object p(char var0);
}
