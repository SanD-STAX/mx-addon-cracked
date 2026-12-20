/*
 * [去混淆] 原类: a.a.a.b.a.a.b.m
 * [去混淆] 新类: mx.addon.module.KillEffect
 * [去混淆] 真实模块名: KillEffect
 * [去混淆] 角色: Misc 分类模块类（真实模块名: KillEffect）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class KillEffect extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting scale;

    private final mx.addon.setting.DoubleSetting factor;

    private final mx.addon.setting.BooleanSetting flash;

    private final List qR = new ArrayList();

    private final mx.addon.setting.BooleanSetting levelUp;

    private final mx.addon.setting.DoubleSetting lMinPitch;

    private final mx.addon.setting.DoubleSetting lMaxPitch;

    private final mx.addon.setting.DoubleSetting tMaxPitch;

    private static ResourceLocation qG;

    private final mx.addon.setting.DoubleSetting duration;

    private static ResourceLocation qH;

    private final mx.addon.setting.BooleanSetting trident;

    private final mx.addon.setting.BooleanSetting lightning;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", mx.addon.module.KillEffectMode.dI));

    private final mx.addon.setting.DoubleSetting tMinPitch;

    public static boolean $skidonion$24926353;

    private native void ou(PoseStack matrices, float x, float y, float width, float height);

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (Bh.level != null && this.mode.al() == mx.addon.module.KillEffectMode.dJ) {
            long var2 = System.currentTimeMillis();
            this.qR.removeIf(effect -> var2 - ((mx.addon.module.TimedPosition) effect).d > this.duration.O() * 1000.0);
        }
    }

    private native void os(Player player, int layers);

    @Override
    public void v() {
        this.oq();
    }

    static {
        NativeLoader.___(142, KillEffect.class);
        NativeRegistration.___142_150(KillEffect.class);
    }

    @EventSubscribe
    public void fH(mx.addon.event.PlayerDeathEvent event) {
        Player var2 = event.b();
        if (!bG() && var2 != null) {
            if (this.mode.al() == mx.addon.module.KillEffectMode.dI) {
                int var3 = Math.max(1, (int) Math.round(this.factor.O()));
                this.os(var2, var3);
            } else if (this.mode.al() == mx.addon.module.KillEffectMode.dJ) {
                double var4 = var2.getX();
                double var6 = var2.getY();
                double var8 = var2.getZ();
                boolean var10 = false;
                for (TimedPosition var12 : (java.lang.Iterable<TimedPosition>) (this.qR)) {
                    if (Math.abs(var12.a - var4) < 0.5 && Math.abs(var12.b - var6) < 0.5 && Math.abs(var12.c - var8) < 0.5) {
                        var10 = true;
                        break;
                    }
                }
                if (!var10) {
                    this.qR.add(new TimedPosition(var4, var6 + 1.0, var8, System.currentTimeMillis()));
                }
            }
        }
    }

    @EventSubscribe
    public void or(mx.addon.event.WorldRenderEvent event) {
        if (Bh.level != null && this.mode.al() == mx.addon.module.KillEffectMode.dJ) {
            PoseStack var2 = event.b;
            if (var2 != null) {
                if (!this.qR.isEmpty()) {
                    RenderSystem.setShader(GameRenderer::getPositionTexShader);
                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableCull();
                    RenderSystem.disableDepthTest();
                    try {
                        long var3 = System.currentTimeMillis();
                        for (TimedPosition var6 : (java.lang.Iterable<TimedPosition>) (this.qR)) {
                            boolean var7 = !this.flash.u() || var3 / 200L % 2L == 0L;
                            if (var7) {
                                this.ot(var2, var6.a, var6.b, var6.c, 1.0F);
                            }
                        }
                    } finally {
                        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.enableCull();
                        RenderSystem.enableDepthTest();
                        RenderSystem.disableBlend();
                    }
                }
            }
        }
    }

    private native void ot(PoseStack matrixStack, double x, double y, double z, float alpha);

    private native void oq();

    public KillEffect() {
        super((String) "KillEffect", mx.addon.module.Category.Misc);
        this.lightning = this.bA(new mx.addon.setting.BooleanSetting((String) "Lightning", true, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI));
        this.levelUp = this.bA(new mx.addon.setting.BooleanSetting((String) "LevelUp", true, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI).B());
        this.lMaxPitch = this.bz(new mx.addon.setting.DoubleSetting((String) "LMaxPitch", 1.0, 0.0, 2.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI && this.levelUp.y()));
        this.lMinPitch = this.bz(new mx.addon.setting.DoubleSetting((String) "LMinPitch", 1.0, 0.0, 2.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI && this.levelUp.y()));
        this.trident = this.bA(new mx.addon.setting.BooleanSetting((String) "Trident", false, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI).B());
        this.tMaxPitch = this.bz(new mx.addon.setting.DoubleSetting((String) "TMaxPitch", 1.0, 0.0, 2.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI && this.trident.y()));
        this.tMinPitch = this.bz(new mx.addon.setting.DoubleSetting((String) "TMinPitch", 1.0, 0.0, 2.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI && this.trident.y()));
        this.factor = this.bz(new mx.addon.setting.DoubleSetting((String) "Factor", 1.0, 1.0, 10.0, 1.0, () -> this.mode.al() == mx.addon.module.KillEffectMode.dI));
        this.duration = this.bz(new mx.addon.setting.DoubleSetting((String) "Duration", 3.0, 1.0, 10.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dJ));
        this.scale = this.bz(new mx.addon.setting.DoubleSetting((String) "Scale", 1.0, 0.1, 3.0, 0.1, () -> this.mode.al() == mx.addon.module.KillEffectMode.dJ));
        this.flash = this.bA(new mx.addon.setting.BooleanSetting((String) "Flash", true, () -> this.mode.al() == mx.addon.module.KillEffectMode.dJ));
        this.aU((String) "击杀效果");
    }

    private static native Object ox(char var0);
}
