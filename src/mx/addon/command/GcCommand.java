/*
 * [去混淆] 原类: a.a.a.b.b.a.i
 * [去混淆] 新类: mx.addon.command.GcCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import mx.addon.manager.CommandManager;
import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.ChatFormatting;

public class GcCommand extends mx.addon.command.Command {

    private final DecimalFormat nD = new DecimalFormat("#,##0.0");

    static Object nE;

    private String mH(long bytes) {
        double var3 = bytes / 1.0737418E9F;
        if (var3 >= 1.0) {
            return this.nD.format(var3) + " GB";
        } else {
            double var5 = bytes / 1048576.0;
            if (var5 >= 1.0) {
                return this.nD.format(var5) + " MB";
            } else {
                double var7 = bytes / 1024.0;
                return this.nD.format(var7) + " KB";
            }
        }
    }

    @Override
    public String[] K(int count, List seperated) {
        return new String[0];
    }

    @Override
    public void J(String[] parameters) {
        Runtime var2 = Runtime.getRuntime();
        long var3 = var2.totalMemory() - var2.freeMemory();
        var2.gc();
        long var5 = var2.totalMemory() - var2.freeMemory();
        long var7 = var3 - var5;
        CommandManager.bm(ChatFormatting.WHITE + "Cleaned " + this.mH(var7));
    }

    public GcCommand() {
        super("gc", "");
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      nE = new Object[] { "gc", "", "#,##0.0" };

    }

    private static Object mI(char var0) {
        return ((Object[]) nE)[var0];
    }
}
