/*
 * [去混淆] 原类: a.a.a.a.a.a.E
 * [去混淆] 新类: mx.addon.event.AttackEvent
 * [去混淆] 运行语义名: AttackEvent（event；依据: MinecraftMixin doAttack pre/post/new cancellable event）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class AttackEvent extends mx.addon.event.Event {

    public static final AttackEvent L = new AttackEvent();

    public static AttackEvent S() {
        L.p = mx.addon.event.EventPhase.ev;
        return L;
    }

    public static AttackEvent T() {
        L.p = mx.addon.event.EventPhase.ew;
        return L;
    }
}
