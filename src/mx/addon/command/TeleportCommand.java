/*
 * [去混淆] 原类: a.a.a.b.b.a.d
 * [去混淆] 新类: mx.addon.command.TeleportCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class TeleportCommand extends mx.addon.command.Command {

    static Object a;

    static {
        // [deobfuscated] recovered string pool (7 entries)
      a = new Object[] { "-?\\d+(\\.\\d+)?", "~ ", "tp", "[x] [y] [z]", "~", "", "0.0" };

    }

    private boolean gP(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");
    }

    @Override
    public String[] K(int count, List seperated) {
        return new String[] { "~ " };
    }

    public TeleportCommand() {
        super("tp", "[x] [y] [z]");
    }

    @Override
    public void J(String[] parameters) {
        if (parameters.length == 1) {
            Player var2 = Bh.level.players().stream().filter(p -> p.getName().getString().equals(parameters[0])).findFirst().orElse(null);
            if (var2 != null) {
                this.an(var2.getX(), var2.getY(), var2.getZ());
                return;
            }
        }
        if (parameters.length != 3) {
            this.EE();
        } else {
            double var3;
            if (this.gP(parameters[0])) {
                var3 = Double.parseDouble(parameters[0]);
            } else {
                if (!parameters[0].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[0].replace("~", ""))) {
                    var3 = Bh.player.getX() + Double.parseDouble(parameters[0].replace("~", ""));
                } else {
                    if (!parameters[0].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var3 = Bh.player.getX();
                }
            }
            double var5;
            if (this.gP(parameters[1])) {
                var5 = Double.parseDouble(parameters[1]);
            } else {
                if (!parameters[1].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[1].replace("~", ""))) {
                    var5 = Bh.player.getY() + Double.parseDouble(parameters[1].replace("~", ""));
                } else {
                    if (!parameters[1].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var5 = Bh.player.getY();
                }
            }
            double var7;
            if (this.gP(parameters[2])) {
                var7 = Double.parseDouble(parameters[2]);
            } else {
                if (!parameters[2].startsWith("~")) {
                    this.EE();
                    return;
                }
                if (this.gP(parameters[2].replace("~", ""))) {
                    var7 = Bh.player.getZ() + Double.parseDouble(parameters[2].replace("~", ""));
                } else {
                    if (!parameters[2].replace("~", "").isEmpty()) {
                        this.EE();
                        return;
                    }
                    var7 = Bh.player.getZ();
                }
            }
            this.an(var3, var5, var7);
        }
    }

    private void an(double x, double y, double z) {
        mx.addon.compat.BaritoneGoalController.se(new Vec3(x, y, z));
        Bh.player.setPos(x, y, z);
        if (Bh.player.isPassenger()) {
            Bh.player.getVehicle().setPos(x, y, z);
        }
        DecimalFormat var7 = new DecimalFormat("0.0");
        this.EF("§fTeleported to §e" + var7.format(x) + ", " + var7.format(y) + ", " + var7.format(z));
    }

    private static Object gR(char var0) {
        return ((Object[]) a)[var0];
    }
}
