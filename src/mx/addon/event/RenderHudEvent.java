/*
 * [去混淆] 原类: a.a.a.a.a.a.ac
 * [去混淆] 新类: mx.addon.event.RenderHudEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

import net.minecraft.client.gui.GuiGraphics;

public class RenderHudEvent {

    public GuiGraphics b;

    public float c;

    private static final RenderHudEvent a = new RenderHudEvent();

    public static RenderHudEvent a(GuiGraphics drawContext, float tickDelta) {
        a.b = drawContext;
        a.c = tickDelta;
        return a;
    }
}
