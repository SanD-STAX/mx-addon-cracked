/*
 * [去混淆] 原类: a.a.a.b.b.a.n
 * [去混淆] 新类: mx.addon.command.TradeCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.Items;

public class TradeCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            mx.addon.manager.CombatEventManager.hr = new mx.addon.gui.screen.CustomWindowsScreen(new mx.addon.gui.screen.ItemSearchListWidget(MxAddon.h));
        } else {
            String var2 = parameters[0];
            switch(var2) {
                case "reset":
                    MxAddon.h.F();
                    MxAddon.h.I(Items.ENCHANTED_BOOK.getDescriptionId());
                    MxAddon.h.I(Items.DIAMOND_BLOCK.getDescriptionId());
                    this.EF("§fItems list got reset");
                    return;
                case "clear":
                    MxAddon.h.F();
                    this.EF("§fItems list got clear");
                    return;
                case "list":
                    if (MxAddon.h.E().isEmpty()) {
                        this.EF("§fItems list is empty");
                        return;
                    }
                    for (String var5 : (java.lang.Iterable<String>) (MxAddon.h.E())) {
                        this.EF("§a" + var5);
                    }
                    return;
                case "add":
                    if (parameters.length == 2) {
                        MxAddon.h.I(parameters[1]);
                        this.EF("§f" + parameters[1] + (MxAddon.h.G(parameters[1]) ? " §ahas been added" : " §chas been removed"));
                        return;
                    }
                    this.EE();
                    return;
                case "remove":
                    if (parameters.length == 2) {
                        MxAddon.h.H(parameters[1]);
                        this.EF("§f" + parameters[1] + (MxAddon.h.G(parameters[1]) ? " §ahas been added" : " §chas been removed"));
                        return;
                    }
                    this.EE();
                    return;
                default:
                    if (parameters.length == 1) {
                        this.EF("§f" + parameters[0] + (MxAddon.h.G(parameters[0]) ? " §ais in whitelist" : " §cisn't in whitelist"));
                    } else {
                        this.EE();
                    }
            }
        }
    }

    public TradeCommand() {
        super("trade", "[\"\"/name/reset/clear/list] | [add/remove] [name]");
    }

    static {
        // [deobfuscated] recovered string pool (14 entries)
      a = new Object[] { "reset", "clear", "list", "add", "remove", "§fItems list got reset", "§fItems list got clear", "§fItems list is empty", " §ahas been added", " §chas been removed", " §ais in whitelist", " §cisn't in whitelist", "trade", "[\"\"/name/reset/clear/list] | [add/remove] [name]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        } else {
            String var3 = ((String) seperated.getLast()).toLowerCase();
            ArrayList var4 = new ArrayList();
            for (String var7 : List.of("add", "remove", "list", "reset", "clear")) {
                if (var3.equalsIgnoreCase(MxAddon.a() + "trade") || var7.toLowerCase().startsWith(var3)) {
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
