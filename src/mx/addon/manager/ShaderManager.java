/*
 * [去混淆] 原类: a.a.a.c.a.o
 * [去混淆] 新类: mx.addon.manager.ShaderManager
 * [去混淆] 角色: ShaderManager - Satin/原版后处理着色器与 uniform 管理
 */
package mx.addon.manager;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

public class ShaderManager implements mx.addon.render.MinecraftHolder {

    private boolean uV;

    public static ManagedShaderEffect uS;

    private static List uF;

    public static ManagedShaderEffect uQ;

    public static ManagedShaderEffect uP;

    public static ManagedShaderEffect uL;

    public static ManagedShaderEffect uI;

    public static ManagedShaderEffect uG;

    public static ManagedShaderEffect uN;

    private ShaderPostEffect uU;

    public static ManagedShaderEffect uR;

    public float uT = 0.0F;

    public static ManagedShaderEffect uJ;

    public static ManagedShaderEffect uH;

    public static ManagedShaderEffect uO;

    public static ManagedShaderEffect uK;

    public static ManagedShaderEffect uM;

    static mx.addon.math.CooldownTimer O;

    static Object uW;

    static {
        // [deobfuscated] recovered string pool (40 entries)
      uW = new Object[] { "bufIn", "bufOut", "mixFactor", "u_Color", "u_BackgroundColor", "u_Resolution", "u_Mouse", "u_WorldSpace", "u_CameraForward", "u_CameraRight", "u_CameraUp", "u_Fov", "u_Scale", "u_Time", "alpha2", "radius", "quality", "divider", "maxSample", "resolution", "time", "alpha1", "first", "second", "third", "oct", "rgb", "rgb1", "rgb2", "rgb3", "step", "minAlpha", "color", "shaders/post/outline.json", "shaders/post/smoke.json", "shaders/post/gradient.json", "shaders/post/snow.json", "shaders/post/flow.json", "shaders/post/rainbow.json", "shaders/post/skybox.json" };

        O = new mx.addon.math.CooldownTimer();
        uF = new ArrayList();
    }

    public void pJ(Runnable runnable, ShaderStyle mode) {
        uF.add(new HudRect(runnable, mode));
    }

    public void pP(Color color, Color backgroundColor, float scale, float speed, float opacity, boolean worldSpace) {
        if (uS == null || uS.getShaderEffect() == null) {
            this.pQ();
            if (uS == null || uS.getShaderEffect() == null) {
                return;
            }
        }
        RenderSystem.assertOnRenderThreadOrInit();
        RenderTarget var7 = Minecraft.getInstance().getMainRenderTarget();
        PostChain var8 = uS.getShaderEffect();
        try {
            ((mx.addon.bridge.ShaderHookAccess) var8).mxClient$addHook("bufIn", var7);
        } catch (Exception var15) {
        }
        RenderTarget var9 = var8.getTempTarget("bufOut");
        if (var9 != null) {
            float var10 = (float) O.b() / 5.0F * speed * 0.004F;
            uS.setUniformValue("mixFactor", opacity);
            uS.setUniformValue("u_Color", color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
            uS.setUniformValue("u_BackgroundColor", backgroundColor.getRed() / 255.0F, backgroundColor.getGreen() / 255.0F, backgroundColor.getBlue() / 255.0F, backgroundColor.getAlpha() / 255.0F);
            uS.setUniformValue("u_Resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
            uS.setUniformValue("u_Mouse", 0.0F, 0.0F);
            uS.setUniformValue("u_WorldSpace", worldSpace ? 1.0F : 0.0F);
            Camera var11 = Bh.gameRenderer.getMainCamera();
            if (var11 != null) {
                Vector3f var12 = new Vector3f(var11.getLookVector());
                Vector3f var13 = new Vector3f(var11.getUpVector());
                Vector3f var14 = new Vector3f(var12).cross(var13).normalize();
                uS.setUniformValue("u_CameraForward", var12.x, var12.y, var12.z);
                uS.setUniformValue("u_CameraRight", var14.x, var14.y, var14.z);
                uS.setUniformValue("u_CameraUp", var13.x, var13.y, var13.z);
            }
            uS.setUniformValue("u_Fov", (float) Math.toRadians(((Integer) Bh.options.fov().get()).intValue()));
            uS.setUniformValue("u_Scale", scale);
            uS.setUniformValue("u_Time", var10);
            uS.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
            var7.bindWrite(false);
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ZERO, DestFactor.ONE);
            RenderSystem.backupProjectionMatrix();
            var9.blitToScreen(var9.width, var9.height, false);
            RenderSystem.restoreProjectionMatrix();
            RenderSystem.disableBlend();
        }
    }

    public ManagedShaderEffect pM(@NotNull ShaderStyle mode) {
        return switch(mode) {
            case aY ->
                uN;
            case aU ->
                uO;
            case aV ->
                uP;
            case aW ->
                uQ;
            case aZ ->
                uR;
            default ->
                uM;
        };
    }

    public void pK() {
        try {
            uF.forEach(t -> this.pL(((mx.addon.manager.HudRect) t).ai(), ((mx.addon.manager.HudRect) t).aj()));
        } finally {
            uF.clear();
        }
    }

    public boolean pR() {
        if (uO != null && uN != null && uM != null && uQ != null && uR != null && uI != null && uH != null && uG != null && uK != null && uL != null && this.uU != null) {
            return false;
        } else if (Bh.getMainRenderTarget() == null) {
            return true;
        } else {
            this.uV = false;
            this.uU = new ShaderPostEffect(Bh.getMainRenderTarget().width, Bh.getMainRenderTarget().height);
            this.pQ();
            return true;
        }
    }

    public ManagedShaderEffect pN(@NotNull ShaderStyle mode) {
        return switch(mode) {
            case aY ->
                uH;
            case aU ->
                uI;
            case aV ->
                uJ;
            case aW ->
                uK;
            case aZ ->
                uL;
            default ->
                uG;
        };
    }

    public void pL(Runnable runnable, ShaderStyle mode) {
        if (!this.pR()) {
            RenderSystem.assertOnRenderThreadOrInit();
            RenderTarget var3 = Minecraft.getInstance().getMainRenderTarget();
            if (this.uU.width != var3.width || this.uU.height != var3.height) {
                this.uU.resize(var3.width, var3.height, false);
            }
            GlStateManager._glBindFramebuffer(36009, this.uU.frameBufferId);
            this.uU.bindWrite(true);
            runnable.run();
            this.uU.unbindWrite();
            GlStateManager._glBindFramebuffer(36009, var3.frameBufferId);
            var3.bindWrite(false);
            ManagedShaderEffect var4 = this.pM(mode);
            PostChain var5 = var4.getShaderEffect();
            if (var5 != null) {
                ((mx.addon.bridge.ShaderHookAccess) var5).mxClient$addHook("bufIn", this.uU);
                RenderTarget var6 = var5.getTempTarget("bufOut");
                if (var6 != null) {
                    this.pO(mode, var4);
                    this.uU.clear(false);
                    var3.bindWrite(false);
                    RenderSystem.enableBlend();
                    RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ZERO, DestFactor.ONE);
                    RenderSystem.backupProjectionMatrix();
                    var6.blitToScreen(var6.width, var6.height, false);
                    RenderSystem.restoreProjectionMatrix();
                    RenderSystem.disableBlend();
                }
            }
        }
    }

    public void pO(ShaderStyle shader, ManagedShaderEffect effect) {
        mx.addon.module.Shader var3 = mx.addon.module.Shader.HT;
        Color var4 = var3.iq.a();
        this.uT = (float) O.b() / 5.0F * var3.ad.P() * 0.004F;
        switch(shader) {
            case aX:
                effect.setUniformValue("mixFactor", var4.getAlpha() / 255.0F);
                effect.setUniformValue("minAlpha", var3.lF.P() / 255.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("color", var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F);
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                break;
            case aY:
                effect.setUniformValue("alpha1", var4.getAlpha() / 255.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("first", var3.Ia.a().getRed() / 255.0F, var3.Ia.a().getGreen() / 255.0F, var3.Ia.a().getBlue() / 255.0F, var3.Ia.a().getAlpha() / 255.0F);
                effect.setUniformValue("second", var3.Ib.a().getRed() / 255.0F, var3.Ib.a().getGreen() / 255.0F, var3.Ib.a().getBlue() / 255.0F);
                effect.setUniformValue("third", var3.Ic.a().getRed() / 255.0F, var3.Ic.a().getGreen() / 255.0F, var3.Ic.a().getBlue() / 255.0F);
                effect.setUniformValue("oct", (int) var3.HZ.O());
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.setUniformValue("time", this.uT);
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                break;
            case aU:
                effect.setUniformValue("alpha2", var4.getAlpha() / 255.0F);
                effect.setUniformValue("rgb", var3.Ia.a().getRed() / 255.0F, var3.Ia.a().getGreen() / 255.0F, var3.Ia.a().getBlue() / 255.0F);
                effect.setUniformValue("rgb1", var3.Ib.a().getRed() / 255.0F, var3.Ib.a().getGreen() / 255.0F, var3.Ib.a().getBlue() / 255.0F);
                effect.setUniformValue("rgb2", var3.Ic.a().getRed() / 255.0F, var3.Ic.a().getGreen() / 255.0F, var3.Ic.a().getBlue() / 255.0F);
                effect.setUniformValue("rgb3", var3.Id.a().getRed() / 255.0F, var3.Id.a().getGreen() / 255.0F, var3.Id.a().getBlue() / 255.0F);
                effect.setUniformValue("step", var3.HY.P() * 300.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.setUniformValue("time", this.uT * 300.0F);
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                break;
            case aV:
                effect.setUniformValue("color", var4.getRed() / 255.0F, var4.getGreen() / 255.0F, var4.getBlue() / 255.0F, var4.getAlpha() / 255.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.setUniformValue("time", this.uT);
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                break;
            case aW:
                effect.setUniformValue("mixFactor", var4.getAlpha() / 255.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.setUniformValue("time", this.uT);
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
                break;
            case aZ:
                effect.setUniformValue("alpha2", var4.getAlpha() / 255.0F);
                effect.setUniformValue("radius", var3.lY.P());
                effect.setUniformValue("quality", var3.HW.P());
                effect.setUniformValue("divider", var3.HV.P());
                effect.setUniformValue("maxSample", var3.HU.P());
                effect.setUniformValue("resolution", Bh.getWindow().getGuiScaledWidth(), Bh.getWindow().getGuiScaledHeight());
                effect.setUniformValue("time", this.uT);
                effect.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
        }
    }

    public void pQ() {
        if (!this.uV) {
            this.uV = true;
            uM = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/outline.json"));
            uN = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/smoke.json"));
            uO = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/gradient.json"));
            uP = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/snow.json"));
            uQ = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/flow.json"));
            uR = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/rainbow.json"));
            uS = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/skybox.json"));
            uG = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/outline.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
            uH = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/smoke.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
            uI = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/gradient.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
            uJ = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/snow.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
            uK = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/flow.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
            uL = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/rainbow.json"), managedShaderEffect -> {
                PostChain var1 = managedShaderEffect.getShaderEffect();
                if (var1 != null) {
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufIn", Bh.levelRenderer.entityTarget());
                    ((mx.addon.bridge.ShaderHookAccess) var1).mxClient$addHook("bufOut", Bh.levelRenderer.entityTarget());
                }
            });
        }
    }

    public ShaderManager() {
        this.uV = false;
    }

    private static Object pZ(char var0) {
        return ((Object[]) uW)[var0];
    }
}
