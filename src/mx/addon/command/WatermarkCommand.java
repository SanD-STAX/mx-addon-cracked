/*
 * [去混淆] 原类: a.a.a.b.b.a.t
 * [去混淆] 新类: mx.addon.command.WatermarkCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.util.Arrays;
import java.util.List;
public class WatermarkCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 0) {
            this.EE();
        } else {
            StringBuilder var2 = new StringBuilder();
            boolean var3 = true;
            for (String var5 : Arrays.stream(parameters).toList()) {
                if (var3) {
                    var2.append(var5);
                    var3 = false;
                } else {
                    var2.append(" ").append(var5);
                }
            }
            mx.addon.module.HUD.rV.sm.ad(var2.toString());
        }
    }

    public WatermarkCommand() {
        super("watermark", "[text]");
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      a = new Object[] { " ", "watermark", "[text]" };

    }

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
