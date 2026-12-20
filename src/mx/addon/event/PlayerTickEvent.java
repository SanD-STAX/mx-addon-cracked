/*
 * [去混淆] 原类: a.a.a.a.a.a.s
 * [去混淆] 新类: mx.addon.event.PlayerTickEvent
 * [去混淆] 运行语义名: PlayerTickEvent（event；依据: LocalPlayerMixin tick HEAD/RETURN event）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class PlayerTickEvent extends mx.addon.event.Event {

    private static final PlayerTickEvent y = new PlayerTickEvent();

    public static PlayerTickEvent C(mx.addon.event.EventPhase stage) {
        y.p = stage;
        return y;
    }

    private PlayerTickEvent() {
    }
}
