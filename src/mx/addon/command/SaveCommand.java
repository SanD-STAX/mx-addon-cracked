/*
 * [去混淆] 原类: a.a.a.b.b.a.f
 * [去混淆] 新类: mx.addon.command.SaveCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.MxAddon;
import java.io.File;
import java.util.List;
public class SaveCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 1) {
            this.EF("§fSaving config named " + parameters[0]);
            File var2 = new File(Bh.gameDirectory.getPath() + File.separator + "mx-top" + File.separator + "cfg");
            if (!var2.exists()) {
                var2.mkdirs();
            }
            mx.addon.manager.ConfigManager.t = mx.addon.config.MxPaths.a("cfg" + File.separator + parameters[0] + ".cfg");
            MxAddon.b();
            mx.addon.manager.ConfigManager.t = mx.addon.config.MxPaths.a("options.txt");
        } else {
            this.EF("§fSaving..");
        }
        MxAddon.b();
    }

    public SaveCommand() {
        super("save", "");
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      a = new Object[] { "options.txt", "§fSaving..", "save", "" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
