/*
 * [去混淆] 原类: a.a.a.b.a.a.f.u
 * [去混淆] 新类: mx.addon.module.BedrockClip
 * [去混淆] 真实模块名: BedrockClip
 * [去混淆] 角色: Render 分类模块类（真实模块名: BedrockClip）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BedrockClip extends mx.addon.module.Module {

    private final Map GC;

    private final mx.addon.setting.DoubleSetting yOffset;

    private final mx.addon.setting.BooleanSetting sound;

    private final mx.addon.setting.DoubleSetting alpha;

    private final Map GE;

    public static BedrockClip Gx;

    private final Set GD;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 10.0, 1.0, 32.0, 1.0).Z((String) "检测范围"));

    private static SoundEvent Gy;

    private final mx.addon.setting.DoubleSetting size;

    private final mx.addon.setting.DoubleSetting minStuckMs;

    private static ResourceLocation Gz;

    private final mx.addon.setting.DoubleSetting flashMs;

    public static boolean $skidonion$945046398;

    @Override
    public void am() {
        if (!bG()) {
            long var1 = System.currentTimeMillis();
            double var3 = this.range.O();
            double var5 = var3 * var3;
            for (Player var8 : Bh.level.players()) {
                if (var8 != Bh.player && var8.isAlive() && (MxAddon.p == null || !MxAddon.p.au(var8)) && !(Bh.player.distanceToSqr(var8) > var5)) {
                    boolean var9 = this.yh(var8);
                    if (var9) {
                        if (!this.GE.containsKey(var8.getUUID())) {
                            this.GE.put(var8.getUUID(), var1);
                        }
                        if (!this.GD.contains(var8.getUUID()) && var1 - (Long) this.GE.get(var8.getUUID()) >= (long) this.minStuckMs.O()) {
                            this.GD.add(var8.getUUID());
                            this.GC.put(var8.getUUID(), var1);
                            if (this.sound.u()) {
                                try {
                                    mx.addon.nativebridge.NativeBridge04.c(Gy, 1.0F, 1.0F);
                                } catch (Throwable var11) {
                                }
                            }
                        }
                    } else {
                        this.GE.remove(var8.getUUID());
                        this.GD.remove(var8.getUUID());
                        this.GC.remove(var8.getUUID());
                    }
                }
            }
            Iterator var12 = this.GC.entrySet().iterator();
            while (var12.hasNext()) {
                Entry var13 = (Entry) var12.next();
                if (var1 - (Long) var13.getValue() > (long) this.flashMs.O()) {
                    var12.remove();
                }
            }
        }
    }

    @Override
    public void z() {
        this.GC.clear();
        this.GD.clear();
        this.GE.clear();
    }

    private void yi(double x, double y, double z, float a, long ageMs) {
        try {
            Vec3 var10 = Bh.gameRenderer.getMainCamera().getPosition();
            float var11 = Bh.gameRenderer.getMainCamera().getYRot();
            float var12 = Bh.gameRenderer.getMainCamera().getXRot();
            PoseStack var13 = new PoseStack();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            var13.mulPose(Axis.XP.rotationDegrees(var12));
            var13.mulPose(Axis.YP.rotationDegrees(var11 + 180.0F));
            var13.translate(x - var10.x, y - var10.y, z - var10.z);
            var13.mulPose(Axis.YP.rotationDegrees(-var11));
            var13.mulPose(Axis.XP.rotationDegrees(var12));
            double var14 = 0.0245 * this.size.O();
            var13.scale((float) var14, (float) var14, (float) var14);
            float var16 = 1.0F - Math.min(1.0F, (float) ageMs / (float) this.flashMs.O());
            float var17 = a * var16;
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, var17);
            RenderSystem.setShaderTexture(0, Gz);
            this.ou(var13, -32.0F, -32.0F, 64.0F, 64.0F);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        } catch (Throwable var18) {
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG() && !this.GC.isEmpty()) {
            long var2 = System.currentTimeMillis();
            for (Player var5 : Bh.level.players()) {
                Long var6 = (Long) this.GC.get(var5.getUUID());
                if (var6 != null && var2 - var6 <= (long) this.flashMs.O()) {
                    this.yi(var5.getX(), var5.getY() + this.yOffset.O(), var5.getZ(), (float) this.alpha.O(), var2 - var6);
                }
            }
        }
    }

    private boolean yh(Entity entity) {
        AABB var2 = entity.getBoundingBox().inflate(-0.01);
        int var3 = (int) Math.floor(var2.minX);
        int var4 = (int) Math.floor(var2.minY);
        int var5 = (int) Math.floor(var2.minZ);
        int var6 = (int) Math.floor(var2.maxX);
        int var7 = (int) Math.floor(var2.maxY);
        int var8 = (int) Math.floor(var2.maxZ);
        for (int var9 = var3; var9 <= var6; var9++) {
            for (int var10 = var4; var10 <= var7; var10++) {
                for (int var11 = var5; var11 <= var8; var11++) {
                    if (Bh.level.getBlockState(new BlockPos(var9, var10, var11)).is(Blocks.BEDROCK)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void ou(PoseStack ms, float f, float f2, float f3, float f4) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        Matrix4f var6 = ms.last().pose();
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        var7.addVertex(var6, f, f2 + f4, 0.0F).setUv(0.0F, 0.0F);
        var7.addVertex(var6, f + f3, f2 + f4, 0.0F).setUv(1.0F, 0.0F);
        var7.addVertex(var6, f + f3, f2, 0.0F).setUv(1.0F, 1.0F);
        var7.addVertex(var6, f, f2, 0.0F).setUv(0.0F, 1.0F);
        MeshData var8 = var7.buildOrThrow();
        BufferUploader.drawWithShader(var8);
    }

    static {
        NativeLoader.___(259, BedrockClip.class);
        NativeRegistration.___259_60(BedrockClip.class);
    }

    @Override
    public void v() {
        this.GC.clear();
        this.GD.clear();
        this.GE.clear();
    }

    public BedrockClip() {
        super((String) "BedrockClip", (String) "Render a marker + sound when nearby enemies clip into bedrock", mx.addon.module.Category.Render);
        this.alpha = this.bz(new mx.addon.setting.DoubleSetting((String) "Alpha", 1.0, 0.1, 1.0, 0.05).Z((String) "透明度"));
        this.size = this.bz(new mx.addon.setting.DoubleSetting((String) "Size", 2.0, 0.3, 3.0, 0.1).Z((String) "大小"));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 1.2, 0.0, 3.0, 0.1).Z((String) "高度偏移"));
        this.flashMs = this.bz(new mx.addon.setting.DoubleSetting((String) "FlashMs", 1000.0, 200.0, 3000.0, 100.0).Z((String) "闪现时长(ms)"));
        this.minStuckMs = this.bz(new mx.addon.setting.DoubleSetting((String) "MinStuckMs", 100.0, 0.0, 5000.0, 100.0).Z((String) "最少卡住(ms)"));
        this.sound = this.bA(new mx.addon.setting.BooleanSetting((String) "Sound", true).D((String) "播放音效"));
        this.GC = new HashMap();
        this.GD = new HashSet();
        this.GE = new HashMap();
        this.aU((String) "卡墙检测");
        Gx = this;
    }

    private static native Object yj(char var0);
}
