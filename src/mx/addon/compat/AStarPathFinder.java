/*
 * [去混淆] 原类: a.a.a.a.b.h.d
 * [去混淆] 新类: mx.addon.compat.AStarPathFinder
 * [去混淆] 运行语义名: AStarPathFinder（compat；依据: A* open/closed path lists, PathNode/PathVec3 expansion and cost update methods）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import java.util.ArrayList;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;

public class AStarPathFinder implements mx.addon.render.MinecraftHolder {

    private ArrayList cS;

    private final PathVec3 AN;

    private final ArrayList AO = new ArrayList();

    private final PathVec3 AM;

    private final ArrayList AP = new ArrayList();

    private static final PathVec3[] AL = new PathVec3[] { new PathVec3(1.0, 0.0, 0.0), new PathVec3(-1.0, 0.0, 0.0), new PathVec3(0.0, 0.0, 1.0), new PathVec3(0.0, 0.0, -1.0) };

    public ArrayList up() {
        return this.cS;
    }

    public PathNode us(PathVec3 loc) {
        for (PathNode var3 : (java.lang.Iterable<PathNode>) (this.AO)) {
            if (var3.a().z() == loc.z() && var3.a().A() == loc.A() && var3.a().B() == loc.B()) {
                return var3;
            }
        }
        for (PathNode var5 : (java.lang.Iterable<PathNode>) (this.AP)) {
            if (var5.a().z() == loc.z() && var5.a().A() == loc.A() && var5.a().B() == loc.B()) {
                return var5;
            }
        }
        return null;
    }

    public void ur(int loops, int depth) {
        this.cS.clear();
        this.AP.clear();
        ArrayList var3 = new ArrayList();
        var3.add(this.AM);
        this.AP.add(new PathNode(this.AM, null, var3, this.AM.w(this.AN), 0.0, 0.0));
        label52: for (int var4 = 0; var4 < loops; var4++) {
            this.AP.sort(new PathNodeComparator());
            int var5 = 0;
            if (this.AP.isEmpty()) {
                break;
            }
            for (PathNode var7 : (java.lang.Iterable<PathNode>) (new ArrayList(this.AP))) {
                if (++var5 <= depth) {
                    this.AP.remove(var7);
                    this.AO.add(var7);
                    for (PathVec3 var11 : AL) {
                        PathVec3 var12 = var7.a().x(var11).v();
                        if (ul(var12, false) && this.ut(var7, var12, 0.0)) {
                            break label52;
                        }
                    }
                    PathVec3 var14 = var7.a().u(0.0, 1.0, 0.0).v();
                    PathVec3 var13;
                    if (ul(var14, false) && this.ut(var7, var14, 0.0) || ul(var13 = var7.a().u(0.0, -1.0, 0.0).v(), false) && this.ut(var7, var13, 0.0)) {
                        break label52;
                    }
                }
            }
        }
        this.AO.sort(new PathNodeComparator());
        this.cS = ((PathNode) this.AO.getFirst()).e();
    }

    public boolean ut(PathNode parent, PathVec3 loc, double cost) {
        PathNode var5 = this.us(loc);
        double var6 = cost;
        if (parent != null) {
            var6 = cost + parent.k();
        }
        if (var5 == null) {
            double var8 = 9.0;
            if (loc.z() == this.AN.z() && loc.A() == this.AN.A() && loc.B() == this.AN.B() || loc.w(this.AN) <= var8) {
                this.cS.clear();
                this.cS = parent.e();
                this.cS.add(loc);
                return true;
            }
            ArrayList var10 = new ArrayList(parent.e());
            var10.add(loc);
            this.AP.add(new PathNode(loc, parent, var10, loc.w(this.AN), cost, var6));
        } else if (var5.i() > cost) {
            ArrayList var11 = new ArrayList(parent.e());
            var11.add(loc);
            var5.b(loc);
            var5.d(parent);
            var5.f(var11);
            var5.h(loc.w(this.AN));
            var5.j(cost);
            var5.l(var6);
        }
        return false;
    }

    public void uq() {
        this.ur(1000, 4);
    }

    private static boolean un(BlockPos block) {
        return Bh.level.getBlockState(block).cache != null && Bh.level.getBlockState(block).cache.isCollisionShapeFullBlock || Bh.level.getBlockState(block).getBlock() instanceof SlabBlock || Bh.level.getBlockState(block).getBlock() instanceof StairBlock || Bh.level.getBlockState(block).getBlock() instanceof CactusBlock || Bh.level.getBlockState(block).getBlock() instanceof ChestBlock || Bh.level.getBlockState(block).getBlock() instanceof EnderChestBlock || Bh.level.getBlockState(block).getBlock() instanceof SkullBlock || Bh.level.getBlockState(block).getBlock() instanceof IronBarsBlock || Bh.level.getBlockState(block).getBlock() instanceof FenceBlock || Bh.level.getBlockState(block).getBlock() instanceof WallBlock || Bh.level.getBlockState(block).getBlock() instanceof StainedGlassBlock || Bh.level.getBlockState(block).getBlock() instanceof PistonBaseBlock || Bh.level.getBlockState(block).getBlock() instanceof MovingPistonBlock || Bh.level.getBlockState(block).getBlock() instanceof PistonHeadBlock || Bh.level.getBlockState(block).getBlock() instanceof StainedGlassBlock || Bh.level.getBlockState(block).getBlock() instanceof TrapDoorBlock;
    }

    public AStarPathFinder(PathVec3 startVec3, PathVec3 endVec3) {
        this.cS = new ArrayList();
        this.AM = startVec3.u(0.0, 0.0, 0.0).v();
        this.AN = endVec3.u(0.0, 0.0, 0.0).v();
    }

    public static boolean ul(PathVec3 loc, boolean checkGround) {
        return um((int) loc.z(), (int) loc.A(), (int) loc.B(), checkGround);
    }

    private static boolean uo(BlockPos block) {
        return !(Bh.level.getBlockState(block).getBlock() instanceof FenceBlock) && !(Bh.level.getBlockState(block).getBlock() instanceof WallBlock);
    }

    public static boolean um(int x, int y, int z, boolean checkGround) {
        BlockPos var4 = new BlockPos(x, y, z);
        BlockPos var5 = new BlockPos(x, y + 1, z);
        BlockPos var6 = new BlockPos(x, y - 1, z);
        return !un(var4) && !un(var5) && (un(var6) || !checkGround) && uo(var6);
    }
}
