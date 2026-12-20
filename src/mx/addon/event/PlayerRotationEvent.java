/*
 * [去混淆] 原类: a.a.a.a.a.a.D
 * [去混淆] 新类: mx.addon.event.PlayerRotationEvent
 * [去混淆] 运行语义名: PlayerRotationEvent（event；依据: LocalPlayerMixin rotation() fires mutable yaw/pitch before movement packet）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class PlayerRotationEvent {

    private float b;

    private float c;

    public static final PlayerRotationEvent a = new PlayerRotationEvent();

    public void c(float yaw) {
        this.b = yaw;
    }

    public float d() {
        return this.c;
    }

    private PlayerRotationEvent() {
    }

    public static PlayerRotationEvent a(float yaw, float pitch) {
        a.b = yaw;
        a.c = pitch;
        return a;
    }

    public float b() {
        return this.b;
    }

    public void e(float pitch) {
        this.c = pitch;
    }
}
