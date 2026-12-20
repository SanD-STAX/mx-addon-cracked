/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.vh
 * [去混淆] 新类: mx.addon.mixin.LevelRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/LevelRenderer
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.Chams;
import mx.addon.module.Shader;
import mx.addon.module.SkyboxStyle;
import mx.addon.module.Skybox;
import mx.addon.manager.ShaderStyle;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ LevelRenderer.class })
public abstract class LevelRendererMixin {

    @Unique
    boolean renderingChams = false;

    @Unique
    boolean renderingEntity = false;

    @Inject(method = { "Lnet/minecraft/client/renderer/LevelRenderer;renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V" }, at = { @At("HEAD") })
    private void injectChamsForEntity(Entity entity, double cameraX, double cameraY, double cameraZ, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, CallbackInfo ci) {
        if (Chams.tE.bb() && Chams.tE.throughWall.u()) {
            if (Chams.tE.pB(entity)) {
                if (this.renderingEntity) {
                    MinecraftHolder.Bh.renderBuffers().bufferSource().endBatch();
                    this.renderingEntity = false;
                }
                GL11.glEnable(32823);
                GL11.glPolygonOffset(1.0F, -1000000.0F);
                this.renderingChams = true;
            } else {
                this.renderingEntity = true;
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/LevelRenderer;renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V" }, at = { @At("RETURN") })
    private void injectChamsForEntityPost(Entity entity, double cameraX, double cameraY, double cameraZ, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, CallbackInfo ci) {
        if (Chams.tE.bb() && Chams.tE.throughWall.u() && this.renderingChams) {
            MinecraftHolder.Bh.renderBuffers().bufferSource().endBatch();
            GL11.glPolygonOffset(1.0F, 1000000.0F);
            GL11.glDisable(32823);
            this.renderingChams = false;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void renderSkyHead(Matrix4f matrices, Matrix4f projectionMatrix, float tickDelta, Camera camera, boolean bl, Runnable runnable, CallbackInfo info) {
        if (Skybox.TC != null && Skybox.TC.bb()) {
            if (!Skybox.TC.lt.aq(SkyboxStyle.em)) {
                runnable.run();
            }
            FogRenderer.levelFogColor();
            Skybox.TC.HO(matrices, projectionMatrix, tickDelta);
            FogRenderer.setupNoFog();
            info.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/PostChain;process(F)V", ordinal = 0), require = 0)
    void replaceShaderHook(PostChain instance, float tickDelta) {
        ShaderStyle var3 = (ShaderStyle) Shader.HT.j.al();
        if (Shader.HT.bb() && MinecraftHolder.Bh.level != null) {
            MxAddon.t.pO(var3, MxAddon.t.pN(var3));
        } else {
            instance.process(tickDelta);
        }
    }

    @ModifyArg(method = { "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/GameRenderer;Lnet/minecraft/client/renderer/LightTexture;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;setupRender(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;ZZ)V"), index = 3)
    private boolean renderSetupTerrainModifyArg(boolean spectator) {
        return mx.addon.module.Freecam.ac.bb() || spectator;
    }
}
