/*
 * [去混淆] 原类: a.a.a.b.b.a.e
 * [去混淆] 新类: mx.addon.command.BindsCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class BindsCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        ArrayList var2 = new ArrayList();
        for (mx.addon.module.Module var4 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
            if (var4.ba().m() != -1) {
                var2.add("§f" + var4.aX() + " §7- §r" + var4.ba().n());
            }
        }
        Iterator var6 = var2.iterator();
        int var7 = 0;
        StringBuilder var5 = new StringBuilder();
        while (var6.hasNext()) {
            if (var7 == 0) {
                var5 = new StringBuilder((String) var6.next());
            } else {
                var5.append("§7, ").append((String) var6.next());
            }
            if (++var7 >= 3 || !var6.hasNext()) {
                this.EF(var5.toString());
                var7 = 0;
            }
        }
    }

    public BindsCommand() {
        super("binds", "");
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      a = new Object[] { "§7, ", "binds", "" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
