/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.dm
 * [去混淆] 新类: mx.addon.mixin.DeltaTrackerTimerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/DeltaTracker$Timer
 */
package mx.addon.mixin;

import mx.addon.event.TimerEvent;
import mx.addon.MxAddon;
import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ Timer.class })
public class DeltaTrackerTimerMixin {

    @Shadow
    private float deltaTicks;

    @Shadow
    private float deltaTickResidual;

    @Shadow
    private long lastMs;

    @Final
    @Shadow
    private float msPerTick;

    @Inject(method = { "Lnet/minecraft/client/DeltaTracker$Timer;advanceGameTime(J)I" }, at = { @At("HEAD") }, cancellable = true)
    private void beginRenderTickHook(long timeMillis, CallbackInfoReturnable cir) {
        TimerEvent var4 = TimerEvent.ag();
        MxAddon.e.b(var4);
        if (!var4.q()) {
            float var5 = var4.aj() ? var4.ah() : MxAddon.s.d();
            if (var5 == 1.0F) {
                return;
            }
            this.deltaTicks = (float) (timeMillis - this.lastMs) / this.msPerTick * var5;
            this.lastMs = timeMillis;
            this.deltaTickResidual = this.deltaTickResidual + this.deltaTicks;
            int var6 = (int) this.deltaTickResidual;
            this.deltaTickResidual -= var6;
            cir.setReturnValue(var6);
        }
    }
}
