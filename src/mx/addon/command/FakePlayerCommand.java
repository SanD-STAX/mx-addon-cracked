/*
 * [去混淆] 原类: a.a.a.b.b.a.p
 * [去混淆] 新类: mx.addon.command.FakePlayerCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
public class FakePlayerCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            mx.addon.module.FakePlayer.rc.bd();
        } else {
            String var2 = parameters[0];
            boolean var3 = false;
            switch(var2) {
                case "record":
                    mx.addon.module.FakePlayer.rc.rh.v(!mx.addon.module.FakePlayer.rc.rh.u());
                    break;
                case "play":
                    mx.addon.module.FakePlayer.rc.ri.v(!mx.addon.module.FakePlayer.rc.ri.u());
                    break;
                default:
                    this.EE();
            }
        }
    }

    public FakePlayerCommand() {
        super("fakeplayer", "[record/play]");
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      a = new Object[] { "record", "play", "fakeplayer", "[record/play]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        } else {
            String var3 = ((String) seperated.getLast()).toLowerCase();
            ArrayList var4 = new ArrayList();
            for (String var7 : List.of("record", "play")) {
                if (var3.equalsIgnoreCase(MxAddon.a() + "fakeplayer") || var7.toLowerCase().startsWith(var3)) {
                    var4.add(var7);
                }
            }
            int var11 = var4.size();
            String[] var12 = new String[var11];
            int var8 = 0;
            for (String var10 : (java.lang.Iterable<String>) (var4)) {
                var12[var8++] = var10;
            }
            return var12;
        }
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
