/*
 * [去混淆] 原类: a.a.a.a.b.j.b
 * [去混淆] 新类: mx.addon.world.PlayerUtils02
 * [去混淆] 角色: PlayerUtils helper
 */
package mx.addon.world;

import net.minecraft.world.entity.player.Player;

public class PlayerUtils02 {

    public final Player a;

    public final Player b;

    public PlayerUtils02(Player player, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        this.a = player;
        this.b = (Player) (ticks > 0 ? new PlayerUtils01(player, true, maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause) : player);
    }
}
