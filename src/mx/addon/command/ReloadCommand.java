/*
 * [去混淆] 原类: a.a.a.b.b.a.h
 * [去混淆] 新类: mx.addon.command.ReloadCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.util.List;
public class ReloadCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        this.EF("§fReloading..");
        MxAddon.l = new mx.addon.manager.ConfigManager();
        MxAddon.l.U();
        MxAddon.i.J();
        MxAddon.h.J();
        MxAddon.p.J();
    }

    public ReloadCommand() {
        super("reload", "");
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      a = new Object[] { "§fReloading..", "reload", "" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
