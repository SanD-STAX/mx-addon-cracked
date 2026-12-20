/*
 * [去混淆] 原类: a.a.a.b.b.a.b
 * [去混淆] 新类: mx.addon.command.PrefixCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.ClientSetting;
import java.util.List;
public class PrefixCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else if (parameters[0].startsWith("/")) {
            this.EF("§fPlease specify keyCodec valid §bprefix.");
        } else {
            ClientSetting.Xp.prefix.ad(parameters[0]);
            this.EF("§bPrefix §fset to §e" + parameters[0]);
        }
    }

    public PrefixCommand() {
        super("prefix", "[prefix]");
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      a = new Object[] { "/", "§fPlease specify keyCodec valid §bprefix.", "prefix", "[prefix]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
