/*
 * [去混淆] 原类: a.a.a.a.a.a.C
 * [去混淆] 新类: mx.addon.event.PlayerPositionEvent
 * [去混淆] 运行语义名: PlayerPositionEvent（event；依据: ClientPacketListenerMixin onPlayerPositionLook fires with x/y/z）
 * [去混淆] 角色: 事件对象（MovementEvent）
 */
package mx.addon.event;

import net.minecraft.world.phys.Vec3;

public class PlayerPositionEvent {

    private final Vec3 a;

    public Vec3 a() {
        return this.a;
    }

    public PlayerPositionEvent(double x, double y, double z) {
        this.a = new Vec3(x, y, z);
    }
}
