/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.mm
 * [去混淆] 新类: mx.addon.mixin.FogRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/FogRenderer
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import mx.addon.module.Ambience;
import mx.addon.module.SkyboxStyle;
import mx.addon.module.Skybox;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.FogRenderer.FogMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ FogRenderer.class })
public class FogRendererMixin {

    @Redirect(method = { "Lnet/minecraft/client/renderer/FogRenderer;setupColor(Lnet/minecraft/client/Camera;FLnet/minecraft/client/multiplayer/ClientLevel;IF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", ordinal = 0, remap = false), require = 0)
    private static boolean nightVisionHook(LivingEntity instance, Holder effect) {
        return Ambience.JC.bb() && Ambience.JC.fullBright.u() ? true : instance.hasEffect(effect);
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/FogRenderer;setupFog(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/FogRenderer$FogMode;FZF)V" }, at = { @At("TAIL") })
    private static void onApplyFog(Camera camera, FogMode fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo info) {
        if (Ambience.JC.bb()) {
            if (Ambience.JC.fogColor.f) {
                RenderSystem.setShaderFogColor(Ambience.JC.fogColor.a().getRed() / 255.0F, Ambience.JC.fogColor.a().getGreen() / 255.0F, Ambience.JC.fogColor.a().getBlue() / 255.0F, Ambience.JC.fogColor.a().getAlpha() / 255.0F);
            }
            if (Ambience.JC.fogDistance.u()) {
                RenderSystem.setShaderFogStart(Ambience.JC.fogStart.P());
                RenderSystem.setShaderFogEnd(Ambience.JC.fogEnd.P());
            }
        }
        if (Skybox.TC != null && Skybox.TC.bb() && Skybox.TC.lt.aq(SkyboxStyle.em) && fogType == FogMode.FOG_TERRAIN) {
            Color var6 = Skybox.TC.sunsetHorizonColor.a();
            RenderSystem.setShaderFogColor(var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, 1.0F);
        }
        if (NoRender.Nb.bb() && NoRender.Nb.fog.u() && fogType == FogMode.FOG_TERRAIN) {
            RenderSystem.setShaderFogStart(viewDistance * 4.0F);
            RenderSystem.setShaderFogEnd(viewDistance * 4.25F);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/FogRenderer;setupColor(Lnet/minecraft/client/Camera;FLnet/minecraft/client/multiplayer/ClientLevel;IF)V" }, at = { @At("HEAD") }, cancellable = true)
    private static void hookRender(Camera camera, float tickDelta, ClientLevel world, int viewDistance, float skyDarkness, CallbackInfo ci) {
        if (Ambience.JC.bb() && Ambience.JC.dimensionColor.f) {
            Color var6 = Ambience.JC.dimensionColor.a();
            ci.cancel();
            RenderSystem.clearColor(var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, 0.0F);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/FogRenderer;getPriorityFogFunction(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/FogRenderer$MobEffectFogFunction;" }, at = { @At("HEAD") }, cancellable = true)
    private static void onGetFogModifier(Entity entity, float tickDelta, CallbackInfoReturnable info) {
        if (NoRender.Nb.bb() && NoRender.Nb.blindness.u()) {
            info.setReturnValue(null);
        }
    }
}
