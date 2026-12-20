/*
 * [去混淆] 原类: a.a.a.a.a.a.N
 * [去混淆] 新类: mx.addon.event.BlockStateEvent
 * [去混淆] 运行语义名: BlockStateEvent（event；依据: BlockStateMixin fires with BlockState）
 * [去混淆] 角色: 事件对象（BlockEvent）
 */
package mx.addon.event;

import net.minecraft.world.level.block.state.BlockState;

public class BlockStateEvent {

    private static final BlockStateEvent a = new BlockStateEvent();

    public BlockState b;

    public static BlockStateEvent a(BlockState blockState) {
        a.b = blockState;
        return a;
    }

    private BlockStateEvent() {
    }
}
