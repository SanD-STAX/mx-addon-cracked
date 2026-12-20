/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.sl
 * [去混淆] 新类: mx.addon.mixin.GuiGraphicsMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/GuiGraphics
 */
package mx.addon.mixin;

import mx.addon.module.ShulkerViewer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ GuiGraphics.class })
public class GuiGraphicsMixin {

    @Unique
    private static final ItemStack[] ITEMS = new ItemStack[27];

    @Final
    @Shadow
    private PoseStack pose;

    @Inject(method = { "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V" }, at = { @At("TAIL") })
    public void onDrawItem(Font textRenderer, ItemStack stack, int x, int y, String countOverride, CallbackInfo ci) {
        if (ShulkerViewer.Ml.bb() && ShulkerViewer.Ml.icon.u() && stack.getItem() instanceof BlockItem && ((BlockItem) stack.getItem()).getBlock() instanceof ShulkerBoxBlock) {
            ShulkerViewer.BU(stack, ITEMS);
            for (ItemStack var10 : ITEMS) {
                if (!var10.isEmpty()) {
                    this.pose.pushPose();
                    this.pose.scale(0.5F, 0.5F, 1.0F);
                    this.renderItem(var10, x * 2 + 20, y * 2 + 20);
                    this.pose.popPose();
                    return;
                }
            }
        }
    }

    @Shadow
    public void renderItem(ItemStack item, int x, int y) {
    }
}
