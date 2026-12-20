/*
 * [去混淆] 原类: a.a.a.a.a.a.M
 * [去混淆] 新类: mx.addon.event.PlayerDeathEvent
 * [去混淆] 运行语义名: PlayerDeathEvent（event；依据: PlayerStatsManager fires when tracked player becomes dead/dying）
 * [去混淆] 角色: 事件对象（PlayerEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.player.Player;

public class PlayerDeathEvent {

    private static final PlayerDeathEvent a = new PlayerDeathEvent();

    private Player b;

    public static PlayerDeathEvent a(Player player) {
        a.b = player;
        return a;
    }

    private PlayerDeathEvent() {
    }

    public Player b() {
        return this.b;
    }
}
