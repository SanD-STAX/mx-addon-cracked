/*
 * [去混淆] 原类: a.a.a.a.a.a.Y
 * [去混淆] 新类: mx.addon.event.ChatReceiveEvent
 * [去混淆] 运行语义名: ChatReceiveEvent（event；依据: ClientPacketListenerMixin chat packet event with message）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class ChatReceiveEvent extends mx.addon.event.Event {

    public String ah;

    public String w;

    private static final ChatReceiveEvent ag = new ChatReceiveEvent();

    public static ChatReceiveEvent am(String message) {
        ag.ah = message;
        ag.w = message;
        ag.r(false);
        return ag;
    }

    private ChatReceiveEvent() {
    }
}
