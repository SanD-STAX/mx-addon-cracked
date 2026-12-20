/*
 * [去混淆] 原类: a.a.a.b.c.h
 * [去混淆] 新类: mx.addon.gui.ShulkerBoxPreviewScreen
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import mx.addon.module.ShulkerViewer;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.client.gui.screens.inventory.BookViewScreen.BookAccess;

public class ShulkerBoxPreviewScreen extends ShulkerBoxScreen {

    private final ItemStack[] k;

    private final ItemStack l;

    private final ResourceLocation j = ResourceLocation.parse("textures/gui/container/shulker_box.png");

    static Object m;

    static {
        // [deobfuscated] recovered string pool (1 entries)
      m = new Object[] { "textures/gui/container/shulker_box.png" };

    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return false;
    }

    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode != 256 && !mx.addon.render.MinecraftHolder.Bh.options.keyInventory.matches(keyCode, scanCode)) {
            return false;
        } else {
            this.onClose();
            return true;
        }
    }

    protected void renderBg(GuiGraphics context, float delta, int mouseX, int mouseY) {
        Color var5 = m(this.l);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, var5.getAlpha() / 255.0F);
        int var6 = (this.width - this.imageWidth) / 2;
        int var7 = (this.height - this.imageHeight) / 2;
        context.blit(this.j, var6, var7, 0, 0, this.imageWidth, this.imageHeight);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public ShulkerBoxPreviewScreen(ItemStack storageBlock, ItemStack[] contents) {
        super(new ShulkerBoxMenu(0, mx.addon.render.MinecraftHolder.Bh.player.getInventory(), new SimpleContainer(contents)), mx.addon.render.MinecraftHolder.Bh.player.getInventory(), storageBlock.getHoverName());
        this.k = contents;
        this.l = storageBlock;
    }

    public static Color m(ItemStack shulkerItem) {
        Item var1 = shulkerItem.getItem();
        Block var2;
        if (var1 instanceof BlockItem && (var2 = ((BlockItem) var1).getBlock()) instanceof ShulkerBoxBlock) {
            ShulkerBoxBlock var3 = (ShulkerBoxBlock) var2;
            DyeColor var4 = var3.getColor();
            if (var4 == null) {
                return Color.WHITE;
            } else {
                int var5 = var4.getTextureDiffuseColor();
                return new Color(var5);
            }
        } else {
            return Color.WHITE;
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 2 && this.hoveredSlot != null && !this.hoveredSlot.getItem().isEmpty() && mx.addon.render.MinecraftHolder.Bh.player.containerMenu.getCarried().isEmpty()) {
            ItemStack var6 = this.hoveredSlot.getItem();
            if (ShulkerViewer.BT(var6) || var6.getItem() == Items.ENDER_CHEST) {
                return ShulkerViewer.BV(this.hoveredSlot.getItem(), this.k, false);
            }
            if (var6.get(DataComponents.WRITTEN_BOOK_CONTENT) != null || var6.get(DataComponents.WRITABLE_BOOK_CONTENT) != null) {
                this.onClose();
                mx.addon.render.MinecraftHolder.Bh.setScreen(new BookViewScreen(BookAccess.fromItem(var6)));
                return true;
            }
        }
        return false;
    }

    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) {
            this.onClose();
            return true;
        } else {
            return false;
        }
    }

    private static Object n(char var0) {
        return ((Object[]) m)[var0];
    }
}
