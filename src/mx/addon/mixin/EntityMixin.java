/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ab
 * [去混淆] 新类: mx.addon.mixin.EntityMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/entity/Entity
 */
package mx.addon.mixin;

import mx.addon.event.PlayerSprintEvent;
import mx.addon.event.ChangeLookDirectionEvent;
import mx.addon.render.MinecraftHolder;
import mx.addon.module.NoRender;
import mx.addon.module.Shader;
import mx.addon.module.Velocity;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Entity.class })
public abstract class EntityMixin {

    @Shadow
    private static final int FLAG_SPRINTING = 3;

    @Inject(method = { "Lnet/minecraft/world/entity/Entity;turn(DD)V" }, at = { @At("HEAD") }, cancellable = true)
    private void hookChangeLookDirection(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if (Entity.class.cast(this) == MinecraftHolder.Bh.player) {
            ChangeLookDirectionEvent var6 = ChangeLookDirectionEvent.j(Entity.class.cast(this), cursorDeltaX, cursorDeltaY);
            MxAddon.e.b(var6);
            if (var6.q()) {
                ci.cancel();
            }
        }
    }

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/world/entity/Entity;isInvisibleTo(Lnet/minecraft/world/entity/player/Player;)Z" }, cancellable = true)
    private void onIsInvisibleCheck(Player message, CallbackInfoReturnable cir) {
        if (NoRender.Nb.bb() && NoRender.Nb.invisible.u()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/Entity;isCurrentlyGlowing()Z" }, at = { @At("HEAD") }, cancellable = true)
    void isGlowingHook(CallbackInfoReturnable cir) {
        if (Shader.HT.bb()) {
            cir.setReturnValue(Shader.HT.yL(Entity.class.cast(this)));
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/Entity;push(Lnet/minecraft/world/entity/Entity;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void pushAwayFromHook(Entity entity, CallbackInfo ci) {
        if (Velocity.jE.bb() && Velocity.jE.jS.u() && Entity.class.cast(this) == Minecraft.getInstance().player) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/Entity;isOnFire()Z" }, at = { @At("HEAD") }, cancellable = true)
    void isOnFireHook(CallbackInfoReturnable cir) {
        if (NoRender.Nb.bb() && NoRender.Nb.entityFire.u()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = { "Lnet/minecraft/world/entity/Entity;setSprinting(Z)V" }, at = { @At("HEAD") }, cancellable = true)
    public void setSprintingHook(CallbackInfo ci) {
        if (Entity.class.cast(this) == Minecraft.getInstance().player) {
            PlayerSprintEvent var2 = PlayerSprintEvent.U();
            MxAddon.e.b(var2);
            if (var2.q()) {
                ci.cancel();
                boolean var3 = var2.V();
                this.setSharedFlag(3, var3);
            }
        }
    }

    @Shadow
    protected void setSharedFlag(int index, boolean value) {
    }
}
