/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.xc
 * [去混淆] 新类: mx.addon.mixin.LocalPlayerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/player/LocalPlayer
 */
package mx.addon.mixin;

import mx.addon.event.EventPhase;
import mx.addon.event.PlayerTickMovementEvent;
import mx.addon.event.PlayerRotationEvent;
import mx.addon.event.PlayerMoveEvent;
import mx.addon.event.PlayerMoveEndEvent;
import mx.addon.event.PlayerTickEvent;
import mx.addon.module.PacketControl;
import mx.addon.module.NoSlow;
import mx.addon.module.Velocity;
import mx.addon.module.AntiCheat;
import mx.addon.module.ClientSetting;
import mx.addon.manager.CommandManager;
import mx.addon.manager.RotationMathManager;
import com.mojang.authlib.GameProfile;
import mx.addon.MxAddon;
import mx.addon.accessor.LocalPlayerAccessor;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ LocalPlayer.class })
public abstract class LocalPlayerMixin extends AbstractClientPlayer {

    @Shadow
    public Input input;

    @Final
    @Shadow
    protected Minecraft minecraft;

    @Unique
    private float preYaw;

    @Unique
    private float prePitch;

    @Unique
    private boolean rotation = false;

    @Shadow
    private double xLast;

    @Shadow
    private double yLast1;

    @Shadow
    private double zLast;

    @Shadow
    private int positionReminder;

    @Shadow
    private float yRotLast;

    @Shadow
    private float xRotLast;

    public LocalPlayerMixin(ClientLevel world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;moveTowardsClosestSpace(DD)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onPushOutOfBlocksHook(double x, double d, CallbackInfo info) {
        if (Velocity.jE.bb() && Velocity.jE.jT.u()) {
            info.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/player/LocalPlayer;aiStep()V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"), require = 0)
    private boolean tickMovementHook(LocalPlayer player) {
        return NoSlow.Od.DE() ? false : player.isUsingItem();
    }

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/player/LocalPlayer;handleConfusionTransitionEffect(Z)V" }, cancellable = true)
    private void updateNausea(CallbackInfo ci) {
        if (ClientSetting.Xp.KP()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V") }, cancellable = true)
    public void onMoveHook(MoverType movementType, Vec3 movement, CallbackInfo ci) {
        PlayerMoveEvent var4 = PlayerMoveEvent.al(movement.x, movement.y, movement.z);
        MxAddon.e.b(var4);
        if (var4.q()) {
            ci.cancel();
        } else if (var4.af) {
            ci.cancel();
            super.move(movementType, new Vec3(var4.K(), var4.L(), var4.M()));
            MxAddon.e.b(PlayerMoveEndEvent.a);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V" }, at = { @At("TAIL") })
    public void onMoveReturnHook(MoverType movementType, Vec3 movement, CallbackInfo ci) {
        MxAddon.e.b(PlayerMoveEndEvent.a);
    }

    @Shadow
    public abstract float getViewXRot(float var1);

    @Shadow
    public abstract float getViewYRot(float var1);

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;tick()V" }, at = { @At("HEAD") })
    private void tickHead(CallbackInfo ci) {
        try {
            MxAddon.e.b(PlayerTickEvent.C(EventPhase.ev));
        } catch (Exception var3) {
            var3.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred (ClientPlayerEntity.tick() [HEAD]) Message: [" + var3.getMessage() + "]");
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;tick()V" }, at = { @At("RETURN") })
    private void tickReturn(CallbackInfo ci) {
        try {
            MxAddon.e.b(PlayerTickEvent.C(EventPhase.ew));
        } catch (Exception var3) {
            var3.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred (ClientPlayerEntity.tick() [RETURN]) Message: [" + var3.getMessage() + "]");
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;sendPosition()V" }, at = { @At("HEAD") })
    private void onSendMovementPacketsHead(CallbackInfo info) {
        this.rotation();
        if (PacketControl.gi.bb() && PacketControl.gi.gm.u() && this.positionReminder >= PacketControl.gi.gn.Q() - 1) {
            ((LocalPlayerAccessor) this).setTicksSinceLastPositionPacketSent(50);
        }
        if (RotationMathManager.ML) {
            ((LocalPlayerAccessor) this).setTicksSinceLastPositionPacketSent(50);
            ((LocalPlayerAccessor) this).setLastYaw(999.0F);
            RotationMathManager.ML = false;
        } else {
            if (AntiCheat.Vv.fullPackets.u()) {
                double var2 = this.getX() - this.xLast;
                double var4 = this.getY() - this.yLast1;
                double var6 = this.getZ() - this.zLast;
                double var8 = this.getYRot() - this.yRotLast;
                double var10 = this.getXRot() - this.xRotLast;
                boolean var12 = var8 != 0.0 || var10 != 0.0;
                if (AntiCheat.Vv.alwaysSend.u() || !(Mth.lengthSquared(var2, var4, var6) > Mth.square(2.0E-4)) && this.positionReminder >= 19 || var12) {
                    ((LocalPlayerAccessor) this).setTicksSinceLastPositionPacketSent(50);
                    ((LocalPlayerAccessor) this).setLastYaw(999.0F);
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;tick()V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V", ordinal = 0) })
    private void onTickHasVehicleBeforeSendPackets(CallbackInfo info) {
        this.rotation();
    }

    @Unique
    private void rotation() {
        this.rotation = true;
        this.preYaw = this.getYRot();
        this.prePitch = this.getXRot();
        PlayerRotationEvent var1 = PlayerRotationEvent.a(this.getYRot(), this.getXRot());
        MxAddon.e.b(var1);
        MxAddon.m.MU = var1.b();
        MxAddon.m.Eb = var1.d();
        this.setYRot(var1.b());
        this.setXRot(var1.d());
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;sendPosition()V" }, at = { @At("TAIL") })
    private void onSendMovementPacketsTail(CallbackInfo info) {
        if (this.rotation) {
            this.setYRot(this.preYaw);
            this.setXRot(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;tick()V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V", ordinal = 1, shift = Shift.AFTER) })
    private void onTickHasVehicleAfterSendPackets(CallbackInfo info) {
        if (this.rotation) {
            this.setYRot(this.preYaw);
            this.setXRot(this.prePitch);
            this.rotation = false;
        }
    }

    @Inject(method = { "Lnet/minecraft/client/player/LocalPlayer;aiStep()V" }, at = { @At("HEAD") })
    private void tickMovement(CallbackInfo ci) {
        MxAddon.e.b(PlayerTickMovementEvent.a);
    }
}
