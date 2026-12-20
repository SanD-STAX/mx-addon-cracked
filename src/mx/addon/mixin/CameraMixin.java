/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.et
 * [去混淆] 新类: mx.addon.mixin.CameraMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/Camera
 */
package mx.addon.mixin;

import mx.addon.module.AutoMace;
import mx.addon.module.FreeLook;
import mx.addon.module.Freecam;
import mx.addon.module.CameraClip;
import mx.addon.module.MotionCamera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({ Camera.class })
public abstract class CameraMixin {

    @Shadow
    private boolean detached;

    @Shadow
    protected abstract float getMaxZoom(float var1);

    @ModifyArgs(method = { "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;move(FFF)V", ordinal = 0))
    private void modifyCameraDistance(Args args) {
        if (CameraClip.Rq.bb()) {
            args.set(0, -this.getMaxZoom((float) CameraClip.Rq.FQ()));
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Camera;getMaxZoom(F)F" }, at = { @At("HEAD") }, cancellable = true)
    private void onClipToSpace(float f, CallbackInfoReturnable cir) {
        if (CameraClip.Rq.bb()) {
            cir.setReturnValue((float) CameraClip.Rq.FQ());
        }
    }

    @Inject(method = { "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V" }, at = { @At("TAIL") })
    private void updateHook(BlockGetter area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (Freecam.ac.bb()) {
            this.detached = true;
        }
    }

    @ModifyArgs(method = { "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"))
    private void setRotationHook(Args args) {
        if (Freecam.ac.bb()) {
            args.setAll(new Object[] { Freecam.ac.Q(), Freecam.ac.R() });
        } else if (FreeLook.Xe.bb()) {
            args.setAll(new Object[] { FreeLook.Xe.Q(), FreeLook.Xe.R() });
        }
    }

    @ModifyArgs(method = { "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setPosition(DDD)V"))
    private void setPosHook(Args args) {
        if (Freecam.ac.bb()) {
            args.setAll(new Object[] { Freecam.ac.S(), Freecam.ac.T(), Freecam.ac.U() });
        } else if (MotionCamera.pn.nD()) {
            args.setAll(new Object[] { MotionCamera.pn.S(), MotionCamera.pn.T(), MotionCamera.pn.U() });
        } else if (AutoMace.ch != null && AutoMace.ch.cv()) {
            args.setAll(new Object[] { AutoMace.ch.cx(), AutoMace.ch.cw(), AutoMace.ch.cy() });
        }
    }
}
