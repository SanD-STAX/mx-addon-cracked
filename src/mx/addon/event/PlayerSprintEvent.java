/*
 * [去混淆] 原类: a.a.a.a.a.a.F
 * [去混淆] 新类: mx.addon.event.PlayerSprintEvent
 * [去混淆] 运行语义名: PlayerSprintEvent（event；依据: EntityMixin/LivingEntityMixin setSprinting HEAD event with sprint boolean）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class PlayerSprintEvent extends mx.addon.event.Event {

    private static final PlayerSprintEvent M = new PlayerSprintEvent();

    private boolean N;

    public boolean V() {
        return this.N;
    }

    public void W(boolean sprint) {
        this.N = sprint;
    }

    public static PlayerSprintEvent U() {
        M.N = false;
        M.r(false);
        return M;
    }

    private PlayerSprintEvent() {
    }
}
