/*
 * [去混淆] 原类: a.a.a.b.a.a.f.o
 * [去混淆] 新类: mx.addon.module.JumpCircle
 * [去混淆] 真实模块名: JumpCircle
 * [去混淆] 角色: Render 分类模块类（真实模块名: JumpCircle）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.util.Mth;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class JumpCircle extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting heavyThreshold;

    private final mx.addon.setting.BooleanSetting landing;

    public static JumpCircle ut;

    private final mx.addon.setting.DoubleSetting radius;

    private float uE;

    private final mx.addon.setting.ColorSetting ringColor;

    private final mx.addon.setting.DoubleSetting ringOpacity;

    private final List uC;

    private final mx.addon.setting.BooleanSetting heavyLanding;

    private final mx.addon.setting.DoubleSetting ringThickness;

    private final mx.addon.setting.DoubleSetting duration;

    private final mx.addon.setting.BooleanSetting takeoff = this.bA(new mx.addon.setting.BooleanSetting((String) "Takeoff", true).D((String) "起跳"));

    private final mx.addon.setting.DoubleSetting heightOffset;

    private boolean uD;

    public static boolean $skidonion$1453568502;

    @Override
    public void am() {
        if (!bG()) {
            boolean var1 = Bh.player.onGround();
            if (!var1) {
                this.uE = Math.max(this.uE, Bh.player.fallDistance);
            }
            if (this.uD && !var1 && this.takeoff.u() && Bh.player.getDeltaMovement().y > 0.05) {
                this.pD(Bh.player.position(), JumpCirclePhase.kU, 1.0F);
            }
            if (!this.uD && var1 && this.uE > 0.1F) {
                boolean var2 = this.uE >= this.heavyThreshold.O();
                if (var2 && this.heavyLanding.u() || !var2 && this.landing.u()) {
                    float var3 = Mth.clamp(0.9F + this.uE / (float) Math.max(this.heavyThreshold.O(), 0.5) * 0.15F, 0.9F, 1.2F);
                    this.pD(Bh.player.position(), var2 ? JumpCirclePhase.kW : JumpCirclePhase.kV, var3);
                }
            }
            if (var1) {
                this.uE = 0.0F;
            }
            this.uD = var1;
        }
    }

    private void pG(BufferBuilder builder, Matrix4f matrix, double x, double y, double z, float inner, float outer, Color color, float alphaInner, float alphaOuter, int segments) {
        int var15 = (int) (alphaInner * 255.0F);
        int var16 = (int) (alphaOuter * 255.0F);
        for (int var17 = 0; var17 < segments; var17++) {
            float var18 = (float) var17 / segments * (float) (Math.PI * 2);
            float var19 = (float) (var17 + 1) / segments * (float) (Math.PI * 2);
            float var20 = Mth.cos(var18);
            float var21 = Mth.sin(var18);
            float var22 = Mth.cos(var19);
            float var23 = Mth.sin(var19);
            builder.addVertex(matrix, (float) x + var20 * inner, (float) y, (float) z + var21 * inner).setColor(color.getRed(), color.getGreen(), color.getBlue(), var15);
            builder.addVertex(matrix, (float) x + var22 * inner, (float) y, (float) z + var23 * inner).setColor(color.getRed(), color.getGreen(), color.getBlue(), var15);
            builder.addVertex(matrix, (float) x + var22 * outer, (float) y, (float) z + var23 * outer).setColor(color.getRed(), color.getGreen(), color.getBlue(), var16);
            builder.addVertex(matrix, (float) x + var20 * outer, (float) y, (float) z + var21 * outer).setColor(color.getRed(), color.getGreen(), color.getBlue(), var16);
        }
    }

    private static float pI(float edge0, float edge1, float x) {
        float var3 = Mth.clamp((x - edge0) / (edge1 - edge0), 0.0F, 1.0F);
        return var3 * var3 * (3.0F - 2.0F * var3);
    }

    private void pD(Vec3 position, JumpCirclePhase type, float impact) {
        double var4 = position.y;
        this.uC.add(new JumpCircleEffect(new Vec3(position.x, var4 + this.heightOffset.O(), position.z), type, impact));
    }

    private void pE(PoseStack matrixStack, Vec3 center, float radius, float progress) {
        float var5 = pH(progress);
        float var6 = this.ringOpacity.P() * var5;
        if (!(var6 <= 0.004F)) {
            Camera var7 = Bh.gameRenderer.getMainCamera();
            Vec3 var8 = var7.getPosition();
            double var9 = center.x - var8.x;
            double var11 = center.y - var8.y;
            double var13 = center.z - var8.z;
            float var15 = 1.0F - (float) Math.pow(1.0F - progress, 3.0);
            float var16 = radius * (0.1F + 0.85F * var15);
            float var17 = (float) this.ringThickness.O() * radius;
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            RenderSystem.disableDepthTest();
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            Color var18 = this.ringColor.a();
            Matrix4f var19 = matrixStack.last().pose();
            short var20 = 128;
            BufferBuilder var21 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            byte var22 = 12;
            float var23 = var17 * 3.0F;
            for (int var24 = 0; var24 < var22; var24++) {
                float var25 = -var23 + 2.0F * var23 * var24 / var22;
                float var26 = -var23 + 2.0F * var23 * (var24 + 1) / var22;
                float var27 = var16 + var25;
                float var28 = var16 + var26;
                if (!(var28 <= 0.0F)) {
                    var27 = Math.max(var27, 0.0F);
                    float var29 = pF(var25, var17);
                    float var30 = pF(var26, var17);
                    if (!(var30 <= 0.004F) || !(var29 <= 0.004F)) {
                        this.pG(var21, var19, var9, var11, var13, var27, var28, var18, var6 * var29, var6 * var30, var20);
                    }
                }
            }
            MeshData var31 = var21.buildOrThrow();
            if (var31 != null) {
                BufferUploader.drawWithShader(var31);
            }
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
        }
    }

    static {
        NativeLoader.___(166, JumpCircle.class);
        NativeRegistration.___166_50(JumpCircle.class);
    }

    private static float pH(float progress) {
        float var1 = pI(0.0F, 0.06F, progress);
        float var2 = 1.0F - pI(0.55F, 1.0F, progress);
        return var1 * var2;
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG()) {
            long var2 = (long) this.duration.O();
            Iterator var4 = this.uC.iterator();
            while (var4.hasNext()) {
                JumpCircleEffect var5 = (JumpCircleEffect) var4.next();
                long var6 = var5.d.b();
                if (var6 >= var2) {
                    var4.remove();
                } else {
                    float var8 = Mth.clamp((float) var6 / (float) var2, 0.0F, 1.0F);
                    float var9 = (float) this.radius.O() * var5.c;
                    this.pE(matrixStack, var5.a, var9, var8);
                }
            }
        }
    }

    private static float pF(float x, float sigma) {
        float var2 = x / sigma;
        return (float) Math.exp(-0.5 * var2 * var2);
    }

    @Override
    public void v() {
        this.uD = Bh.player != null && Bh.player.onGround();
        this.uE = 0.0F;
    }

    @Override
    public void z() {
        this.uC.clear();
        this.uE = 0.0F;
    }

    public JumpCircle() {
        super((String) "JumpCircle", (String) "A simple jump / landing impact ring with a soft shadow", mx.addon.module.Category.Render);
        this.landing = this.bA(new mx.addon.setting.BooleanSetting((String) "Landing", true).D((String) "落地"));
        this.heavyLanding = this.bA(new mx.addon.setting.BooleanSetting((String) "Heavy Landing", true).D((String) "重落地"));
        this.ringColor = this.by(new mx.addon.setting.ColorSetting((String) "Ring Color", new Color(255, 255, 255, 255)).h((String) "圆环颜色"));
        this.radius = this.bz(new mx.addon.setting.DoubleSetting((String) "Radius", 1.6, 0.4, 8.0, 0.05).Z((String) "半径"));
        this.duration = this.bz(new mx.addon.setting.DoubleSetting((String) "Duration", 800.0, 200.0, 4000.0, 50.0).X((String) "ms").Z((String) "时长"));
        this.heightOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "Height Offset", 0.02, 0.002, 0.12, 0.002).Z((String) "高度偏移"));
        this.heavyThreshold = this.bz(new mx.addon.setting.DoubleSetting((String) "Heavy Threshold", 3.0, 0.5, 12.0, 0.1).Z((String) "重落地阈值"));
        this.ringThickness = this.bz(new mx.addon.setting.DoubleSetting((String) "Ring Thickness", 0.035, 0.015, 0.3, 0.005).X((String) "b").Z((String) "圆环粗细"));
        this.ringOpacity = this.bz(new mx.addon.setting.DoubleSetting((String) "Ring Opacity", 1.0, 0.05, 1.0, 0.01).Z((String) "圆环不透明度"));
        this.uC = new ArrayList();
        this.uD = true;
        this.aU((String) "跳跃落地特效");
        ut = this;
    }

    private static native Object pJ(char var0);
}
