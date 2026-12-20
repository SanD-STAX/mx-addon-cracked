/*
 * [去混淆] 原类: a.a.a.a.a.a.J
 * [去混淆] 新类: mx.addon.event.PlayerJumpEvent
 * [去混淆] 运行语义名: PlayerJumpEvent（event；依据: PlayerMixin jump HEAD/RETURN event with EventPhase）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class PlayerJumpEvent extends mx.addon.event.Event {

    private static final PlayerJumpEvent T = new PlayerJumpEvent();

    public static PlayerJumpEvent aa(mx.addon.event.EventPhase stage) {
        T.p = stage;
        return T;
    }

    private PlayerJumpEvent() {
    }
}
