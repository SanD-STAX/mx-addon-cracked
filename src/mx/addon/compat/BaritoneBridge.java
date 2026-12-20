/*
 * [去混淆] 原类: a.a.a.a.b.h.f
 * [去混淆] 新类: mx.addon.compat.BaritoneBridge
 * [去混淆] 运行语义名: BaritoneBridge（compat；依据: Baritone facade checking enabled flag HI and delegating to Baritone module）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import mx.addon.module.Baritone;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;

public class BaritoneBridge implements mx.addon.render.MinecraftHolder {

    public static boolean HI;

    static Object HJ;

    public static void mA() {
        if (HI) {
            Baritone.mA();
        }
    }

    public static void mC(BlockPos pos) {
        if (HI) {
            if (mx.addon.world.WorldUtils06.py(pos) != Blocks.AIR) {
                pos = pos.above();
            }
            Baritone.mC(pos);
        }
    }

    public static void mE() {
        if (HI) {
            Baritone.mE();
        }
    }

    public static boolean mB() {
        return HI ? Baritone.mB() : false;
    }

    public static void mD(Block block) {
        if (HI) {
            Baritone.mD(block);
        }
    }

    public static boolean mF() {
        return HI ? Baritone.mF() : false;
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      HJ = new Object[] { "baritone.api" };

        for (Package var3 : Package.getPackages()) {
            if (var3.getName().contains("baritone.api")) {
                HI = true;
                break;
            }
        }
    }

    public static boolean yH() {
        return HI;
    }

    private static Object yI(char var0) {
        return ((Object[]) HJ)[var0];
    }
}
