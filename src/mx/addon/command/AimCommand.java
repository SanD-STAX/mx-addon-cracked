/*
 * [去混淆] 原类: a.a.a.b.b.a.s
 * [去混淆] 新类: mx.addon.command.AimCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public class AimCommand extends mx.addon.command.Command {

    static Object a;

    private boolean gP(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");
    }

    @Override
    public String[] K(int count, List seperated) {
        return new String[] { "~ " };
    }

    @Override
    public void J(String[] parameters) {
        if (parameters.length != 3) {
            this.EE();
        } else {
            double var2;
            if (this.gP(parameters[0])) {
                var2 = Double.parseDouble(parameters[0]);
            } else {
                if (!parameters[0].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[0].replace("~", ""))) {
                    var2 = Bh.player.getX() + Double.parseDouble(parameters[0].replace("~", ""));
                } else {
                    if (!parameters[0].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var2 = Bh.player.getX();
                }
            }
            double var4;
            if (this.gP(parameters[1])) {
                var4 = Double.parseDouble(parameters[1]);
            } else {
                if (!parameters[1].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[1].replace("~", ""))) {
                    var4 = Bh.player.getY() + Double.parseDouble(parameters[1].replace("~", ""));
                } else {
                    if (!parameters[1].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var4 = Bh.player.getY();
                }
            }
            double var6;
            if (this.gP(parameters[2])) {
                var6 = Double.parseDouble(parameters[2]);
            } else {
                if (!parameters[2].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[2].replace("~", ""))) {
                    var6 = Bh.player.getZ() + Double.parseDouble(parameters[2].replace("~", ""));
                } else {
                    if (!parameters[2].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var6 = Bh.player.getZ();
                }
            }
            float[] var8 = mx.addon.manager.RotationMathManager.CF(new Vec3(var2, var4, var6));
            Bh.player.setYRot(var8[0]);
            Bh.player.setXRot(var8[1]);
            DecimalFormat var9 = new DecimalFormat("0.0");
            this.EF("§fAim to §eX:" + var9.format(var2) + " Y:" + var9.format(var4) + " Z:" + var9.format(var6));
        }
    }

    public AimCommand() {
        super("aim", "[x] [y] [z]");
    }

    static {
        // [deobfuscated] recovered string pool (7 entries)
      a = new Object[] { "-?\\d+(\\.\\d+)?", "~ ", "~", "", "0.0", "aim", "[x] [y] [z]" };

    }

    private static Object a(char var0) {
        return ((Object[]) a)[var0];
    }
}
