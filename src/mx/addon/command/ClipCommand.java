/*
 * [去混淆] 原类: a.a.a.b.b.a.y
 * [去混淆] 新类: mx.addon.command.ClipCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.text.DecimalFormat;
import java.util.List;
public class ClipCommand extends mx.addon.command.Command {

    static Object a;

    private boolean gP(String str) {
        return !str.matches("-?\\d+(\\.\\d+)?");
    }

    @Override
    public String[] K(int count, List seperated) {
        return new String[] { "0 " };
    }

    @Override
    public void J(String[] parameters) {
        if (parameters.length != 3) {
            this.EE();
        } else if (this.gP(parameters[0])) {
            this.EE();
        } else {
            double var2 = Bh.player.getX() + Double.parseDouble(parameters[0]);
            if (this.gP(parameters[1])) {
                this.EE();
            } else {
                double var4 = Bh.player.getY() + Double.parseDouble(parameters[1]);
                if (this.gP(parameters[2])) {
                    this.EE();
                } else {
                    double var6 = Bh.player.getZ() + Double.parseDouble(parameters[2]);
                    Bh.player.setPos(var2, var4, var6);
                    DecimalFormat var8 = new DecimalFormat("0.0");
                    this.EF("§fTeleported to §e" + var8.format(var2) + ", " + var8.format(var4) + ", " + var8.format(var6));
                }
            }
        }
    }

    public ClipCommand() {
        super("clip", "[x] [y] [z]");
    }

    static {
        // [deobfuscated] recovered string pool (5 entries)
      a = new Object[] { "-?\\d+(\\.\\d+)?", "0 ", "0.0", "clip", "[x] [y] [z]" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
