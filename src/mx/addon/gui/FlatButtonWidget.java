/*
 * [去混淆] 原类: a.a.a.b.c.e
 * [去混淆] 新类: mx.addon.gui.FlatButtonWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.OnPress;

public class FlatButtonWidget extends Button {

    protected void renderWidget(GuiGraphics context, int mouseX, int mouseY, float delta) {
        boolean var5 = this.isHovered();
        int var6 = var5 ? -1 : -1191182337;
        context.drawCenteredString(Minecraft.getInstance().font, this.getMessage(), this.getX() + this.getWidth() / 2, this.getY() + (this.getHeight() - 9) / 2, var6);
        if (var5) {
            context.fill(this.getX(), this.getY() + this.getHeight() - 1, this.getX() + this.getWidth(), this.getY() + this.getHeight(), -1996488705);
        }
    }

    public FlatButtonWidget(int x, int y, int width, int height, Component message, OnPress onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
    }
}
