/*
 * [去混淆] 原类: a.a.a.b.c.g
 * [去混淆] 新类: mx.addon.gui.TargetSelector
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui;

import mx.addon.module.AutoCrystal;
import mx.addon.module.Aura;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class TargetSelector {

    private static Entity b;

    private static long c;

    public static final long a = 400L;

    public static void b() {
        b = null;
        c = 0L;
    }

    private static Player c() {
        mx.addon.module.TargetESP var0 = mx.addon.module.TargetESP.ld;
        if (var0 != null && var0.bb() && var0.lB() instanceof Player var2 && d(var2)) {
            return var2;
        } else {
            AutoCrystal var4 = AutoCrystal.wb;
            if (var4 != null && var4.bb() && !var4.iV.e(500.0) && var4.xD instanceof Player var3 && d(var3)) {
                return var3;
            } else {
                return Aura.Lm instanceof Player var7 && d(var7) ? var7 : null;
            }
        }
    }

    public static Player a(boolean allowSelfWhenGui) {
        Player var1 = c();
        if (var1 != null) {
            b = var1;
            c = System.currentTimeMillis();
            return var1;
        } else if (b instanceof Player var3 && d(var3) && System.currentTimeMillis() - c <= 400L) {
            return var3;
        } else {
            b = null;
            return allowSelfWhenGui ? mx.addon.render.MinecraftHolder.Bh.player : null;
        }
    }

    private static boolean d(Player player) {
        if (player == null || player.isDeadOrDying()) {
            return false;
        } else {
            return player == mx.addon.render.MinecraftHolder.Bh.player ? true : mx.addon.render.MinecraftHolder.Bh.level != null && mx.addon.render.MinecraftHolder.Bh.level.getPlayerByUUID(player.getUUID()) != null;
        }
    }

    private TargetSelector() {
    }
}
