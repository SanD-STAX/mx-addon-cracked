/*
 * [去混淆] 原类: a.a.a.b.b.a.w
 * [去混淆] 新类: mx.addon.command.KitCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
public class KitCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            String var2 = parameters[0];
            switch(var2) {
                case "list":
                    if (parameters.length != 1) {
                        this.EE();
                        return;
                    } else {
                        try {
                            File[] var15 = MxAddon.i.v.listFiles();
                            if (var15 == null || var15.length == 0) {
                                this.EF("No kits found");
                                return;
                            }
                            for (File var8 : var15) {
                                if (var8.getName().endsWith(".kit")) {
                                    String var9 = var8.getName();
                                    this.EF("Kit: [" + var9.substring(0, var9.length() - 4) + "]");
                                }
                            }
                        } catch (Exception var13) {
                            var13.printStackTrace();
                        }
                        return;
                    }
                case "create":
                    if (parameters.length == 2) {
                        if (Bh.player == null) {
                            return;
                        }
                        try {
                            mx.addon.module.Kit.kY.eP.ad(parameters[1]);
                            mx.addon.module.Kit.kY.kZ.v(true);
                            this.EF("§fKit [" + parameters[1] + "] created");
                        } catch (Exception var12) {
                            this.EF("§fKit [" + parameters[1] + "] create failed");
                            var12.printStackTrace();
                        }
                        return;
                    }
                    this.EE();
                    return;
                case "delete":
                    if (parameters.length == 2) {
                        try {
                            boolean var14 = MxAddon.i.ad(parameters[1]);
                            if (var14) {
                                this.EF("§fKit [" + parameters[1] + "] removed");
                            } else {
                                this.EF("§fKit [" + parameters[1] + "] not found");
                            }
                        } catch (Exception var11) {
                            var11.printStackTrace();
                        }
                        return;
                    }
                    this.EE();
                    return;
                case "load":
                    if (parameters.length == 2) {
                        try {
                            String var4 = mx.addon.module.Kit.kY.eP.ab();
                            mx.addon.module.Kit.kY.eP.ad(parameters[1]);
                            this.EF("§fKit [" + parameters[1] + "] loaded");
                            mx.addon.module.Kit.kY.eP.ad(var4);
                        } catch (Exception var10) {
                            this.EF("§fKit [" + parameters[1] + "] load failed");
                            var10.printStackTrace();
                        }
                        return;
                    }
                    this.EE();
                    return;
                default:
                    this.EE();
            }
        }
    }

    public KitCommand() {
        super("kit", "[list] | [create/delete] [name]");
    }

    static {
        // [deobfuscated] recovered string pool (8 entries)
      a = new Object[] { "list", "create", "delete", "load", "No kits found", ".kit", "kit", "[list] | [create/delete] [name]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        if (count != 1) {
            return null;
        } else {
            String var3 = ((String) seperated.getLast()).toLowerCase();
            ArrayList var4 = new ArrayList();
            for (String var7 : List.of("list", "create", "delete", "load")) {
                if (var3.equalsIgnoreCase(MxAddon.a() + "kit") || var7.toLowerCase().startsWith(var3)) {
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
