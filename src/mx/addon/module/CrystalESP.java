/*
 * [去混淆] 原类: a.a.a.b.a.a.f.v
 * [去混淆] 新类: mx.addon.module.CrystalESP
 * [去混淆] 真实模块名: CrystalESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: CrystalESP）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CrystalESP extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting checkRange;

    private final mx.addon.setting.DoubleSetting points;

    private final mx.addon.setting.ColorSetting attackColor;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.DoubleSetting fadeSpeed;

    private final mx.addon.setting.ColorSetting defendColor;

    private final mx.addon.setting.DoubleSetting interval;

    private final mx.addon.setting.DoubleSetting animationTime;

    private final mx.addon.setting.EnumSetting mode;

    private final ConcurrentHashMap HC = new ConcurrentHashMap();

    private final mx.addon.math.CooldownTimer O = new mx.addon.math.CooldownTimer();

    public static CrystalESP HB;

    public static boolean $skidonion$1136745020;

    static {
        NativeLoader.___(279, CrystalESP.class);
        NativeRegistration.___279_10(CrystalESP.class);
    }

    public CrystalESP() {
        super((String) "CrystalESP", mx.addon.module.Category.Render);
        this.checkRange = this.bA(new mx.addon.setting.BooleanSetting((String) "Check Range", true)).B();
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 12, 0, 256, this.checkRange::u));
        this.animationTime = this.bz(new mx.addon.setting.DoubleSetting((String) "AnimationTime", 500, 0, 1500));
        this.fadeSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "FadeSpeed", 500.0, 0.0, 1500.0, 0.1));
        this.mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", CrystalESPMode.mo));
        this.points = this.bz(new mx.addon.setting.DoubleSetting((String) "Points", 3, 1, 10, () -> this.mode.al() == CrystalESPMode.mo));
        this.interval = this.bz(new mx.addon.setting.DoubleSetting((String) "Interval", 2, 1, 100, () -> this.mode.al() == CrystalESPMode.mp));
        this.attackColor = this.by(new mx.addon.setting.ColorSetting((String) "AttackColor", new Color(255, 255, 255, 150)).f(true));
        this.defendColor = this.by(new mx.addon.setting.ColorSetting((String) "DefendColor", new Color(255, 255, 255, 150)).f(true));
        this.aU((String) "水晶特效");
        HB = this;
    }

    public static void yD(PoseStack stack, Entity ent, float radius, float height, Color color) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        BufferBuilder var5 = Tesselator.getInstance().begin(Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        double var6 = ent.xo + (ent.getX() - ent.xo) * Bh.getTimer().getGameTimeDeltaPartialTick(false) - Bh.getEntityRenderDispatcher().camera.getPosition().x();
        double var8 = ent.yo + (ent.getY() - ent.yo) * Bh.getTimer().getGameTimeDeltaPartialTick(false) - Bh.getEntityRenderDispatcher().camera.getPosition().y();
        double var10 = ent.zo + (ent.getZ() - ent.zo) * Bh.getTimer().getGameTimeDeltaPartialTick(false) - Bh.getEntityRenderDispatcher().camera.getPosition().z();
        stack.pushPose();
        stack.translate(var6, var8, var10);
        float var12 = color.getRed() / 255.0F;
        float var13 = color.getGreen() / 255.0F;
        float var14 = color.getBlue() / 255.0F;
        float var15 = color.getAlpha() / 255.0F;
        Matrix4f var16 = stack.last().pose();
        for (int var17 = 0; var17 <= 180; var17++) {
            var5.addVertex(var16, (float) (radius * Math.cos(var17 * 6.28 / 45.0)), 0.0F, (float) (radius * Math.sin(var17 * 6.28 / 45.0))).setColor(var12, var13, var14, var15);
        }
        BufferUploader.drawWithShader(var5.buildOrThrow());
        RenderSystem.disableBlend();
        stack.translate(-var6, -var8 + height, -var10);
        RenderSystem.enableDepthTest();
        stack.popPose();
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG()) {
            for (Entity var3 : Bh.level.entitiesForRendering()) {
                if (var3 instanceof EndCrystal && (!this.checkRange.u() || !(Bh.player.distanceTo(var3) > this.range.O()))) {
                    this.HC.computeIfAbsent((EndCrystal) var3, crystal -> new CrystalESPEntry((EndCrystal) crystal, System.currentTimeMillis()));
                }
            }
            long var4 = System.currentTimeMillis();
            if (this.mode.al() == CrystalESPMode.mo) {
                for (CrystalESPEntry var7 : (java.lang.Iterable<CrystalESPEntry>) (this.HC.values())) {
                    this.yE(matrixStack, var7.q, var7.r, var7.r);
                }
            } else if (this.mode.al() == CrystalESPMode.mp && this.O.e(500.0)) {
                this.O.a();
                long var8 = 0L;
                for (int var10 = 0; var10 < this.points.O(); var10++) {
                    long var11 = var8;
                    for (CrystalESPEntry var14 : (java.lang.Iterable<CrystalESPEntry>) (this.HC.values())) {
                        this.yE(matrixStack, var14.q, var14.r - var11, var14.r - var11);
                    }
                    var8 += (long) this.interval.O();
                }
            }
            this.HC.entrySet().removeIf(entry -> {
                CrystalESPEntry var4x = (CrystalESPEntry) ((java.util.Map.Entry) entry).getValue();
                if (var4 - var4x.r <= this.animationTime.O()) {
                    return false;
                } else {
                    Entity var5 = (Entity) ((java.util.Map.Entry) entry).getKey();
                    return !var5.isAlive() ? true : this.checkRange.u() && Bh.player.distanceTo(var5) > this.range.O();
                }
            });
        }
    }

    private void yE(PoseStack matrixStack, EndCrystal entity, long radTime, long heightTime) {
        long var7 = System.currentTimeMillis() - radTime;
        long var9 = System.currentTimeMillis() - heightTime;
        if (var7 <= this.animationTime.O()) {
            if (this.attackColor.f) {
                yD(matrixStack, entity, (float) var7 / this.fadeSpeed.P(), (float) var9 / 1000.0F, this.attackColor.a());
            }
            if (this.defendColor.f) {
                yD(matrixStack, entity, (float) var7 / this.fadeSpeed.P(), (float) var9 / 1000.0F, this.defendColor.a());
            }
        }
    }

    @Override
    public void z() {
        this.HC.clear();
    }

    private static native Object yH(char var0);
}
