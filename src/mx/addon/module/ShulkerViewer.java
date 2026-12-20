/*
 * [去混淆] 原类: a.a.a.b.a.a.b.C
 * [去混淆] 新类: mx.addon.module.ShulkerViewer
 * [去混淆] 真实模块名: ShulkerViewer
 * [去混淆] 角色: Misc 分类模块类（真实模块名: ShulkerViewer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import mx.addon.accessor.ItemContainerContentsAccessor;
import java.awt.Color;
import java.util.Arrays;
import java.util.HashMap;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Unique;

public class ShulkerViewer extends mx.addon.module.Module {

    public final HashMap Mp;

    public final mx.addon.setting.DoubleSetting space;

    public final mx.addon.setting.DoubleSetting x;

    public final mx.addon.setting.DoubleSetting renderTime;

    public final mx.addon.setting.DoubleSetting y;

    public final mx.addon.setting.BooleanSetting peek;

    public final mx.addon.setting.BooleanSetting toolTips = this.bA(new mx.addon.setting.BooleanSetting("ToolTips", true));

    public static final ItemStack[] Mk = new ItemStack[27];

    public static ShulkerViewer Ml;

    public final mx.addon.setting.BooleanSetting icon = this.bA(new mx.addon.setting.BooleanSetting("Icon", true));

    public static int Mm;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.peek.u()) {
            Mm = 0;
            this.Mp.values().removeIf(shulker -> ((mx.addon.module.ShulkerViewerEntry) shulker).a(drawContext));
        }
    }

    public ShulkerViewer() {
        super("ShulkerViewer", mx.addon.module.Category.Misc);
        this.Mp = new HashMap();
        this.peek = this.bA(new mx.addon.setting.BooleanSetting("Peek", false).B());
        this.renderTime = this.bz(new mx.addon.setting.DoubleSetting("RenderTime", 10.0, 0.0, 100.0, 0.1, this.peek::y).X("s"));
        this.x = this.bz(new mx.addon.setting.DoubleSetting("X", 0, 0, 1500, this.peek::y));
        this.y = this.bz(new mx.addon.setting.DoubleSetting("Y", 120, 0, 1000, this.peek::y));
        this.space = this.bz(new mx.addon.setting.DoubleSetting("Space", 78.0, 0.0, 200.0, 1.0, this.peek::y));
        this.aU("潜影盒查看");
        Ml = this;
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.peek.u()) {
            for (AbstractClientPlayer var3 : (java.lang.Iterable<AbstractClientPlayer>) (MxAddon.x.tm())) {
                ItemStack var4 = var3.getMainHandItem();
                Item var5 = var4.getItem();
                if (!(var5 instanceof BlockItem) || !(((BlockItem) var5).getBlock() instanceof ShulkerBoxBlock)) {
                    var4 = var3.getOffhandItem();
                }
                if ((var5 = var4.getItem()) instanceof BlockItem && ((BlockItem) var5).getBlock() instanceof ShulkerBoxBlock) {
                    this.Mp.put(var3.getGameProfile().getId(), new ShulkerViewerEntry(this, var4, var3.getGameProfile().getName()));
                }
            }
        }
    }

    public static void BR(GuiGraphics context, int mouseX, int mouseY, ItemStack stack) {
        BU(stack, Mk);
        BS(context, mouseX, mouseY);
    }

    @Unique
    public static void BS(GuiGraphics context, int mouseX, int mouseY) {
        RenderSystem.disableDepthTest();
        GL11.glClear(256);
        PoseStack var10000 = context.pose();
        mouseX += 8;
        float var10001 = mouseX;
        mouseY -= 82;
        mx.addon.render.RenderUtils.dI(var10000, var10001, mouseY, 176.0F, 67.0F, new Color(0, 0, 0, 120));
        Lighting.setupFor3DItems();
        int var3 = 0;
        int var4 = 0;
        for (ItemStack var8 : Mk) {
            context.renderItem(var8, mouseX + 8 + var4 * 18, mouseY + 7 + var3 * 18);
            context.renderItemDecorations(Bh.font, var8, mouseX + 8 + var4 * 18, mouseY + 7 + var3 * 18);
            if (++var4 >= 9) {
                var4 = 0;
                var3++;
            }
        }
        Lighting.setupForFlatItems();
        RenderSystem.enableDepthTest();
    }

    public static boolean BT(ItemStack itemStack) {
        ItemContainerContentsAccessor var1 = (ItemContainerContentsAccessor)(Object) itemStack.get(DataComponents.CONTAINER);
        if (var1 != null && !var1.getStacks().isEmpty()) {
            return true;
        } else {
            CompoundTag var2 = ((CustomData) itemStack.getOrDefault(DataComponents.BLOCK_ENTITY_DATA, CustomData.EMPTY)).getUnsafe();
            return var2 != null && var2.contains("Items", 9);
        }
    }

    public static boolean BV(ItemStack itemStack, ItemStack[] contents, boolean pause) {
        if (!BT(itemStack) && itemStack.getItem() != Items.ENDER_CHEST) {
            return false;
        } else {
            BU(itemStack, contents);
            if (pause) {
                mx.addon.manager.CombatEventManager.hr = new mx.addon.gui.ShulkerBoxPreviewScreen(itemStack, contents);
            } else {
                Bh.setScreen(new mx.addon.gui.ShulkerBoxPreviewScreen(itemStack, contents));
            }
            return true;
        }
    }

    public static void BU(ItemStack itemStack, ItemStack[] items) {
        if (itemStack.getItem() == Items.ENDER_CHEST) {
            for (int var8 = 0; var8 < MxAddon.g.hs.size(); var8++) {
                items[var8] = (ItemStack) MxAddon.g.hs.get(var8);
            }
        } else {
            Arrays.fill(items, ItemStack.EMPTY);
            DataComponentMap var3 = itemStack.getComponents();
            if (!var3.has(DataComponents.CONTAINER)) {
                CustomData var6;
                if (var3.has(DataComponents.BLOCK_ENTITY_DATA) && (var6 = (CustomData) var3.get(DataComponents.BLOCK_ENTITY_DATA)).contains("Items")) {
                    ListTag var2 = (ListTag) var6.getUnsafe().get("Items");
                    for (int var4 = 0; var4 < var2.size(); var4++) {
                        byte var5 = var2.getCompound(var4).getByte("Slot");
                        if (var5 >= 0 && var5 < items.length) {
                            items[var5] = ItemStack.parseOptional(Bh.player.registryAccess(), var2.getCompound(var4));
                        }
                    }
                }
            } else {
                ItemContainerContentsAccessor var7 = (ItemContainerContentsAccessor)(Object) var3.get(DataComponents.CONTAINER);
                NonNullList var9 = var7.getStacks();
                for (int var10 = 0; var10 < var9.size(); var10++) {
                    if (var10 >= 0 && var10 < items.length) {
                        items[var10] = (ItemStack) var9.get(var10);
                    }
                }
            }
        }
    }
}
