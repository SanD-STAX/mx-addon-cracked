/*
 * [去混淆] 原类: a.a.a.a.a.a.f
 * [去混淆] 新类: mx.addon.event.BlockPlaceEvent
 * [去混淆] 运行语义名: BlockPlaceEvent（event；依据: BlockItemMixin fires with clickedPos and placed Block）
 * [去混淆] 角色: 事件对象（BlockEvent）
 */
package mx.addon.event;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;

public class BlockPlaceEvent {

    public BlockPos b;

    public Block c;

    private static final BlockPlaceEvent a = new BlockPlaceEvent();

    public static BlockPlaceEvent a(BlockPos blockPos, Block block) {
        a.b = blockPos;
        a.c = block;
        return a;
    }

    private BlockPlaceEvent() {
    }
}
