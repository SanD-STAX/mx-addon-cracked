/*
 * [去混淆] 原类: a.a.a.b.b.a.o
 * [去混淆] 新类: mx.addon.command.EnemyCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.EnemyClient;
import mx.addon.MxAddon;
import java.io.File;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

public class EnemyCommand extends mx.addon.command.Command {

    static Object a;

    private void uf(String method, String group, String parameter) {
        if (method.equals("del")) {
            mx.addon.render.EnemyNameList var13 = MxAddon.q.P(group);
            if (var13 == null) {
                this.EF("§fEnemies group does not exist");
            } else {
                MxAddon.q.Q(group);
                new File(mx.addon.manager.EnemyManager.c("enemy"), group + ".txt").delete();
                EnemyClient.Ki.rY();
                this.EF("§fEnemies group has deleted");
            }
        } else {
            mx.addon.render.EnemyNameList var4 = MxAddon.q.P(group);
            if (var4 == null) {
                var4 = new mx.addon.render.EnemyNameList(group);
                MxAddon.q.r.add(var4);
                EnemyClient.Ki.rY();
            }
            switch(method) {
                case "reset":
                    var4.i();
                    this.EF("§fEnemies list got reset");
                    return;
                case "list":
                    if (var4.c().isEmpty()) {
                        this.EF("§fEnemies list is empty");
                        return;
                    } else {
                        StringBuilder var7 = new StringBuilder();
                        int var8 = 0;
                        boolean var9 = true;
                        boolean var10 = true;
                        for (mx.addon.render.NamedToggle var12 : (java.lang.Iterable<mx.addon.render.NamedToggle>) (var4.c())) {
                            if (!var9) {
                                var7.append(", ");
                            }
                            var7.append(var12.a());
                            var9 = false;
                            if (++var8 > 3) {
                                this.EF((var10 ? "§eEnemies §a" : "§a") + var7);
                                var7 = new StringBuilder();
                                var10 = false;
                                var9 = true;
                                var8 = 0;
                            }
                        }
                        if (var9) {
                            this.EF("§a" + var7);
                        }
                        return;
                    }
                case "add":
                    if (parameter != null) {
                        var4.f(parameter);
                        this.EF("§f" + parameter + (MxAddon.q.L(parameter) ? " §chas been marked as enemy" : " §chas been removed from enemies"));
                        return;
                    }
                    this.EE();
                    return;
                case "remove":
                    if (parameter != null) {
                        var4.e(parameter);
                        this.EF("§f" + parameter + (MxAddon.q.L(parameter) ? " §cstill marked as enemy" : " §ahas been unmarked"));
                        return;
                    }
                    this.EE();
                    return;
                default:
                    this.EE();
            }
        }
    }

    @Override
    public String[] K(int count, List seperated) {
        if (count == 1) {
            return new String[] { "add", "remove", "list", "del" };
        } else if (count > 3) {
            return null;
        } else if (!((String) seperated.getLast()).equals("add") && !((String) seperated.getLast()).equals("remove")) {
            return null;
        } else {
            ClientPacketListener var3 = Bh.getConnection();
            if (var3 == null) {
                return null;
            } else {
                Collection var4 = var3.getOnlinePlayers();
                String[] var5 = new String[var4.size()];
                int var6 = 0;
                for (PlayerInfo var8 : (java.lang.Iterable<PlayerInfo>) (var4)) {
                    var5[var6++] = var8.getProfile().getName();
                }
                return var5;
            }
        }
    }

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            String var2 = parameters[0];
            switch(var2) {
                case "reset":
                case "add":
                case "remove":
                    String var13 = null;
                    if (parameters.length == 2) {
                        var13 = parameters[1];
                    }
                    this.uf(parameters[0], "default", var13);
                    return;
                case "del":
                    if (parameters.length < 2) {
                        this.EE();
                        return;
                    }
                    this.uf("del", parameters[1], null);
                    return;
                case "list":
                    if (MxAddon.q.r.isEmpty()) {
                        this.EF("§fEnemies list is empty");
                        return;
                    }
                    StringBuilder var12 = new StringBuilder();
                    int var5 = 0;
                    for (mx.addon.render.EnemyNameList var7 : (java.lang.Iterable<mx.addon.render.EnemyNameList>) (MxAddon.q.r)) {
                        boolean var8 = true;
                        boolean var9 = true;
                        var5 = 0;
                        var12.append("Group:").append(var7.d()).append("\n");
                        for (mx.addon.render.NamedToggle var11 : (java.lang.Iterable<mx.addon.render.NamedToggle>) (var7.c())) {
                            if (!var8) {
                                var12.append(", ");
                            }
                            var12.append(var11.a());
                            var8 = false;
                            if (++var5 > 3) {
                                this.EF((var9 ? "§eEnemies §a" : "§a") + var12);
                                var12 = new StringBuilder();
                                var9 = false;
                                var8 = true;
                                var5 = 0;
                            }
                        }
                        var12.append("\n");
                    }
                    this.EF("§a" + var12);
                    return;
                default:
                    if (parameters.length < 2) {
                        this.EE();
                    } else {
                        String var4 = null;
                        if (parameters.length > 2) {
                            var4 = parameters[2];
                        }
                        this.uf(parameters[1], parameters[0], var4);
                    }
            }
        }
    }

    public EnemyCommand() {
        super("enemy", "[group/reset/del/list] | [add/remove] [name]");
    }

    static {
        // [deobfuscated] recovered string pool (21 entries)
      a = new Object[] { "del", "§fEnemies group does not exist", "enemy", "§fEnemies group has deleted", "reset", "list", "add", "remove", "§fEnemies list got reset", "§fEnemies list is empty", ", ", "§eEnemies §a", "§a", " §chas been marked as enemy", " §chas been removed from enemies", " §cstill marked as enemy", " §ahas been unmarked", "default", "Group:", "\n", "[group/reset/del/list] | [add/remove] [name]" };

    }

    private static Object ug(char var0) {
        return ((Object[]) a)[var0];
    }
}
