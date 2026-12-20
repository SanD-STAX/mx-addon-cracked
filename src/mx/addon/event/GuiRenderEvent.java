/*
 * [去混淆] 原类: a.a.a.a.a.a.T
 * [去混淆] 新类: mx.addon.event.GuiRenderEvent
 * [去混淆] 运行语义名: GuiRenderEvent（event；依据: GuiMixin fires with GuiGraphics）
 * [去混淆] 角色: 事件对象（RenderEvent）
 */
package mx.addon.event;

import net.minecraft.client.gui.GuiGraphics;

public class GuiRenderEvent {

    private static final GuiRenderEvent a = new GuiRenderEvent();

    public GuiGraphics b;

    public static GuiRenderEvent a(GuiGraphics drawContext) {
        a.b = drawContext;
        return a;
    }
}
