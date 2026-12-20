/*
 * [去混淆] 原类: a.a.a.b.b.a.m
 * [去混淆] 新类: mx.addon.command.LoadCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.module.Fonts;
import mx.addon.MxAddon;
import java.io.File;
import java.util.List;
public class LoadCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            this.EF("§fLoading..");
            mx.addon.manager.ConfigManager.t = mx.addon.config.MxPaths.a("cfg" + File.separator + parameters[0] + ".cfg");
            MxAddon.l = new mx.addon.manager.ConfigManager();
            MxAddon.l.U();
            mx.addon.manager.ConfigManager.t = mx.addon.config.MxPaths.a("options.txt");
            MxAddon.b();
            Fonts.RN.GC();
        }
    }

    public LoadCommand() {
        super("load", "[config]");
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      a = new Object[] { "§fLoading..", "options.txt", "load", "[config]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
