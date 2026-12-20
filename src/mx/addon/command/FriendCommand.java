/*
 * [去混淆] 原类: a.a.a.b.b.a.a
 * [去混淆] 新类: mx.addon.command.FriendCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.manager.FriendManager;
import java.util.List;
public class FriendCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length < 3) {
            this.EE();
        } else if (!("friend").equalsIgnoreCase(parameters[0])) {
            this.EE();
        } else {
            String var2 = parameters[1].toLowerCase();
            if (!var2.equals("add") && !var2.equals("remove")) {
                this.EE();
            } else if (!FriendManager.aq()) {
                this.EF("§cYou are not allowed to use this command.");
            } else {
                StringBuilder var3 = new StringBuilder();
                for (int var4 = 2; var4 < parameters.length; var4++) {
                    if (var4 > 2) {
                        var3.append(' ');
                    }
                    var3.append(parameters[var4]);
                }
                String var5 = var3.toString().trim();
                if (var5.length() >= 2 && var5.startsWith("\"") && var5.endsWith("\"")) {
                    var5 = var5.substring(1, var5.length() - 1).trim();
                }
                if (var5.isEmpty()) {
                    this.EE();
                } else if (var2.equals("add")) {
                    if (FriendManager.ar(var5)) {
                        this.EF("§aForce friend §f" + var5 + " §ahas been added");
                    } else {
                        this.EF("§cForce friend §f" + var5 + " §calready exists");
                    }
                } else {
                    if (FriendManager.as(var5)) {
                        this.EF("§aForce friend §f" + var5 + " §ahas been removed");
                    } else {
                        this.EF("§cForce friend §f" + var5 + " §cnot found");
                    }
                }
            }
        }
    }

    public FriendCommand() {
        super("force", "friend add/remove \"名字\"");
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      a = new Object[] { "friend", "add", "remove", "§cYou are not allowed to use this command.", "\"", "force", "friend add/remove \"名字\"" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count == 1) {
            return new String[] { "friend" };
        } else {
            return count == 2 ? new String[] { "add", "remove" } : null;
        }
    }

    private static Object L(char var0) {
        return ((Object[]) a)[var0];
    }
}
