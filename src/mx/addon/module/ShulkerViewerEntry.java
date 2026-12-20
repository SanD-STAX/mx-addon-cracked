/*
 * [去混淆] 原类: a.a.a.b.a.a.b.S
 * [去混淆] 新类: mx.addon.module.ShulkerViewerEntry
 * [去混淆] 运行语义名: ShulkerViewerEntry（module；依据: ShulkerViewer preview entry: ItemStack, name, CooldownTimer）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.Objects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

class ShulkerViewerEntry {
    // [field-restore] restored from original class
    mx.addon.module.ShulkerViewer d;


    final String b;

    final ItemStack a;

    private final mx.addon.math.CooldownTimer c;

    public boolean a(GuiGraphics context) {
        if (this.c.d(this.d.renderTime.O())) {
            return true;
        } else {
            ShulkerViewer.BR(context, this.d.x.Q() - 8, this.d.y.Q() + ShulkerViewer.Mm, this.a);
            Font var2 = mx.addon.render.MinecraftHolder.Bh.font;
            int var3 = this.d.x.Q();
            int var4 = this.d.y.Q() + ShulkerViewer.Mm;
            Objects.requireNonNull(mx.addon.render.MinecraftHolder.Bh.font);
            context.drawString(var2, this.b, var3, var4 - 9 - 82, -1, true);
            ShulkerViewer.Mm = ShulkerViewer.Mm + this.d.space.Q();
            return false;
        }
    }

    public ShulkerViewerEntry(final ShulkerViewer this$0, ItemStack itemStack, String name) {
        this.d = this$0;
        this.a = itemStack;
        this.c = new mx.addon.math.CooldownTimer();
        this.b = name;
    }
}
