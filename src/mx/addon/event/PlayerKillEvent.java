/*
 * [去混淆] 原类: a.a.a.a.a.a.t
 * [去混淆] 新类: mx.addon.event.PlayerKillEvent
 * [去混淆] 运行语义名: PlayerKillEvent（event；依据: PlayerStatsManager fires after kill/death stat increment）
 * [去混淆] 角色: 事件对象（PlayerEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.player.Player;

public class PlayerKillEvent {

    private static final PlayerKillEvent a = new PlayerKillEvent();

    private Player b;

    public static PlayerKillEvent a(Player player) {
        a.b = player;
        return a;
    }

    private PlayerKillEvent() {
    }

    public Player b() {
        return this.b;
    }
}
