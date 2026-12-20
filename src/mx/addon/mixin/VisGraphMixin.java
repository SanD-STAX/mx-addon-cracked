/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.zw
 * [去混淆] 新类: mx.addon.mixin.VisGraphMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/chunk/VisGraph
 */
package mx.addon.mixin;

import mx.addon.event.VisGraphEvent;
import mx.addon.MxAddon;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.chunk.VisGraph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ VisGraph.class })
public abstract class VisGraphMixin {

    @Inject(method = { "Lnet/minecraft/client/renderer/chunk/VisGraph;setOpaque(Lnet/minecraft/core/BlockPos;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onMarkClosed(BlockPos pos, CallbackInfo info) {
        VisGraphEvent var3 = (VisGraphEvent) MxAddon.e.b(VisGraphEvent.u());
        if (var3.q()) {
            info.cancel();
        }
    }
}
