/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.dg
 * [去混淆] 新类: mx.addon.mixin.PlayerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/entity/player/Player
 */
package mx.addon.mixin;

import mx.addon.event.EventPhase;
import mx.addon.event.PlayerJumpEvent;
import mx.addon.event.PlayerTravelEvent;
import mx.addon.render.MinecraftHolder;
import mx.addon.module.InteractTweaks;
import mx.addon.MxAddon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Player.class })
public class PlayerMixin implements MinecraftHolder {

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;canPlayerFitWithinBlocksAndEntitiesWhen(Lnet/minecraft/world/entity/Pose;)Z" }, at = { @At("RETURN") }, cancellable = true)
    private void poseNotCollide(Pose pose, CallbackInfoReturnable cir) {
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;blockInteractionRange()D" }, at = { @At("HEAD") }, cancellable = true)
    public void getBlockInteractionRangeHook(CallbackInfoReturnable cir) {
        if (InteractTweaks.kn.lb()) {
            cir.setReturnValue(InteractTweaks.kn.kJ.O());
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;entityInteractionRange()D" }, at = { @At("HEAD") }, cancellable = true)
    public void getEntityInteractionRangeHook(CallbackInfoReturnable cir) {
        if (InteractTweaks.kn.lb()) {
            cir.setReturnValue(InteractTweaks.kn.kK.O());
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;jumpFromGround()V" }, at = { @At("HEAD") })
    private void onJumpPre(CallbackInfo ci) {
        MxAddon.e.b(PlayerJumpEvent.aa(EventPhase.ev));
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;jumpFromGround()V" }, at = { @At("RETURN") })
    private void onJumpPost(CallbackInfo ci) {
        MxAddon.e.b(PlayerJumpEvent.aa(EventPhase.ew));
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;travel(Lnet/minecraft/world/phys/Vec3;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onTravelPre(Vec3 movementInput, CallbackInfo ci) {
        Player var3 = Player.class.cast(this);
        if (var3 == Bh.player) {
            PlayerTravelEvent var4 = PlayerTravelEvent.w(EventPhase.ev, var3);
            MxAddon.e.b(var4);
            if (var4.q()) {
                ci.cancel();
                var4 = PlayerTravelEvent.w(EventPhase.ew, var3);
                MxAddon.e.b(var4);
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/player/Player;travel(Lnet/minecraft/world/phys/Vec3;)V" }, at = { @At("RETURN") })
    private void onTravelPost(Vec3 movementInput, CallbackInfo ci) {
        Player var3 = Player.class.cast(this);
        if (var3 == Bh.player) {
            PlayerTravelEvent var4 = PlayerTravelEvent.w(EventPhase.ew, var3);
            MxAddon.e.b(var4);
        }
    }
}
