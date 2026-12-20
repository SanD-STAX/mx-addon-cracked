/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.at
 * [去混淆] 新类: mx.addon.mixin.LightTextureMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/LightTexture
 */
package mx.addon.mixin;

import mx.addon.module.NoRender;
import mx.addon.module.Ambience;
import java.awt.Color;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ LightTexture.class })
public class LightTextureMixin {

    @Final
    @Shadow
    private DynamicTexture lightTexture;

    @Final
    @Shadow
    private NativeImage lightPixels;

    @Shadow
    private boolean updateLightTexture;

    @Shadow
    private float blockLightRedFlicker;

    @Final
    @Shadow
    private GameRenderer renderer;

    @Final
    @Shadow
    private Minecraft minecraft;

    @Shadow
    private static void clampColor(Vector3f vec) {
        vec.set(Mth.clamp(vec.x, 0.0F, 1.0F), Mth.clamp(vec.y, 0.0F, 1.0F), Mth.clamp(vec.z, 0.0F, 1.0F));
    }

    @Shadow
    public static float getBrightness(DimensionType type, int lightLevel) {
        float var2 = lightLevel / 15.0F;
        float var3 = var2 / (4.0F - 3.0F * var2);
        return Mth.lerp(type.ambientLight(), var3, 1.0F);
    }

    @Redirect(method = { "Lnet/minecraft/client/renderer/LightTexture;updateLightTexture(F)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z", ordinal = 0, remap = false), require = 0)
    private boolean nightVisionHook(LocalPlayer instance, Holder registryEntry) {
        return Ambience.JC.bb() && Ambience.JC.fullBright.u() ? true : instance.hasEffect(registryEntry);
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/LightTexture;updateLightTexture(F)V" }, at = { @At("HEAD") }, cancellable = true)
    public void updateHook(float delta, CallbackInfo ci) {
        if (Ambience.JC.bb() && (Ambience.JC.worldColor.f || Ambience.JC.customLuminance.u())) {
            ci.cancel();
            if (this.updateLightTexture) {
                this.minecraft.getProfiler().push("lightTex");
                this.updateLightTexture = false;
                ClientLevel var3 = this.minecraft.level;
                if (var3 != null) {
                    float var4 = var3.getSkyDarken(1.0F);
                    float var5 = var3.getSkyFlashTime() > 0 ? 1.0F : var4 * 0.95F + 0.05F;
                    float var6 = ((Double) this.minecraft.options.darknessEffectScale().get()).floatValue();
                    float var7 = this.getDarknessGamma(delta) * var6;
                    float var8 = this.calculateDarknessScale(this.minecraft.player, var7, delta) * var6;
                    Vector3f var9 = new Vector3f(var4, var4, 1.0F).lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.35F);
                    float var10 = this.blockLightRedFlicker + 1.5F;
                    Vector3f var11 = new Vector3f();
                    for (int var12 = 0; var12 < 16; var12++) {
                        for (int var13 = 0; var13 < 16; var13++) {
                            int var14 = Ambience.JC.customLuminance.u() ? Ambience.JC.luminance.Q() : var13;
                            float var15 = getBrightness(var3.dimensionType(), var12) * var5;
                            float var16 = getBrightness(var3.dimensionType(), var14) * var10;
                            float var17 = var16 * ((var16 * 0.6F + 0.4F) * 0.6F + 0.4F);
                            float var18 = var16 * (var16 * var16 * 0.6F + 0.4F);
                            var11.set(var16, var17, var18);
                            boolean var19 = var3.effects().forceBrightLightmap();
                            if (var19) {
                                var11.lerp(new Vector3f(0.99F, 1.12F, 1.0F), 0.25F);
                                clampColor(var11);
                            } else {
                                Vector3f var20 = new Vector3f(var9).mul(var15);
                                var11.add(var20);
                                var11.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                                if (this.renderer.getDarkenWorldAmount(delta) > 0.0F) {
                                    float var21 = this.renderer.getDarkenWorldAmount(delta);
                                    Vector3f var22 = new Vector3f(var11).mul(0.7F, 0.6F, 0.6F);
                                    var11.lerp(var22, var21);
                                }
                            }
                            float var25 = Math.max(var11.x(), Math.max(var11.y(), var11.z()));
                            if (var25 < 1.0F && Ambience.JC.worldColor.f) {
                                this.lightPixels.setPixelRGBA(var13, var12, new Color(Ambience.JC.worldColor.a().getBlue(), Ambience.JC.worldColor.a().getGreen(), Ambience.JC.worldColor.a().getRed(), Ambience.JC.worldColor.a().getAlpha()).getRGB());
                            } else {
                                if (!var19) {
                                    if (var8 > 0.0F) {
                                        var11.add(-var8, -var8, -var8);
                                    }
                                    clampColor(var11);
                                }
                                var25 = ((Double) this.minecraft.options.gamma().get()).floatValue();
                                Vector3f var27 = new Vector3f(this.notGamma(var11.x), this.notGamma(var11.y), this.notGamma(var11.z));
                                var11.lerp(var27, Math.max(0.0F, var25 - var7));
                                var11.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                                clampColor(var11);
                                var11.mul(255.0F);
                                int var28 = (int) var11.x();
                                int var23 = (int) var11.y();
                                int var24 = (int) var11.z();
                                this.lightPixels.setPixelRGBA(var13, var12, 0xFF000000 | var24 << 16 | var23 << 8 | var28);
                            }
                        }
                    }
                    this.lightTexture.upload();
                    this.minecraft.getProfiler().pop();
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/LightTexture;getDarknessGamma(F)F" }, at = { @At("HEAD") }, cancellable = true)
    private void getDarknessFactor(float tickDelta, CallbackInfoReturnable info) {
        if (NoRender.Nb.bb() && NoRender.Nb.darkness.u()) {
            info.setReturnValue(0.0F);
        }
    }

    @Shadow
    private float notGamma(float x) {
        float var2 = 1.0F - x;
        return 1.0F - var2 * var2 * var2 * var2;
    }

    @Shadow
    private float getDarknessGamma(float delta) {
        MobEffectInstance var2 = this.minecraft.player.getEffect(MobEffects.DARKNESS);
        return var2 != null ? var2.getBlendFactor(this.minecraft.player, delta) : 0.0F;
    }

    @Shadow
    private float calculateDarknessScale(LivingEntity entity, float factor, float delta) {
        float var4 = 0.45F * factor;
        return Math.max(0.0F, Mth.cos((entity.tickCount - delta) * (float) Math.PI * 0.025F) * var4);
    }
}
