/*
 * [去混淆] 原类: a.a.a.b.b.a.r
 * [去混淆] 新类: mx.addon.command.CleanerCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.Items;

public class CleanerCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            mx.addon.manager.CombatEventManager.hr = new mx.addon.gui.screen.CustomWindowsScreen(new mx.addon.gui.screen.ItemSearchListWidget(MxAddon.i));
        } else {
            String var2 = parameters[0];
            switch(var2) {
                case "reset":
                    MxAddon.i.F();
                    MxAddon.i.I(Items.NETHERITE_SWORD.getDescriptionId());
                    MxAddon.i.I(Items.NETHERITE_PICKAXE.getDescriptionId());
                    MxAddon.i.I(Items.NETHERITE_HELMET.getDescriptionId());
                    MxAddon.i.I(Items.NETHERITE_CHESTPLATE.getDescriptionId());
                    MxAddon.i.I(Items.NETHERITE_LEGGINGS.getDescriptionId());
                    MxAddon.i.I(Items.NETHERITE_BOOTS.getDescriptionId());
                    MxAddon.i.I(Items.OBSIDIAN.getDescriptionId());
                    MxAddon.i.I(Items.ENDER_CHEST.getDescriptionId());
                    MxAddon.i.I(Items.ENDER_PEARL.getDescriptionId());
                    MxAddon.i.I(Items.ENCHANTED_GOLDEN_APPLE.getDescriptionId());
                    MxAddon.i.I(Items.EXPERIENCE_BOTTLE.getDescriptionId());
                    MxAddon.i.I(Items.COBWEB.getDescriptionId());
                    MxAddon.i.I(Items.POTION.getDescriptionId());
                    MxAddon.i.I(Items.SPLASH_POTION.getDescriptionId());
                    MxAddon.i.I(Items.TOTEM_OF_UNDYING.getDescriptionId());
                    MxAddon.i.I(Items.END_CRYSTAL.getDescriptionId());
                    MxAddon.i.I(Items.ELYTRA.getDescriptionId());
                    MxAddon.i.I(Items.FLINT_AND_STEEL.getDescriptionId());
                    MxAddon.i.I(Items.PISTON.getDescriptionId());
                    MxAddon.i.I(Items.STICKY_PISTON.getDescriptionId());
                    MxAddon.i.I(Items.REDSTONE_BLOCK.getDescriptionId());
                    MxAddon.i.I(Items.GLOWSTONE.getDescriptionId());
                    MxAddon.i.I(Items.RESPAWN_ANCHOR.getDescriptionId());
                    MxAddon.i.I(Items.ANVIL.getDescriptionId());
                    this.EF("§fItems list got reset");
                    return;
                case "clear":
                    MxAddon.i.E().clear();
                    this.EF("§fItems list got clear");
                    return;
                case "list":
                    if (MxAddon.i.E().isEmpty()) {
                        this.EF("§fItems list is empty");
                        return;
                    }
                    for (String var5 : (java.lang.Iterable<String>) (MxAddon.i.E())) {
                        this.EF("§a" + var5);
                    }
                    return;
                case "add":
                    if (parameters.length == 2) {
                        MxAddon.i.I(parameters[1]);
                        this.EF("§f" + parameters[1] + (MxAddon.i.Y(parameters[1]) ? " §ahas been added" : " §chas been removed"));
                        return;
                    }
                    this.EE();
                    return;
                case "remove":
                    if (parameters.length == 2) {
                        MxAddon.i.H(parameters[1]);
                        this.EF("§f" + parameters[1] + (MxAddon.i.Y(parameters[1]) ? " §ahas been added" : " §chas been removed"));
                        return;
                    }
                    this.EE();
                    return;
                default:
                    if (parameters.length == 1) {
                        this.EF("§f" + parameters[0] + (MxAddon.i.Y(parameters[0]) ? " §ais in whitelist" : " §cisn't in whitelist"));
                    } else {
                        this.EE();
                    }
            }
        }
    }

    public CleanerCommand() {
        super("cleaner", "[\"\"/name/reset/clear/list] | [add/remove] [name]");
    }

    static {
        // [deobfuscated] recovered string pool (14 entries)
      a = new Object[] { "reset", "clear", "list", "add", "remove", "§fItems list got reset", "§fItems list got clear", "§fItems list is empty", " §ahas been added", " §chas been removed", " §ais in whitelist", " §cisn't in whitelist", "cleaner", "[\"\"/name/reset/clear/list] | [add/remove] [name]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        } else {
            String var3 = ((String) seperated.getLast()).toLowerCase();
            ArrayList var4 = new ArrayList();
            for (String var7 : List.of("add", "remove", "list", "reset", "clear")) {
                if (var3.equalsIgnoreCase(MxAddon.a() + "cleaner") || var7.toLowerCase().startsWith(var3)) {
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
