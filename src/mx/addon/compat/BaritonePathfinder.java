/*
 * [去混淆] 原类: a.a.a.a.b.h.a
 * [去混淆] 新类: mx.addon.compat.BaritonePathfinder
 * [去混淆] 运行语义名: BaritonePathfinder（compat；依据: builds ArrayList paths from entities/Vec3/PathVec3 using Baritone path helpers）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import java.util.ArrayList;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.WallSignBlock;

public class BaritonePathfinder implements mx.addon.render.MinecraftHolder {

    public static final double nW = 9.0;

    public static ArrayList mK(LivingEntity fromEntity, LivingEntity toEntity) {
        return mM(new PathVec3(fromEntity.getX(), fromEntity.getY(), fromEntity.getZ()), new PathVec3(toEntity.getX(), toEntity.getY(), toEntity.getZ()));
    }

    public static ArrayList mL(Vec3 vec3d) {
        return mM(new PathVec3(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ()), new PathVec3(vec3d.x, vec3d.y, vec3d.z));
    }

    private static boolean mJ(BlockPos pos) {
        Block var1 = Bh.level.getBlockState(new BlockPos(pos.getX(), pos.getY(), pos.getZ())).getBlock();
        return var1 == Blocks.AIR || var1 instanceof BushBlock || var1 == Blocks.VINE || var1 == Blocks.LADDER || var1 == Blocks.WATER || var1 == Blocks.WATER_CAULDRON || var1 instanceof WallSignBlock;
    }

    public static ArrayList mM(PathVec3 topFrom, PathVec3 to) {
        if (!mJ(new mx.addon.world.WorldUtils02(topFrom.y()))) {
            topFrom = topFrom.u(0.0, 1.0, 0.0);
        }
        AStarPathFinder var2 = new AStarPathFinder(topFrom, to);
        var2.uq();
        int var3 = 0;
        PathVec3 var4 = null;
        PathVec3 var5 = null;
        ArrayList var6 = new ArrayList();
        ArrayList var7 = var2.up();
        for (PathVec3 var9 : (java.lang.Iterable<PathVec3>) (var7)) {
            if (var3 != 0 && var3 != var7.size() - 1) {
                boolean var10 = true;
                if (var9.w(var5) > 9.0) {
                    var10 = false;
                } else {
                    double var11 = Math.min(var5.z(), var9.z());
                    double var13 = Math.min(var5.A(), var9.A());
                    double var15 = Math.min(var5.B(), var9.B());
                    double var17 = Math.max(var5.z(), var9.z());
                    double var19 = Math.max(var5.A(), var9.A());
                    double var21 = Math.max(var5.B(), var9.B());
                    label65: for (int var23 = (int) var11; var23 <= var17; var23++) {
                        for (int var24 = (int) var13; var24 <= var19; var24++) {
                            for (int var25 = (int) var15; var25 <= var21; var25++) {
                                if (!AStarPathFinder.um(var23, var24, var25, false)) {
                                    var10 = false;
                                    break label65;
                                }
                            }
                        }
                    }
                }
                if (!var10) {
                    if (!var6.contains(var4.u(0.5, 0.0, 0.5))) {
                        var6.add(var4.u(0.5, 0.0, 0.5));
                    }
                    var5 = var4;
                }
            } else {
                if (var4 != null && !var6.contains(var4.u(0.5, 0.0, 0.5))) {
                    var6.add(var4.u(0.5, 0.0, 0.5));
                }
                if (!var6.contains(var9.u(0.5, 0.0, 0.5))) {
                    var6.add(var9.u(0.5, 0.0, 0.5));
                }
                var5 = var9;
            }
            var4 = var9;
            var3++;
        }
        return var6;
    }
}
