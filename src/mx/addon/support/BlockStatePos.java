/*
 * [去混淆] 原类: a.a.a.a.b.l.a
 * [去混淆] 新类: mx.addon.support.BlockStatePos
 * [去混淆] 运行语义名: BlockStatePos（helper；依据: holds BlockPos + BlockState pair (n()/H() and constructor)）
 * [去混淆] 角色: ColorHelper helper
 */
package mx.addon.support;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class BlockStatePos {

    private final BlockPos m;

    private final BlockState B;

    public BlockPos n() {
        return this.m;
    }

    public BlockStatePos(BlockPos pos, BlockState state) {
        this.m = pos;
        this.B = state;
    }

    public BlockState H() {
        return this.B;
    }
}
