/*
 * [去混淆] 原类: a.a.a.c.a.G
 * [去混淆] 新类: mx.addon.manager.CommandManager
 * [去混淆] 角色: CommandManager - 命令注册、前缀与 help 分发
 */
package mx.addon.manager;

import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import java.util.HashMap;
import net.minecraft.network.chat.Component;

public class CommandManager implements mx.addon.render.MinecraftHolder {

    private final HashMap Uj = new HashMap();

    static Object Uk;

    public void HV(String[] commandIn) {
        mx.addon.command.Command var2 = (mx.addon.command.Command) this.Uj.get(commandIn[0].substring(MxAddon.a().length()).toLowerCase());
        if (var2 == null) {
            bm("§4Invalid Command!");
        } else {
            String[] var3 = new String[commandIn.length - 1];
            System.arraycopy(commandIn, 1, var3, 0, commandIn.length - 1);
            if (var3.length == 1 && var3[0].equals("help")) {
                var2.EE();
                return;
            }
            var2.J(var3);
        }
    }

    static {
        // [deobfuscated] recovered string pool (2 entries)
      Uk = new Object[] { "§4Invalid Command!", "help" };

    }

    public static void HQ(String message, int id) {
        if (ClientSetting.Xp.redirect.u()) {
            MxAddon.e.b(new mx.addon.event.ClientChatMessageEvent(message, id));
            if (ClientSetting.Xp.cancelChat.u()) {
                return;
            }
        }
        Bh.execute(() -> {
            if (!mx.addon.module.Module.bG()) {
                ((mx.addon.bridge.MixinBridge03) Bh.gui.getChat()).mxClient$addMessageOutSync(Component.nullToEmpty("§f" + message), id);
            }
        });
    }

    private static void EF(String message) {
        Bh.execute(() -> {
            if (!mx.addon.module.Module.bG()) {
                ((mx.addon.bridge.MixinBridge03) Bh.gui.getChat()).mxClient$addMessage(Component.nullToEmpty(message));
            }
        });
    }

    private static void HR(String message, int id) {
        Bh.execute(() -> {
            if (!mx.addon.module.Module.bG()) {
                ((mx.addon.bridge.MixinBridge03) Bh.gui.getChat()).mxClient$addMessage(Component.nullToEmpty(message), id);
            }
        });
    }

    public mx.addon.command.Command HT(String string) {
        return (mx.addon.command.Command) this.Uj.get(string);
    }

    public CommandManager() {
        this.pc();
    }

    public void pc() {
        this.HS(new mx.addon.command.AimCommand());
        this.HS(new mx.addon.command.BindCommand());
        this.HS(new mx.addon.command.BindsCommand());
        this.HS(new mx.addon.command.CleanerCommand());
        this.HS(new mx.addon.command.ClipCommand());
        this.HS(new mx.addon.command.FakePlayerCommand());
        this.HS(new mx.addon.command.FriendGroupCommand());
        this.HS(new mx.addon.command.FriendCommand());
        this.HS(new mx.addon.command.EnemyCommand());
        this.HS(new mx.addon.command.GamemodeCommand());
        this.HS(new mx.addon.command.KitCommand());
        this.HS(new mx.addon.command.LoadCommand());
        this.HS(new mx.addon.command.ChatCommand());
        this.HS(new mx.addon.command.PrefixCommand());
        this.HS(new mx.addon.command.SelfKickCommand());
        this.HS(new mx.addon.command.ReloadCommand());
        this.HS(new mx.addon.command.SaveCommand());
        this.HS(new mx.addon.command.TeleportCommand());
        this.HS(new mx.addon.command.ModuleCommand());
        this.HS(new mx.addon.command.ToggleCommand());
        this.HS(new mx.addon.command.TradeCommand());
        this.HS(new mx.addon.command.WatermarkCommand());
        this.HS(new mx.addon.command.TitleCommand());
        this.HS(new mx.addon.command.IrcCommand());
        this.HS(new mx.addon.command.PeekCommand());
        this.HS(new mx.addon.command.GcCommand());
    }

    private void HS(mx.addon.command.Command command) {
        this.Uj.put(command.gR(), command);
    }

    public static void HP(String message, int id) {
        if (ClientSetting.Xp.redirect.u()) {
            MxAddon.e.b(new mx.addon.event.ClientChatMessageEvent(message, id));
            if (ClientSetting.Xp.cancelChat.u()) {
                return;
            }
        }
        switch((mx.addon.module.ClientSettingStyle) ClientSetting.Xp.style.al()) {
            case gq:
                HR(message, id);
                break;
            case gr:
                HR("§f[§b" + ClientSetting.Xp.notification.ab() + "§f] " + message, id);
                break;
            default:
                HR(ClientSetting.Xp.notification.ab() + "§f " + message, id);
        }
    }

    public static void bm(String message) {
        if (ClientSetting.Xp.redirect.u()) {
            MxAddon.e.b(new mx.addon.event.ClientChatMessageEvent(message));
            if (ClientSetting.Xp.cancelChat.u()) {
                return;
            }
        }
        switch((mx.addon.module.ClientSettingStyle) ClientSetting.Xp.style.al()) {
            case gq:
                EF(message);
                break;
            case gr:
                EF("§f[§b" + ClientSetting.Xp.notification.ab() + "§f] " + message);
                break;
            default:
                EF(ClientSetting.Xp.notification.ab() + "§f " + message);
        }
    }

    public HashMap HU() {
        return this.Uj;
    }

    private static Object HZ(char var0) {
        return ((Object[]) Uk)[var0];
    }
}
