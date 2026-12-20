/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.zk
 * [去混淆] 新类: mx.addon.mixin.AbstractContainerScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/inventory/AbstractContainerScreen
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.ShulkerViewer;
import mx.addon.module.AutoRegearLala;
import mx.addon.MxAddon;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ AbstractContainerScreen.class })
public abstract class AbstractContainerScreenMixin extends Screen implements MenuAccess {

    @Unique
    private static final ItemStack[] ITEMS = new ItemStack[27];

    @Shadow
    @Nullable
    protected Slot hoveredSlot;

    @Shadow
    protected int leftPos;

    @Shadow
    protected int topPos;

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = { "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;mouseClicked(DDI)Z" }, at = { @At("HEAD") }, cancellable = true)
    private void mouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable cir) {
        ItemStack var7;
        if (button == 2 && this.hoveredSlot != null && !this.hoveredSlot.getItem().isEmpty() && MinecraftHolder.Bh.player.containerMenu.getCarried().isEmpty() && ShulkerViewer.Ml.bb() && (ShulkerViewer.BT(var7 = this.hoveredSlot.getItem()) || var7.getItem() == Items.ENDER_CHEST && MxAddon.g.hw)) {
            cir.setReturnValue(ShulkerViewer.BV(this.hoveredSlot.getItem(), ITEMS, false));
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onRenderHead(GuiGraphics context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (AutoRegearLala.ez != null && AutoRegearLala.ez.bb() && AutoRegearLala.ez.eQ) {
            ci.cancel();
        }
        if (AutoRegearLala.ez != null && AutoRegearLala.ez.bb() && AutoRegearLala.ez.eQ) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V" }, at = { @At("RETURN") })
    private void onRender(GuiGraphics context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (ShulkerViewer.Ml.bb() && ShulkerViewer.Ml.toolTips.u() && this.hoveredSlot != null && !this.hoveredSlot.getItem().isEmpty() && this.minecraft.player.inventoryMenu.getCarried().isEmpty() && (ShulkerViewer.BT(this.hoveredSlot.getItem()) || this.hoveredSlot.getItem().getItem() == Items.ENDER_CHEST && MxAddon.g.hw)) {
            ShulkerViewer.BR(context, mouseX, mouseY, this.hoveredSlot.getItem());
        }
    }

    @Shadow
    public abstract void renderBackground(GuiGraphics var1, int var2, int var3, float var4);
}
