/*
 * [去混淆] 原类: a.a.a.a.a.a.w
 * [去混淆] 新类: mx.addon.event.ClientTickEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

public class ClientTickEvent extends mx.addon.event.Event {

    private static final ClientTickEvent D = new ClientTickEvent();

    public static ClientTickEvent H() {
        D.r(false);
        return D;
    }
}
