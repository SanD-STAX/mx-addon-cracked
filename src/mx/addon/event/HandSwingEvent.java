/*
 * [去混淆] 原类: a.a.a.a.a.a.P
 * [去混淆] 新类: mx.addon.event.HandSwingEvent
 * [去混淆] 运行语义名: HandSwingEvent（event；依据: MultiPlayerGameModeMixin swing pre/post event carrying InteractionHand）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.world.InteractionHand;

public class HandSwingEvent extends mx.addon.event.Event {

    private static final HandSwingEvent Y = new HandSwingEvent();

    public InteractionHand b;

    public static HandSwingEvent ae(InteractionHand hand) {
        Y.b = hand;
        Y.p = mx.addon.event.EventPhase.ev;
        Y.r(false);
        return Y;
    }

    private HandSwingEvent() {
    }

    public static HandSwingEvent af(InteractionHand hand) {
        Y.b = hand;
        Y.p = mx.addon.event.EventPhase.ew;
        return Y;
    }
}
