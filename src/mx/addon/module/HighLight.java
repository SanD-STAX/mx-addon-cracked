/*
 * [去混淆] 原类: a.a.a.b.a.a.f.Q
 * [去混淆] 新类: mx.addon.module.HighLight
 * [去混淆] 真实模块名: HighLight
 * [去混淆] 角色: Render 分类模块类（真实模块名: HighLight）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.phys.HitResult.Type;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HighLight extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting depth = this.bA(new mx.addon.setting.BooleanSetting((String) "Depth", true));

    public static HighLight UT;

    private final mx.addon.setting.ColorSetting box;

    private final mx.addon.setting.ColorSetting fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 0, 0, 50)).f(true));

    public static boolean $skidonion$1599937988;

    @Override
    public void M(PoseStack matrixStack) {
        if (Bh.hitResult.getType() == Type.BLOCK) {
            HitResult var2 = Bh.hitResult;
            if (Bh.hitResult instanceof BlockHitResult) {
                BlockHitResult var3 = (BlockHitResult) var2;
                if (this.fill.f || this.box.f) {
                    VoxelShape var4 = Bh.level.getBlockState(var3.getBlockPos()).getShape(Bh.level, var3.getBlockPos());
                    if (var4 == null) {
                        return;
                    }
                    if (var4.isEmpty()) {
                        return;
                    }
                    AABB var5 = var4.bounds().move(var3.getBlockPos()).inflate(0.001);
                    var5 = var5.move(Bh.gameRenderer.getMainCamera().getPosition().reverse());
                    RenderSystem.enableBlend();
                    if (!this.depth.u()) {
                        RenderSystem.disableDepthTest();
                    } else {
                        RenderSystem.enableDepthTest();
                    }
                    Matrix4f var6 = matrixStack.last().pose();
                    if (this.fill.f) {
                        Color var7 = this.fill.a();
                        float var8 = var7.getAlpha() / 255.0F;
                        float var9 = var7.getRed() / 255.0F;
                        float var10 = var7.getGreen() / 255.0F;
                        float var11 = var7.getBlue() / 255.0F;
                        RenderSystem.setShader(GameRenderer::getPositionColorShader);
                        BufferBuilder var12 = Tesselator.getInstance().begin(Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var9, var10, var11, var8);
                        var12.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var9, var10, var11, var8);
                        BufferUploader.drawWithShader(var12.buildOrThrow());
                    }
                    if (this.depth.u()) {
                        RenderSystem.disableDepthTest();
                    }
                    if (this.box.f) {
                        Color var14 = this.box.a();
                        float var15 = var14.getAlpha() / 255.0F;
                        float var16 = var14.getRed() / 255.0F;
                        float var17 = var14.getGreen() / 255.0F;
                        float var18 = var14.getBlue() / 255.0F;
                        RenderSystem.setShader(GameRenderer::getPositionColorShader);
                        BufferBuilder var19 = Tesselator.getInstance().begin(Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.minY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.maxX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.maxZ).setColor(var16, var17, var18, var15);
                        var19.addVertex(var6, (float) var5.minX, (float) var5.maxY, (float) var5.minZ).setColor(var16, var17, var18, var15);
                        BufferUploader.drawWithShader(var19.buildOrThrow());
                    }
                    RenderSystem.enableDepthTest();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    static {
        NativeLoader.___(443, HighLight.class);
        NativeRegistration.___443_10(HighLight.class);
    }

    public HighLight() {
        super((String) "HighLight", mx.addon.module.Category.Render);
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 0, 0, 100)).f(true));
        UT = this;
        this.aU((String) "方块高亮");
    }

    private static native Object a(char var0);
}
