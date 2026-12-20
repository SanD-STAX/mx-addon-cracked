/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.yq
 * [去混淆] 新类: mx.addon.mixin.ShulkerBoxBlockMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/level/block/ShulkerBoxBlock
 */
package mx.addon.mixin;

import mx.addon.module.ShulkerViewer;
import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.item.Item.TooltipContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ShulkerBoxBlock.class })
public class ShulkerBoxBlockMixin {

    @Inject(method = { "Lnet/minecraft/world/level/block/ShulkerBoxBlock;appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/List;Lnet/minecraft/world/item/TooltipFlag;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onAppendTooltip(ItemStack stack, TooltipContext context, List tooltip, TooltipFlag options, CallbackInfo ci) {
        if (ShulkerViewer.Ml.bb() && ShulkerViewer.Ml.toolTips.u()) {
            ci.cancel();
        }
    }
}
