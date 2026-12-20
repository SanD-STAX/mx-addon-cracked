/*
 * [去混淆] 原类: a.a.a.a.b.a.a
 * [去混淆] 新类: mx.addon.math.GeometryUtils
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.math;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class GeometryUtils implements mx.addon.render.MinecraftHolder {

    static {
        NativeLoader.___(3, GeometryUtils.class);
        NativeRegistration.___3_00(GeometryUtils.class);
    }

    public static Vec3 q(Vec3 eyePos, AABB boundingBox) {
        return p(eyePos, boundingBox.minX, boundingBox.minY, boundingBox.minZ, boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ);
    }

    public static Direction j(float yaw, float pitch) {
        float var2 = pitch * (float) (Math.PI / 180.0);
        float var3 = -yaw * (float) (Math.PI / 180.0);
        float var4 = Mth.sin(var2);
        float var5 = Mth.cos(var2);
        float var6 = Mth.sin(var3);
        float var7 = Mth.cos(var3);
        boolean var8 = var6 > 0.0F;
        boolean var9 = var4 < 0.0F;
        boolean var10 = var7 > 0.0F;
        float var11 = var8 ? var6 : -var6;
        float var12 = var9 ? -var4 : var4;
        float var13 = var10 ? var7 : -var7;
        float var14 = var11 * var5;
        float var15 = var13 * var5;
        Direction var16 = var8 ? Direction.EAST : Direction.WEST;
        Direction var17 = var9 ? Direction.UP : Direction.DOWN;
        Direction var18 = var10 ? Direction.SOUTH : Direction.NORTH;
        if (var11 > var13) {
            return var12 > var14 ? var17 : var16;
        } else {
            return var12 > var15 ? var17 : var18;
        }
    }

    public static Vec3 m(Entity entity, float tickDelta) {
        return new Vec3(entity.xo + (entity.getX() - entity.xo) * tickDelta, entity.yo + (entity.getY() - entity.yo) * tickDelta, entity.zo + (entity.getZ() - entity.zo) * tickDelta);
    }

    public static double d(double input) {
        return input * input;
    }

    public static double c(double value, int places) {
        BigDecimal var3 = new BigDecimal(value);
        var3 = var3.setScale(places, RoundingMode.HALF_UP);
        return var3.doubleValue();
    }

    public static Vec3 s(Entity entity) {
        return q(Bh.player.getEyePosition(), entity.getBoundingBox());
    }

    public static Direction k(BlockPos pos, LivingEntity entity) {
        if (Math.abs(entity.getX() - (pos.getX() + 0.5)) < 2.0 && Math.abs(entity.getZ() - (pos.getZ() + 0.5)) < 2.0) {
            double var2 = entity.getY() + entity.getEyeHeight(entity.getPose());
            if (var2 - pos.getY() > 2.0) {
                return Direction.UP;
            }
            if (pos.getY() - var2 > 0.0) {
                return Direction.DOWN;
            }
        }
        return entity.getDirection().getOpposite();
    }

    public static Vec3 p(Vec3 pos, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double var13 = Math.max(minX, Math.min(pos.x, maxX));
        double var15 = Math.max(minY, Math.min(pos.y, maxY));
        double var17 = Math.max(minZ, Math.min(pos.z, maxZ));
        return new Vec3(var13, var15, var17);
    }

    public static double b(double value, double min, double max) {
        return value < min ? min : Math.min(value, max);
    }

    public static float e(float min, float max) {
        return (float) (Math.random() * (max - min) + min);
    }

    public static Vec3 r(Vec3 eyePos, BlockPos pos, Direction side) {
        double var3 = eyePos.x;
        double var5 = eyePos.y;
        double var7 = eyePos.z;
        double var9 = pos.getX();
        double var11 = pos.getX() + 1;
        double var13 = pos.getY();
        double var15 = pos.getY() + 1;
        double var17 = pos.getZ();
        double var19 = pos.getZ() + 1;
        double var21;
        double var23;
        double var25;
        switch(DirectionSwitchMap.a[side.ordinal()]) {
            case 1:
                var21 = b(var3, var9, var11);
                var23 = b(var7, var17, var19);
                var25 = var13;
                break;
            case 2:
                var21 = b(var3, var9, var11);
                var23 = b(var7, var17, var19);
                var25 = var15;
                break;
            case 3:
                var21 = b(var3, var9, var11);
                var25 = b(var5, var13, var15);
                var23 = var17;
                break;
            case 4:
                var21 = b(var3, var9, var11);
                var25 = b(var5, var13, var15);
                var23 = var19;
                break;
            case 5:
                var25 = b(var5, var13, var15);
                var23 = b(var7, var17, var19);
                var21 = var9;
                break;
            case 6:
                var25 = b(var5, var13, var15);
                var23 = b(var7, var17, var19);
                var21 = var11;
                break;
            default:
                return eyePos;
        }
        return new Vec3(var21, var25, var23);
    }

    public static Vec3 o(Vec3 eye, Vec3 bottom, double range, double boxSize, double step) {
        Vec3 var8 = null;
        double var9 = boxSize / 2.0;
        double var11 = Double.MAX_VALUE;
        boolean var13 = bottom.x < eye.x;
        boolean var14 = bottom.z < eye.z;
        double var15 = range * range;
        double var17 = 0.0;
        while (var17 <= boxSize) {
            for (double var19 = 0.0; var19 <= var9; var19 += step) {
                for (double var21 = 0.0; var21 <= var9; var21 += step) {
                    double var23 = bottom.y + var17;
                    if (var17 != 0.0 && var23 > eye.y) {
                        return var8;
                    }
                    double var25 = bottom.x + (var13 ? var19 : -var19);
                    double var27 = bottom.z + (var14 ? var21 : -var21);
                    double var29 = var25 - eye.x;
                    double var31 = var23 - eye.y;
                    double var33 = var27 - eye.z;
                    double var35 = var29 * var29 + var31 * var31 + var33 * var33;
                    double var37 = var19 + var17 + var21;
                    if (var35 <= var15 && var37 < var11) {
                        var11 = var37;
                        var8 = new Vec3(var25, var23, var27);
                    }
                }
            }
            var17 += step;
        }
        return var8;
    }

    public static float i(float previous, float current, float delta) {
        return previous + (current - previous) * delta;
    }

    public static double f(double min, double max) {
        return (float) (Math.random() * (max - min) + min);
    }

    public static double h(double previous, double current, double delta) {
        return previous + (current - previous) * delta;
    }

    public static float g(float angle) {
        return (float) (angle * Math.PI / 180.0);
    }

    public static float a(float num, float min, float max) {
        return num < min ? min : Math.min(num, max);
    }

    public static double n(double x1, double y1, double z1, double x2, double y2, double z2) {
        double var12 = x2 - x1;
        double var14 = y2 - y1;
        double var16 = z2 - z1;
        return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
    }

    public static Vec3 l(Entity entity) {
        return m(entity, Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }
}
