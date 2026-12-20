/*
 * [去混淆] 原类: a.a.a.a.a.a.v
 * [去混淆] 新类: mx.addon.event.MinecraftTickEvent
 * [去混淆] 运行语义名: MinecraftTickEvent（event；依据: MinecraftMixin tick HEAD/TAIL event with EventPhase）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class MinecraftTickEvent extends mx.addon.event.Event {

    private static final MinecraftTickEvent C = new MinecraftTickEvent();

    public static MinecraftTickEvent G(mx.addon.event.EventPhase stage) {
        C.p = stage;
        return C;
    }

    private MinecraftTickEvent() {
    }
}
