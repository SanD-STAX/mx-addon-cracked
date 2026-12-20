/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.gb
 * [去混淆] 新类: mx.addon.mixin.GameRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/GameRenderer
 */
package mx.addon.mixin;

import mx.addon.render.RenderUtils;
import mx.addon.render.TextRenderer;
import mx.addon.world.WorldUtils05;
import mx.addon.module.Module;
import mx.addon.module.InteractTweaks;
import mx.addon.module.NoRender;
import mx.addon.module.HighLight;
import mx.addon.module.Chams;
import mx.addon.module.AspectRatio;
import mx.addon.module.Zoom;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.level.material.FogType;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.math.Axis;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ GameRenderer.class })
public class GameRendererMixin {

    @Shadow
    @Final
    Minecraft minecraft;

    @Shadow
    private float fov;

    @Shadow
    private float oldFov;

    @Shadow
    private boolean panoramicMode;

    @Shadow
    private float zoom;

    @Shadow
    private float zoomX;

    @Shadow
    private float zoomY;

    @Shadow
    private float renderDistance;

    @Unique
    private Entity cameraEntity;

    @Unique
    private float originalYaw;

    @Unique
    private float originalPitch;

    @Shadow
    private static HitResult filterHitResult(HitResult hitResult, Vec3 cameraPos, double interactionRange) {
        Vec3 var4 = hitResult.getLocation();
        if (!var4.closerThan(cameraPos, interactionRange)) {
            Vec3 var5 = hitResult.getLocation();
            Direction var6 = Direction.getNearest(var5.x - cameraPos.x, var5.y - cameraPos.y, var5.z - cameraPos.z);
            return BlockHitResult.miss(var5, var6, BlockPos.containing(var5));
        } else {
            return hitResult;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;render(Lnet/minecraft/client/DeltaTracker;Z)V" }, at = { @At("HEAD") })
    private void liquidGlassFrameBoundary(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        RenderUtils.el();
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;displayItemActivation(Lnet/minecraft/world/item/ItemStack;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onShowFloatingItem(ItemStack floatingItem, CallbackInfo info) {
        if (floatingItem.getItem() == Items.TOTEM_OF_UNDYING && NoRender.Nb.bb() && NoRender.Nb.dQ.u()) {
            info.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/renderer/GameRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;lerp(FFF)F"), require = 0)
    private float applyCameraTransformationsMathHelperLerpProxy(float delta, float first, float second) {
        return NoRender.Nb.bb() && NoRender.Nb.nausea.u() ? 0.0F : Mth.lerp(delta, first, second);
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;bobHurt(Lcom/mojang/blaze3d/vertex/PoseStack;F)V" }, at = { @At("HEAD") }, cancellable = true)
    private void tiltViewWhenHurtHook(PoseStack matrices, float tickDelta, CallbackInfo ci) {
        if (NoRender.Nb.bb() && NoRender.Nb.hurtCam.u()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;shouldRenderBlockOutline()Z" }, at = { @At("HEAD") }, cancellable = true)
    public void hookOutline(CallbackInfoReturnable cir) {
        if (HighLight.UT.bb()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(at = { @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/GameRenderer;renderHand:Z", opcode = 180, ordinal = 0) }, method = { "Lnet/minecraft/client/renderer/GameRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;)V" })
    void render3dHook(DeltaTracker tickCounter, CallbackInfo ci) {
        if (!Module.bG()) {
            Camera var3 = Minecraft.getInstance().gameRenderer.getMainCamera();
            PoseStack var4 = new PoseStack();
            var4.mulPose(Axis.XP.rotationDegrees(var3.getXRot()));
            var4.mulPose(Axis.YP.rotationDegrees(var3.getYRot() + 180.0F));
            TextRenderer.Kj.set(RenderSystem.getProjectionMatrix());
            TextRenderer.Kk.set(RenderSystem.getModelViewMatrix());
            TextRenderer.Kl.set(var4.last().pose());
            MxAddon.v.a();
            MxAddon.j.AY(var4);
        }
    }

    @Inject(at = { @At("TAIL") }, method = { "Lnet/minecraft/client/renderer/GameRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;)V" })
    void render3dTail(DeltaTracker tickCounter, CallbackInfo ci) {
        if (Chams.tE.bb() && Chams.tE.hand.f) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;getFov(Lnet/minecraft/client/Camera;FZ)D" }, at = { @At("HEAD") }, cancellable = true)
    public void getFov(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable ci) {
        if (!this.panoramicMode && (mx.addon.module.Fov.dz.bb() || Zoom.Cw)) {
            double var5 = 70.0;
            if (changingFov) {
                if (mx.addon.module.Fov.dz.bb()) {
                    double var7 = mx.addon.module.Fov.dz.dA.O();
                    if (Zoom.Cw) {
                        ci.setReturnValue(Math.min(Math.max(var7 - Zoom.Cv.Cy, 1.0), 177.0));
                    } else {
                        ci.setReturnValue(var7);
                    }
                    return;
                }
                var5 = ((Integer) this.minecraft.options.fov().get()).intValue();
                var5 *= Mth.lerp(tickDelta, this.oldFov, this.fov);
                if (Zoom.Cw) {
                    var5 = Math.min(Math.max(var5 - Zoom.Cv.Cy, 1.0), 177.0);
                }
            } else if (mx.addon.module.Fov.dz.bb()) {
                ci.setReturnValue(mx.addon.module.Fov.dz.dB.O());
                return;
            }
            if (camera.getEntity() instanceof LivingEntity && ((LivingEntity) camera.getEntity()).isDeadOrDying()) {
                float var9 = Math.min(((LivingEntity) camera.getEntity()).deathTime + tickDelta, 20.0F);
                var5 /= (1.0F - 500.0F / (var9 + 500.0F)) * 2.0F + 1.0F;
            }
            FogType var10;
            if ((var10 = camera.getFluidInCamera()) == FogType.LAVA || var10 == FogType.WATER) {
                var5 *= Mth.lerp((Double) this.minecraft.options.fovEffectScale().get(), 1.0, 0.85714287F);
            }
            ci.setReturnValue(var5);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F" }, at = { @At("HEAD") }, cancellable = true)
    private static void getNightVisionStrengthHook(LivingEntity entity, float tickDelta, CallbackInfoReturnable cir) {
        MobEffectInstance var3 = entity.getEffect(MobEffects.NIGHT_VISION);
        if (var3 == null) {
            cir.setReturnValue(1.0F);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;renderLevel(Lnet/minecraft/client/DeltaTracker;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/Camera;FLorg/joml/Matrix4f;)V", shift = Shift.AFTER) })
    public void postRender3dHook(DeltaTracker tickCounter, CallbackInfo ci) {
        MxAddon.t.pK();
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;getProjectionMatrix(D)Lorg/joml/Matrix4f;" }, at = { @At("TAIL") }, cancellable = true)
    public void getBasicProjectionMatrixHook(double fov, CallbackInfoReturnable cir) {
        if (AspectRatio.Bf.bb()) {
            PoseStack var4 = new PoseStack();
            var4.last().pose().identity();
            if (this.zoom != 1.0F) {
                var4.translate(this.zoomX, -this.zoomY, 0.0F);
                var4.scale(this.zoom, this.zoom, 1.0F);
            }
            var4.last().pose().mul(new Matrix4f().setPerspective((float) (fov * (float) (Math.PI / 180.0)), AspectRatio.Bf.ratio.P(), 0.05F, this.renderDistance * 4.0F));
            cir.setReturnValue(var4.last().pose());
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/GameRenderer;pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;" }, at = { @At("HEAD") }, cancellable = true)
    private void findCrosshairTarget(Entity camera, double blockInteractionRange, double entityInteractionRange, float tickDelta, CallbackInfoReturnable cir) {
        if (mx.addon.module.Freecam.ac.bb()) {
            cir.setReturnValue(WorldUtils05.yA(mx.addon.module.Freecam.ac.Q(), mx.addon.module.Freecam.ac.R(), mx.addon.module.Freecam.ac.S(), mx.addon.module.Freecam.ac.T(), mx.addon.module.Freecam.ac.U()));
        } else {
            double var8 = Math.max(blockInteractionRange, entityInteractionRange);
            double var10 = Mth.square(var8);
            Vec3 var12 = camera.getEyePosition(tickDelta);
            InteractTweaks.kn.kL = InteractTweaks.kn.lh();
            HitResult var13 = camera.pick(var8, tickDelta, false);
            InteractTweaks.kn.kL = false;
            double var14 = var13.getLocation().distanceToSqr(var12);
            if (var13.getType() != Type.MISS) {
                var10 = var14;
                var8 = Math.sqrt(var14);
            }
            Vec3 var16 = camera.getViewVector(tickDelta);
            Vec3 var17 = var12.add(var16.x * var8, var16.y * var8, var16.z * var8);
            AABB var18 = camera.getBoundingBox().expandTowards(var16.scale(var8)).inflate(1.0, 1.0, 1.0);
            if (!InteractTweaks.kn.lg()) {
                EntityHitResult var19 = ProjectileUtil.getEntityHitResult(camera, var12, var17, var18, entity -> !entity.isSpectator() && entity.isPickable(), var10);
                cir.setReturnValue(var19 != null && var19.getLocation().distanceToSqr(var12) < var14 ? filterHitResult(var19, var12, entityInteractionRange) : filterHitResult(var13, var12, blockInteractionRange));
            } else {
                cir.setReturnValue(filterHitResult(var13, var12, blockInteractionRange));
            }
        }
    }
}
