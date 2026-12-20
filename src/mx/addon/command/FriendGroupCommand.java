/*
 * [去混淆] 原类: a.a.a.b.b.a.u
 * [去混淆] 新类: mx.addon.command.FriendGroupCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.manager.FriendManager;
import mx.addon.MxAddon;
import java.io.File;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

public class FriendGroupCommand extends mx.addon.command.Command {

    static Object a;

    private void uf(String method, String group, String parameter) {
        mx.addon.compat.FriendGroupEntry var4 = MxAddon.p.ax(group);
        if (var4 == null) {
            var4 = new mx.addon.compat.FriendGroupEntry(group);
            MxAddon.p.B.add(var4);
            mx.addon.module.FriendClient.yq.rY();
        }
        switch(method) {
            case "reset":
                var4.j();
                this.EF("§fFriends list got reset");
                return;
            case "list":
                if (var4.d().isEmpty()) {
                    this.EF("§fFriends list is empty");
                    return;
                } else {
                    StringBuilder var7 = new StringBuilder();
                    int var8 = 0;
                    boolean var9 = true;
                    boolean var10 = true;
                    for (mx.addon.compat.NamedBooleanFlag var12 : (java.lang.Iterable<mx.addon.compat.NamedBooleanFlag>) (var4.d())) {
                        if (!var9) {
                            var7.append(", ");
                        }
                        var7.append(var12.a());
                        var9 = false;
                        if (++var8 > 3) {
                            this.EF((var10 ? "§eFriends §a" : "§a") + var7);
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
                    var4.g(parameter);
                    this.EF("§f" + parameter + (MxAddon.p.at(parameter) ? " §ahas been friended" : " §chas been unfriended"));
                    return;
                }
                this.EE();
                return;
            case "remove":
                if (parameter != null) {
                    var4.f(parameter);
                    this.EF("§f" + parameter + (MxAddon.p.at(parameter) ? " §ahas been friended" : " §chas been unfriended"));
                    return;
                }
                this.EE();
                return;
            case "del":
                MxAddon.p.Q(group);
                new File(FriendManager.c("friend"), group + ".txt").delete();
                this.EF("§fFriends group has deleted");
                return;
            default:
                this.EE();
        }
    }

    @Override
    public String[] K(int count, List seperated) {
        if (count == 1) {
            return new String[] { "add", "remove", "list" };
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
                    String var14 = null;
                    if (parameters.length == 2) {
                        var14 = parameters[1];
                    }
                    this.uf(parameters[0], "default", var14);
                    return;
                case "list":
                    if (MxAddon.p.B.isEmpty()) {
                        this.EF("§fFriends list is empty");
                        return;
                    }
                    StringBuilder var13 = new StringBuilder();
                    int var5 = 0;
                    boolean var6 = false;
                    for (mx.addon.compat.FriendGroupEntry var8 : (java.lang.Iterable<mx.addon.compat.FriendGroupEntry>) (MxAddon.p.B)) {
                        boolean var9 = true;
                        boolean var10 = true;
                        var13.append("Group:").append(var8.e()).append("\n");
                        for (mx.addon.compat.NamedBooleanFlag var12 : (java.lang.Iterable<mx.addon.compat.NamedBooleanFlag>) (var8.d())) {
                            if (!var9) {
                                var13.append(", ");
                            }
                            var13.append(var12.a());
                            var9 = false;
                            if (++var5 > 3) {
                                this.EF((var10 ? "§eFriends §a" : "§a") + var13);
                                var13 = new StringBuilder();
                                var10 = false;
                                var6 = true;
                                var9 = true;
                                var5 = 0;
                            }
                        }
                        var13.append("\n");
                    }
                    if (var6) {
                        this.EF("§a" + var13);
                    }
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

    public FriendGroupCommand() {
        super("friend", "[group/reset/list] | [add/remove] [name]");
    }

    static {
        // [deobfuscated] recovered string pool (18 entries)
      a = new Object[] { "reset", "list", "add", "remove", "del", "§fFriends list got reset", "§fFriends list is empty", ", ", "§eFriends §a", "§a", " §ahas been friended", " §chas been unfriended", "friend", "§fFriends group has deleted", "default", "Group:", "\n", "[group/reset/list] | [add/remove] [name]" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
