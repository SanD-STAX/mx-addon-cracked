/*
 * [去混淆] 原类: a.a.a.a.a.a.O
 * [去混淆] 新类: mx.addon.event.ScreenChangeEvent
 * [去混淆] 运行语义名: ScreenChangeEvent（event；依据: MinecraftMixin setScreen HEAD cancellable event with Screen）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.client.gui.screens.Screen;

public class ScreenChangeEvent extends mx.addon.event.Event {

    private static final ScreenChangeEvent W = new ScreenChangeEvent();

    public Screen X;

    public static ScreenChangeEvent ad(Screen screen) {
        W.X = screen;
        W.r(false);
        return W;
    }

    private ScreenChangeEvent() {
    }
}
