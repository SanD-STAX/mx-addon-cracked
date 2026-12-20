/*
 * [去混淆] 原类: a.a.a.a.a.a.p
 * [去混淆] 新类: mx.addon.event.PlayerTravelEvent
 * [去混淆] 运行语义名: PlayerTravelEvent（event；依据: PlayerMixin travel HEAD/RETURN pre/post event with Player）
 * [去混淆] 角色: 事件对象（PlayerEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.player.Player;

public class PlayerTravelEvent extends mx.addon.event.Event {

    private static final PlayerTravelEvent t = new PlayerTravelEvent();

    private Player u;

    public static PlayerTravelEvent w(mx.addon.event.EventPhase stage, Player entity) {
        t.u = entity;
        t.p = stage;
        t.r(false);
        return t;
    }

    private PlayerTravelEvent() {
    }

    public Player x() {
        return this.u;
    }
}
