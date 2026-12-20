/*
 * [去混淆] 原类: a.a.a.a.b.i.f
 * [去混淆] 新类: mx.addon.world.WorldUtils06
 * [去混淆] 角色: WorldUtils helper
 */
package mx.addon.world;

import mx.addon.module.AirPlace;
import mx.addon.module.AutoCrystal;
import mx.addon.module.AutoWeb;
import mx.addon.module.AntiCheat;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ThrownExperienceBottle;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.LoomBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.BlockCollisions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WorldUtils06 implements mx.addon.render.MinecraftHolder {

    private static double VZ;

    public static List VY;

    private static double Wb;

    private static double Wa;

    public static Direction gz(BlockPos pos) {
        Direction var1 = Direction.UP;
        double var2 = Double.MAX_VALUE;
        for (Direction var7 : Direction.values()) {
            double var8;
            if (Jp(pos, var7) && !((var8 = Bh.player.getEyePosition().distanceToSqr(pos.relative(var7).getCenter())) > var2)) {
                var1 = var7;
                var2 = var8;
            }
        }
        return var1;
    }

    public static BlockPos Jx(Block block, float range) {
        for (BlockPos var3 : (java.lang.Iterable<BlockPos>) (Jw(range))) {
            if (Bh.level.getBlockState(var3).getBlock() == block) {
                return var3;
            }
        }
        return null;
    }

    public static List IU(AABB box) {
        ArrayList var1 = new ArrayList();
        for (Entity var3 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
            EndCrystal var4;
            if (var3 instanceof EndCrystal && (var4 = (EndCrystal) var3).getBoundingBox().intersects(box)) {
                var1.add(var4);
            }
        }
        return var1;
    }

    public static ArrayList Ju() {
        return ((Stream<net.minecraft.world.level.chunk.LevelChunk>) (Jv())).flatMap(chunk -> chunk.getBlockEntities().values().stream()).collect(Collectors.toCollection(ArrayList::new));
    }

    public static native void Jg(BlockPos pos, boolean rotate);

    public static boolean JA(BlockPos pos) {
        if (pos.getY() >= 320) {
            return false;
        } else if (AntiCheat.Vv.multiPlace.u() && VY.contains(pos)) {
            return false;
        } else {
            BlockState var1 = Bh.level.getBlockState(pos);
            return var1.getBlock() == Blocks.COBWEB && AutoWeb.eb && AutoCrystal.wb.hP.u() ? true : var1.canBeReplaced();
        }
    }

    private static boolean Js(AABB bb, AABB other) {
        return other.maxX - 1.0E-7 > bb.minX && other.minX + 1.0E-7 < bb.maxX && other.maxY - 1.0E-7 > bb.minY && other.minY + 1.0E-7 < bb.maxY && other.maxZ - 1.0E-7 > bb.minZ && other.minZ + 1.0E-7 < bb.maxZ;
    }

    static {
        NativeLoader.___(454, WorldUtils06.class);
        NativeRegistration.___454_90(WorldUtils06.class);
    }

    public static native double Jj(double x, double z);

    public static native void Jh(BlockPos pos, boolean rotate, InteractionHand hand, boolean packet);

    public static native Vec3 JB(BlockPos pos, Direction side);

    public static boolean IS(BlockPos pos, boolean ignoreCrystal) {
        return !JA(pos) ? false : !IV(pos, ignoreCrystal);
    }

    public static boolean IV(BlockPos pos, boolean ignoreCrystal) {
        return IW(new AABB(pos), ignoreCrystal);
    }

    public static boolean IQ(BlockPos pos, double getDistance) {
        if (Jm(pos, getDistance) == null) {
            return false;
        } else {
            return !JA(pos) ? false : !IV(pos, false);
        }
    }

    public static boolean IR(BlockPos pos, double getDistance, boolean ignoreCrystal) {
        if (Jm(pos, getDistance) == null) {
            return false;
        } else {
            return !JA(pos) ? false : !IV(pos, ignoreCrystal);
        }
    }

    public static native void Jc(BlockPos pos, Direction side, boolean rotate);

    public static native boolean IZ(BlockPos pos);

    public static Direction Jm(BlockPos pos, double reachDistance) {
        if (JG()) {
            Direction var3 = gz(pos);
            double var4 = Bh.player.getEyePosition().distanceToSqr(pos.getCenter().add(var3.getNormal().getX() * 0.5, var3.getNormal().getY() * 0.5, var3.getNormal().getZ() * 0.5));
            return Math.sqrt(var4) > reachDistance ? null : Direction.DOWN;
        } else {
            double var6 = Double.MAX_VALUE;
            Direction var8 = null;
            for (Direction var12 : Direction.values()) {
                double var13;
                if (JC(pos.relative(var12)) && !JA(pos.relative(var12)) && Jp(pos.relative(var12), var12.getOpposite()) && !(Math.sqrt(var13 = Bh.player.getEyePosition().distanceToSqr(pos.getCenter().add(var12.getNormal().getX() * 0.5, var12.getNormal().getY() * 0.5, var12.getNormal().getZ() * 0.5))) > reachDistance) && !(var13 > var6)) {
                    var8 = var12;
                    var6 = var13;
                }
            }
            return var8;
        }
    }

    public static boolean JC(BlockPos pos) {
        if (AntiCheat.Vv.multiPlace.u() && VY.contains(pos)) {
            return true;
        } else {
            BlockState var1 = Bh.level.getBlockState(pos);
            Block var2 = var1.getBlock();
            return var2 == Blocks.COBWEB && AutoWeb.eb ? AutoCrystal.wb.hQ.u() : Bh.player.isShiftKeyDown() || !JD(var2);
        }
    }

    public static boolean JG() {
        return AirPlace.Ko.bb() && AirPlace.Ko.module.u();
    }

    public static Direction Jk(BlockPos pos) {
        if (JG()) {
            return gz(pos);
        } else {
            double var1 = Double.MAX_VALUE;
            Direction var3 = null;
            for (Direction var7 : Direction.values()) {
                double var8;
                if (JC(pos.relative(var7)) && !JA(pos.relative(var7)) && Jp(pos.relative(var7), var7.getOpposite()) && !((var8 = Bh.player.getEyePosition().distanceToSqr(pos.getCenter().add(var7.getNormal().getX() * 0.5, var7.getNormal().getY() * 0.5, var7.getNormal().getZ() * 0.5))) > var1)) {
                    var3 = var7;
                    var1 = var8;
                }
            }
            return var3;
        }
    }

    public static native Set IP(Vec3 vec3d);

    public static boolean IX(BlockPos pos) {
        for (Entity var2 : (java.lang.Iterable<Entity>) (IU(new AABB(pos)))) {
            if (var2.isAlive() && var2 instanceof EndCrystal) {
                return true;
            }
        }
        return false;
    }

    public static native void FI(BlockPos pos, boolean rotate);

    public static boolean Jq(BlockPos pos, Direction direction, ClientLevel level, LocalPlayer player) {
        AABB var4 = Jr(pos, level);
        AABB var5 = new AABB(player.getX(), player.getY() + 0.4, player.getZ(), player.getX(), player.getY() + 1.62, player.getZ()).inflate(2.0E-4);
        if (Js(var5, var4)) {
            return true;
        } else {
            switch(WorldUtils03.b[direction.ordinal()]) {
                case 1:
                    if (!(var5.minZ > var4.minZ)) {
                        return true;
                    }
                    break;
                case 2:
                    if (!(var5.maxZ < var4.maxZ)) {
                        return true;
                    }
                    break;
                case 3:
                    if (!(var5.maxX < var4.maxX)) {
                        return true;
                    }
                    break;
                case 4:
                    if (!(var5.minX > var4.minX)) {
                        return true;
                    }
                    break;
                case 5:
                    if (!(var5.maxY < var4.maxY)) {
                        return true;
                    }
                    break;
                case 6:
                    if (!(var5.minY > var4.minY)) {
                        return true;
                    }
                    break;
                default:
                    throw new MatchException(null, null);
            }
            return false;
        }
    }

    public static ArrayList Jz(float range, Vec3 pos) {
        ArrayList var2 = new ArrayList();
        for (double var3 = pos.y() + range; var3 > pos.y() - range; var3--) {
            if (!(var3 < -64.0)) {
                for (double var5 = pos.x() - range; var5 < pos.x() + range; var5++) {
                    for (double var7 = pos.z() - range; var7 < pos.z() + range; var7++) {
                        WorldUtils02 var9 = new WorldUtils02(var5, var3, var7);
                        if (!(var9.getCenter().distanceTo(pos) > range)) {
                            var2.add(var9);
                        }
                    }
                }
            }
        }
        return var2;
    }

    public static BlockPos Jy(Class block, float range) {
        for (BlockPos var3 : (java.lang.Iterable<BlockPos>) (Jw(range))) {
            if (block.isInstance(Bh.level.getBlockState(var3).getBlock())) {
                return var3;
            }
        }
        return null;
    }

    public static boolean JE(AABB box) {
        return JF(Bh.player, box);
    }

    public static native void Jd(BlockPos pos, Direction side, boolean rotate, InteractionHand hand);

    public static Block py(BlockPos pos) {
        return Bh.level.getBlockState(pos).getBlock();
    }

    public static boolean IW(AABB box, boolean ignoreCrystal) {
        for (Entity var3 : (java.lang.Iterable<Entity>) (IT(box))) {
            if (var3.isAlive() && !(var3 instanceof ItemEntity) && !(var3 instanceof ExperienceOrb) && !(var3 instanceof ThrownExperienceBottle) && !(var3 instanceof Arrow) && (!ignoreCrystal || !(var3 instanceof EndCrystal) || !(Bh.player.getEyePosition().distanceTo(mx.addon.math.GeometryUtils.s(var3)) <= AntiCheat.Vv.VC.O()))) {
                return true;
            }
        }
        return false;
    }

    public static Stream Jv() {
        int var0 = Math.max(2, Bh.options.getEffectiveRenderDistance()) + 3;
        int var1 = var0 * 2 + 1;
        ChunkPos var2 = Bh.player.chunkPosition();
        ChunkPos var3 = new ChunkPos(var2.x - var0, var2.z - var0);
        ChunkPos var4 = new ChunkPos(var2.x + var0, var2.z + var0);
        return Stream.<ChunkPos>iterate(var3, pos -> {
            int var3x = pos.x;
            int var4x = pos.z;
            if (++var3x > var4.x) {
                var3x = var3.x;
                var4x++;
            }
            return new ChunkPos(var3x, var4x);
        }).limit((long) var1 * var1).filter(c -> Bh.level.hasChunk(c.x, c.z)).map(c -> Bh.level.getChunk(c.x, c.z)).filter(Objects::nonNull);
    }

    public static boolean Jp(BlockPos pos, Direction side) {
        switch(WorldUtils03.a[((mx.addon.module.enums.AntiCheatMode) AntiCheat.Vv.placement.al()).ordinal()]) {
            case 1:
                return true;
            case 2:
                return mx.addon.nativebridge.NativeBridge02.zu(pos, side);
            case 3:
                return Jq(pos, side, Bh.level, Bh.player);
            case 4:
                if (Bh.level.getBlockState(pos.relative(side)).isCollisionShapeFullBlock(Bh.level, pos.relative(side))) {
                    return false;
                }
                Vec3 var2 = Bh.player.getEyePosition();
                Vec3 var3 = pos.getCenter();
                ArrayList var4 = new ArrayList();
                var4.addAll(Jt(var2.x - var3.x, Direction.WEST, Direction.EAST, false));
                var4.addAll(Jt(var2.y - var3.y, Direction.DOWN, Direction.UP, true));
                var4.addAll(Jt(var2.z - var3.z, Direction.NORTH, Direction.SOUTH, false));
                return var4.contains(side);
            default:
                return true;
        }
    }

    public static Direction Jl(BlockPos pos, Direction facing) {
        Direction var2 = null;
        double var3 = 0.0;
        for (Direction var8 : Direction.values()) {
            if ((facing == null || !pos.relative(var8).equals(pos.relative(facing, -1))) && var8 != Direction.DOWN && Jk(pos) != null && (var2 == null || Bh.player.getEyePosition().distanceToSqr(pos.relative(var8).getCenter()) < var3)) {
                var2 = var8;
                var3 = Bh.player.getEyePosition().distanceToSqr(pos.relative(var8).getCenter());
            }
        }
        return var2;
    }

    @Nullable
    public static Direction Jn(BlockPos pos) {
        Direction var1 = null;
        if (Bh.player.blockPosition().above().equals(pos)) {
            return Direction.UP;
        } else {
            double var2 = Double.MAX_VALUE;
            for (Direction var7 : Direction.values()) {
                double var8;
                if (Jp(pos, var7) && !((var8 = Bh.player.getEyePosition().distanceToSqr(pos.relative(var7).getCenter())) > var2)) {
                    var1 = var7;
                    var2 = var8;
                }
            }
            return var1;
        }
    }

    public static ArrayList Jw(float range) {
        return Jz(range, Bh.player.getEyePosition());
    }

    public static native void Je(BlockPos pos, Direction side, boolean rotate, boolean packet);

    public static native void FJ(BlockPos pos, Direction side, boolean rotate, InteractionHand hand, boolean packet);

    public static boolean ja(BlockPos pos, boolean ignoreCrystal, boolean ignoreItem) {
        for (Entity var4 : (java.lang.Iterable<Entity>) (IT(new AABB(pos)))) {
            if (var4.isAlive() && (!ignoreItem || !(var4 instanceof ItemEntity)) && (!ignoreCrystal || !(var4 instanceof EndCrystal) || !(Bh.player.getEyePosition().distanceTo(mx.addon.math.GeometryUtils.s(var4)) <= AntiCheat.Vv.VC.O()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean IY(BlockPos pos, boolean ignoreCrystal) {
        return ja(pos, ignoreCrystal, false);
    }

    private static AABB Jr(BlockPos pos, Level level) {
        VoxelShape var2 = level.getBlockState(pos).getCollisionShape(level, pos).move(pos.getX(), pos.getY(), pos.getZ());
        AABB var3 = new AABB(pos);
        for (AABB var5 : var2.toAabbs()) {
            double var6 = Math.max(var5.minX, var3.minX);
            double var8 = Math.max(var5.minY, var3.minY);
            double var10 = Math.max(var5.minZ, var3.minZ);
            double var12 = Math.min(var5.maxX, var3.maxX);
            double var14 = Math.min(var5.maxY, var3.maxY);
            double var16 = Math.min(var5.maxZ, var3.maxZ);
            var3 = new AABB(var6, var8, var10, var12, var14, var16);
        }
        return var3;
    }

    public static boolean cj(BlockPos pos) {
        return IQ(pos, 1000.0);
    }

    public static native void Ja(BlockPos pos, boolean rotate);

    public static boolean JF(@Nullable Entity entity, AABB box) {
        BlockCollisions var2 = new BlockCollisions(Bh.level, entity, box, false, (pos, voxelShape) -> voxelShape);
        while (var2.hasNext()) {
            if (!((VoxelShape) var2.next()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList Jt(double diff, Direction negativeSide, Direction positiveSide, boolean vertical) {
        ArrayList var5 = new ArrayList();
        if (vertical) {
            if (diff < -0.5) {
                var5.add(negativeSide);
            }
            if (AntiCheat.Vv.upDirectionLimit.u()) {
                if (diff > 0.5) {
                    var5.add(positiveSide);
                }
            } else if (diff > -0.5) {
                var5.add(positiveSide);
            }
        } else {
            if (diff < -0.5) {
                var5.add(negativeSide);
            }
            if (diff > 0.5) {
                var5.add(positiveSide);
            }
        }
        return var5;
    }

    public static boolean JD(Block block) {
        return block instanceof CraftingTableBlock || block instanceof AnvilBlock || block instanceof LoomBlock || block instanceof CartographyTableBlock || block instanceof GrindstoneBlock || block instanceof StonecutterBlock || block instanceof ButtonBlock || block instanceof BasePressurePlateBlock || block instanceof BaseEntityBlock || block instanceof BedBlock || block instanceof FenceGateBlock || block instanceof DoorBlock || block instanceof NoteBlock || block instanceof TrapDoorBlock;
    }

    public static boolean Jo(BlockPos pos, Direction side, double reachDistance) {
        double var4 = Bh.player.getEyePosition().distanceToSqr(pos.getCenter().add(side.getNormal().getX() * 0.5, side.getNormal().getY() * 0.5, side.getNormal().getZ() * 0.5));
        return Math.sqrt(var4) > reachDistance ? false : Jp(pos, side);
    }

    public static native void Jb(BlockPos pos, boolean rotate, boolean packet);

    public static native void Jf(BlockPos pos, Direction side, boolean rotate, InteractionHand hand, mx.addon.module.enums.EventSide swingSide);

    public static List IT(AABB box) {
        ArrayList var1 = new ArrayList();
        for (Entity var3 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
            if (var3 != null && (!(var3 instanceof ArmorStand) || !AntiCheat.Vv.ignoreArmorStand.u()) && var3.getBoundingBox().intersects(box)) {
                var1.add(var3);
            }
        }
        return var1;
    }

    public static native double Ji(double x, double z, double x2, double z2);
}
