/*
 * [去混淆] 原类: a.a.a.a.a.a.j
 * [去混淆] 新类: mx.addon.event.ItemUseEvent
 * [去混淆] 运行语义名: ItemUseEvent（event；依据: MultiPlayerGameModeMixin useItem/useItemOn pre/post hand event）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.world.InteractionHand;

public class ItemUseEvent extends mx.addon.event.Event {

    private static final ItemUseEvent n = new ItemUseEvent();

    public InteractionHand b;

    public static ItemUseEvent m(InteractionHand hand) {
        n.b = hand;
        n.p = mx.addon.event.EventPhase.ev;
        n.r(false);
        return n;
    }

    private ItemUseEvent() {
    }

    public static ItemUseEvent n(InteractionHand hand) {
        n.b = hand;
        n.p = mx.addon.event.EventPhase.ew;
        return n;
    }
}
