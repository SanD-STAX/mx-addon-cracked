/*
 * [去混淆] 原类: a.a.a.b.b.a.k
 * [去混淆] 新类: mx.addon.command.BindCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
public class BindCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            String var2 = parameters[0];
            mx.addon.module.Module var3 = MxAddon.j.Bh(var2);
            if (var3 == null) {
                this.EF("§4Unknown module!");
            } else if (parameters.length == 1) {
                this.EF("§fPlease specify keyCodec §bkey§f.");
            } else {
                String var4 = parameters[1];
                if (var4 == null) {
                    this.EF("§4Unknown Error");
                } else {
                    if (var3.bp(var4.toUpperCase())) {
                        this.EF("§fBind for §r" + var3.gR() + "§f set to §r" + var4.toUpperCase());
                    }
                }
            }
        }
    }

    public BindCommand() {
        super("bind", "[module] [key]");
    }

    static {
        // [deobfuscated] recovered string pool (5 entries)
      a = new Object[] { "§4Unknown module!", "§fPlease specify keyCodec §bkey§f.", "§4Unknown Error", "bind", "[module] [key]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        } else {
            String var3 = ((String) seperated.getLast()).toLowerCase();
            ArrayList var4 = new ArrayList();
            for (mx.addon.module.Module var6 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AU())) {
                if (var3.equalsIgnoreCase(MxAddon.a() + "bind") || var6.gR().toLowerCase().startsWith(var3)) {
                    var4.add(var6.gR());
                }
            }
            int var10 = var4.size();
            String[] var11 = new String[var10];
            int var7 = 0;
            for (String var9 : (java.lang.Iterable<String>) (var4)) {
                var11[var7++] = var9;
            }
            return var11;
        }
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
