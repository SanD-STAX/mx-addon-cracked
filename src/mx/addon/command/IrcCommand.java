/*
 * [去混淆] 原类: a.a.a.b.b.a.v
 * [去混淆] 新类: mx.addon.command.IrcCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.IRC;
import java.util.List;
public class IrcCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        IRC var2 = IRC.Rv;
        if (var2 == null) {
            this.EF("§4IRC 模块未加载");
        } else if (parameters.length != 0 && !parameters[0].equalsIgnoreCase("status")) {
            String var3 = parameters.length > 1 ? String.join(" ", parameters).substring(parameters[0].length()).trim() : "";
            if (parameters[0].equalsIgnoreCase("server")) {
                var2.Gw(var3, null);
                this.EF("§f中继地址已设置为 §e" + var2.Gr() + "§f，正在重连...");
            } else if (parameters[0].equalsIgnoreCase("token")) {
                var2.Gw(null, var3);
                this.EF("§f令牌已更新为 §e" + var2.Gt() + "§f，正在重连...");
            } else {
                this.EE();
            }
        } else {
            this.EF("§7状态: §f" + var2.Gu() + "  §7地址: §f" + var2.Gr() + "  §7令牌: §f" + var2.Gt() + "  §7已同步用户: §f" + var2.Gv());
        }
    }

    public IrcCommand() {
        super("irc", "[server <地址>] | [token <令牌>]");
    }

    static {
        // [deobfuscated] recovered string pool (8 entries)
      a = new Object[] { "§4IRC 模块未加载", "status", " ", "", "server", "token", "irc", "[server <地址>] | [token <令牌>]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return count == 1 ? new String[] { "status", "server", "token" } : null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
