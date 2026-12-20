/*
 * [去混淆] 原类: a.a.a.b.b.a.q
 * [去混淆] 新类: mx.addon.command.GamemodeCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.util.List;
import net.minecraft.world.level.GameType;

public class GamemodeCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            String var2 = parameters[0];
            if (var2.equalsIgnoreCase("survival")) {
                Bh.gameMode.setLocalMode(GameType.SURVIVAL);
            } else if (var2.equalsIgnoreCase("creative")) {
                Bh.gameMode.setLocalMode(GameType.CREATIVE);
            } else if (var2.equalsIgnoreCase("adventure")) {
                Bh.gameMode.setLocalMode(GameType.ADVENTURE);
            } else if (var2.equalsIgnoreCase("spectator")) {
                Bh.gameMode.setLocalMode(GameType.SPECTATOR);
            }
        }
    }

    public GamemodeCommand() {
        super("gamemode", "[gamemode]");
    }

    static {
        // [deobfuscated] recovered string pool (6 entries)
      a = new Object[] { "survival", "creative", "adventure", "spectator", "gamemode", "[gamemode]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return count == 1 ? new String[] { "survival", "creative", "adventure", "spectator" } : null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
