/*
 * [去混淆] 原类: a.a.a.a.a.a.X
 * [去混淆] 新类: mx.addon.event.WindowResizeEvent
 * [去混淆] 运行语义名: WindowResizeEvent（event；依据: MinecraftMixin onResolutionChanged fires with Window）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import com.mojang.blaze3d.platform.Window;

public class WindowResizeEvent {

    private final Window P;

    public Window W() {
        return this.P;
    }

    public WindowResizeEvent(Window window) {
        this.P = window;
    }
}
