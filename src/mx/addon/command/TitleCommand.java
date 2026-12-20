/*
 * [去混淆] 原类: a.a.a.b.b.a.j
 * [去混淆] 新类: mx.addon.command.TitleCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.IRC;
import mx.addon.MxAddon;
import java.util.Arrays;
import java.util.List;
public class TitleCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else if (!MxAddon.r.d()) {
            this.EF("§4你不是管理员，无法设置头衔。§7你的 HWID: §f" + mx.addon.hardware.HardwareIdProvider.a());
        } else if (Bh.player != null) {
            String var2 = Bh.player.getName().getString();
            String var3 = var2;
            String var4;
            if (parameters.length == 1) {
                var4 = parameters[0].trim();
            } else {
                var3 = parameters[0].trim();
                var4 = String.join(" ", Arrays.copyOfRange(parameters, 1, parameters.length)).trim();
            }
            if (var3.isEmpty()) {
                this.EE();
            } else {
                boolean var5 = var4.equalsIgnoreCase("clear") || var4.equalsIgnoreCase("reset");
                if (var5) {
                    var4 = "";
                }
                if (var4.length() > 16) {
                    var4 = var4.substring(0, 16);
                }
                IRC.Rv.Gi(var3, var4);
                if (var5) {
                    this.EF("§f已清除 §e" + var3 + "§f 的头衔");
                } else {
                    this.EF("§f已将 §e" + var3 + "§f 的头衔设置为 §c[" + var4 + "]§f");
                }
            }
        }
    }

    public TitleCommand() {
        super("name", "[头衔] | clear | <玩家名> [头衔] | <玩家名> clear");
    }

    static {
        // [deobfuscated] recovered string pool (6 entries)
      a = new Object[] { " ", "clear", "reset", "", "name", "[头衔] | clear | <玩家名> [头衔] | <玩家名> clear" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count == 1) {
            return new String[] { "clear" };
        } else {
            return count == 2 ? new String[] { "clear" } : null;
        }
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
