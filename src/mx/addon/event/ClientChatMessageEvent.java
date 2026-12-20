/*
 * [去混淆] 原类: a.a.a.a.a.a.r
 * [去混淆] 新类: mx.addon.event.ClientChatMessageEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

public class ClientChatMessageEvent extends mx.addon.event.Event {

    private final String w;

    private int x = -1;

    public boolean z() {
        return this.x > 0;
    }

    public int A() {
        return this.x;
    }

    public ClientChatMessageEvent(String message, int id) {
        this.w = message;
        this.x = id;
    }

    public String B() {
        return this.w;
    }

    public ClientChatMessageEvent(String message) {
        this.w = message;
    }
}
