/*
 * [去混淆] 原类: a.a.a.c.a.c
 * [去混淆] 新类: mx.addon.manager.BlockInteractionUtils
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

import mx.addon.module.Breaker;
import mx.addon.MxAddon;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.util.Mth;

public class BlockInteractionUtils implements mx.addon.render.MinecraftHolder {

    public BlockPos hb(float range, boolean doubleHole, boolean any, boolean up) {
        BlockPos var5 = null;
        double var6 = range + 1.0F;
        for (BlockPos var9 : (java.lang.Iterable<BlockPos>) (mx.addon.world.WorldUtils06.Jz(range, Bh.player.position()))) {
            if ((var9.getX() == Bh.player.getBlockX() && var9.getZ() == Bh.player.getBlockZ() || up || !(var9.getY() + 1 > Bh.player.getY())) && (MxAddon.f.ha(var9, true, true, any) || doubleHole && this.hc(var9)) && var9.getY() - Bh.player.getBlockY() <= 1) {
                double var10 = Mth.sqrt((float) Bh.player.distanceToSqr(var9.getX() + 0.5, var9.getY() + 0.5, var9.getZ() + 0.5));
                if (var5 == null || var10 < var6) {
                    var5 = var9;
                    var6 = var10;
                }
            }
        }
        return var5;
    }

    public boolean ha(BlockPos pos, boolean canStand, boolean checkTrap, boolean anyBlock) {
        int var5 = 0;
        for (Direction var9 : Direction.values()) {
            if (var9 != Direction.UP && var9 != Direction.DOWN && (anyBlock && !Bh.level.isEmptyBlock(pos.relative(var9)) || MxAddon.f.he(pos.relative(var9)))) {
                var5++;
            }
        }
        return (!checkTrap || Bh.level.isEmptyBlock(pos) && Bh.level.isEmptyBlock(pos.above()) && Bh.level.isEmptyBlock(pos.above(1)) && Bh.level.isEmptyBlock(pos.above(2)) && (Bh.player.getBlockY() - 1 <= pos.getY() || Bh.level.isEmptyBlock(pos.above(3))) && (Bh.player.getBlockY() - 2 <= pos.getY() || Bh.level.isEmptyBlock(pos.above(4)))) && var5 > 3 && (!canStand || mx.addon.world.WorldUtils06.JE(new AABB(pos.offset(0, -1, 0))));
    }

    public boolean he(BlockPos pos) {
        Block var2 = Bh.level.getBlockState(pos).getBlock();
        return this.hf(var2);
    }

    public Direction hd(BlockPos pos) {
        if (!this.he(pos.below())) {
            return null;
        } else if (Bh.level.isEmptyBlock(pos) && Bh.level.isEmptyBlock(pos.above()) && Bh.level.isEmptyBlock(pos.above(2))) {
            int var2 = 0;
            Direction var3 = null;
            for (Direction var7 : Direction.values()) {
                if (var7 != Direction.UP && var7 != Direction.DOWN) {
                    if (this.he(pos.relative(var7))) {
                        var2++;
                    } else {
                        int var8 = 0;
                        for (Direction var12 : Direction.values()) {
                            if (var12 != Direction.DOWN && var12 != var7.getOpposite() && this.he(pos.relative(var7).relative(var12))) {
                                var8++;
                            }
                        }
                        if (var8 == 4) {
                            var2++;
                        } else {
                            var3 = var7;
                        }
                    }
                }
            }
            return var2 == 3 ? var3 : null;
        } else {
            return null;
        }
    }

    public boolean hc(BlockPos pos) {
        Direction var2 = this.hd(pos);
        return var2 != null ? this.hd(pos.relative(var2)) != null : false;
    }

    public boolean hf(Block block) {
        return block == Blocks.BEDROCK || Breaker.NO.contains(block);
    }

    public boolean gZ(BlockPos pos) {
        return this.ha(pos, true, false, false);
    }
}
