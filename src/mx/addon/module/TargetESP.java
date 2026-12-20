/*
 * [去混淆] 原类: a.a.a.b.a.a.f.h
 * [去混淆] 新类: mx.addon.module.TargetESP
 * [去混淆] 真实模块名: TargetESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: TargetESP）
 */
package mx.addon.module;

import mx.addon.module.Aura;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Random;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TargetESP extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting size;

    private final mx.addon.setting.ColorSetting color2;

    private final mx.addon.setting.BooleanSetting gradient;

    private final mx.addon.setting.EnumSetting target = this.bB(new mx.addon.setting.EnumSetting((String) "Target", TargetESPTarget.kq).ap((String) "目标来源"));

    private float lo;

    public static TargetESP ld;

    private final mx.addon.setting.BooleanSetting randomSpin;

    private long lr;

    private float ln;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.BooleanSetting throughWalls;

    private float lq;

    private final Random lp;

    private final mx.addon.setting.BooleanSetting spin;

    private static ResourceLocation le;

    private final mx.addon.setting.ColorSetting color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(190, 175, 255, 255)).h((String) "方块颜色"));

    private final mx.addon.setting.DoubleSetting spinSpeed;

    public static boolean $skidonion$1704776743;

    static {
        NativeLoader.___(104, TargetESP.class);
        NativeRegistration.___104_00(TargetESP.class);
    }

    public Entity lB() {
        return this.lC();
    }

    private Entity lC() {
        switch((TargetESPTarget) this.target.al()) {
            case kr:
                Player var3 = mx.addon.module.AutoCrystal.wb != null ? mx.addon.module.AutoCrystal.wb.qA() : null;
                if (var3 != null && mx.addon.support.CombatTargetUtils.Eb(var3) && Bh.player.position().distanceTo(var3.position()) <= this.range.O()) {
                    return var3;
                } else {
                    Entity var2 = Aura.Lm;
                    if (var2 != null && mx.addon.support.CombatTargetUtils.Eb(var2) && Bh.player.position().distanceTo(var2.position()) <= this.range.O()) {
                        return var2;
                    }
                    return mx.addon.support.CombatTargetUtils.Ec(this.range.O());
                }
            case kq:
                Entity var1 = Aura.Lm;
                if (var1 != null && mx.addon.support.CombatTargetUtils.Eb(var1) && Bh.player.position().distanceTo(var1.position()) <= this.range.O()) {
                    return var1;
                }
                return mx.addon.support.CombatTargetUtils.Ec(this.range.O());
            default:
                return mx.addon.support.CombatTargetUtils.Ec(this.range.O());
        }
    }

    private Color lE(int index) {
        Color var2 = this.color.a();
        Color var3 = this.color2.a();
        double var4 = (System.currentTimeMillis() % 2000L / 2000.0 + index * 0.5) % 1.0;
        int var6 = (int) (var2.getRed() + (var3.getRed() - var2.getRed()) * var4);
        int var7 = (int) (var2.getGreen() + (var3.getGreen() - var2.getGreen()) * var4);
        int var8 = (int) (var2.getBlue() + (var3.getBlue() - var2.getBlue()) * var4);
        return new Color(Math.max(0, Math.min(255, var6)), Math.max(0, Math.min(255, var7)), Math.max(0, Math.min(255, var8)), var2.getAlpha());
    }

    public TargetESP() {
        super((String) "TargetESP", (String) "Billboard square box around the current target", mx.addon.module.Category.Render);
        this.color2 = this.by(new mx.addon.setting.ColorSetting((String) "Color2", new Color(150, 220, 255, 255)).h((String) "渐变色"));
        this.size = this.bz(new mx.addon.setting.DoubleSetting((String) "Size", 1.5, 0.3, 4.0, 0.1).X((String) "b").Z((String) "方框大小"));
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 8.0, 1.0, 32.0, 0.5).Z((String) "目标范围"));
        this.throughWalls = this.bA(new mx.addon.setting.BooleanSetting((String) "ThroughWalls", true).D((String) "透视墙体"));
        this.gradient = this.bA(new mx.addon.setting.BooleanSetting((String) "Gradient", true).D((String) "渐变流动"));
        this.spin = this.bA(new mx.addon.setting.BooleanSetting((String) "Spin", true).D((String) "旋转"));
        this.spinSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "SpinSpeed", 1.0, 0.1, 10.0, 0.1).X((String) "x").Z((String) "旋转速度"));
        this.randomSpin = this.bA(new mx.addon.setting.BooleanSetting((String) "RandomSpin", false).D((String) "随机旋转"));
        this.ln = 0.0F;
        this.lo = 0.0F;
        this.lp = new Random();
        this.lq = 1.0F;
        this.lr = 0L;
        this.aU((String) "目标方框");
        ld = this;
    }

    @Override
    public void bq() {
        this.lo = this.ln;
        if (this.randomSpin.u()) {
            if (System.currentTimeMillis() >= this.lr) {
                float var1 = this.lp.nextBoolean() ? 1.0F : -1.0F;
                float var2 = 0.5F + this.lp.nextFloat() * 2.0F;
                this.lq = var1 * var2;
                this.lr = System.currentTimeMillis() + 300L + this.lp.nextInt(1500);
            }
            this.ln = this.ln + this.lq * 0.5F;
        } else {
            this.ln = this.ln + this.spinSpeed.P() * 0.5F;
        }
        if (this.ln > 360.0F) {
            this.ln -= 360.0F;
            this.lo -= 360.0F;
        } else if (this.ln < -360.0F) {
            this.ln += 360.0F;
            this.lo += 360.0F;
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG()) {
            Entity var2 = this.lC();
            if (var2 != null && var2 instanceof Player) {
                this.lD(var2);
            }
        }
    }

    private void lD(Entity target) {
        if (Bh.level != null && Bh.player != null && Bh.gameRenderer != null) {
            try {
                double var2 = mx.addon.render.WorldRenderHelper.Dz();
                double var4 = mx.addon.math.GeometryUtils.h(target.xOld, target.getX(), var2) - Bh.gameRenderer.getMainCamera().getPosition().x;
                double var6 = mx.addon.math.GeometryUtils.h(target.yOld, target.getY(), var2) - Bh.gameRenderer.getMainCamera().getPosition().y;
                double var8 = mx.addon.math.GeometryUtils.h(target.zOld, target.getZ(), var2) - Bh.gameRenderer.getMainCamera().getPosition().z;
                PoseStack var10 = new PoseStack();
                RenderSystem.disableDepthTest();
                RenderSystem.disableCull();
                RenderSystem.depthMask(false);
                var10.mulPose(Axis.XP.rotationDegrees(Bh.gameRenderer.getMainCamera().getXRot()));
                var10.mulPose(Axis.YP.rotationDegrees(Bh.gameRenderer.getMainCamera().getYRot() + 180.0F));
                var10.translate(var4, var6 + target.getEyeHeight(target.getPose()) / 2.0, var8);
                var10.mulPose(Axis.YP.rotationDegrees(-Bh.gameRenderer.getMainCamera().getYRot()));
                var10.mulPose(Axis.XP.rotationDegrees(Bh.gameRenderer.getMainCamera().getXRot()));
                if (this.spin.u()) {
                    float var11 = this.lo + (this.ln - this.lo) * (float) var2;
                    var10.mulPose(Axis.ZP.rotationDegrees(var11));
                }
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE);
                RenderSystem.setShaderTexture(0, le);
                float var18 = this.size.P() / 2.0F;
                var10.translate(-var18, -var18, -0.01);
                Color var12 = this.gradient.u() ? this.lE(0) : this.color.a();
                Color var13 = this.gradient.u() ? this.lE(1) : this.color.a();
                Matrix4f var14 = var10.last().pose();
                RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
                BufferBuilder var15 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                var15.addVertex(var14, 0.0F, this.size.P(), 0.0F).setUv(0.0F, 1.0F).setColor(var12.getRed(), var12.getGreen(), var12.getBlue(), var12.getAlpha());
                var15.addVertex(var14, this.size.P(), this.size.P(), 0.0F).setUv(1.0F, 1.0F).setColor(var12.getRed(), var12.getGreen(), var12.getBlue(), var12.getAlpha());
                var15.addVertex(var14, this.size.P(), 0.0F, 0.0F).setUv(1.0F, 0.0F).setColor(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
                var15.addVertex(var14, 0.0F, 0.0F, 0.0F).setUv(0.0F, 0.0F).setColor(var13.getRed(), var13.getGreen(), var13.getBlue(), var13.getAlpha());
                BufferUploader.drawWithShader(var15.buildOrThrow());
                RenderSystem.depthMask(true);
                RenderSystem.enableCull();
                RenderSystem.enableDepthTest();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableBlend();
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            } catch (Exception var17) {
            }
        }
    }

    private static native Object lF(char var0);
}
