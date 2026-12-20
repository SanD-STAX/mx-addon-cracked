/*
 * [去混淆] 原类: a.a.a.a.a.a.h
 * [去混淆] 新类: mx.addon.event.BlockEntityRenderEvent
 * [去混淆] 运行语义名: BlockEntityRenderEvent（event；依据: BlockEntityRenderDispatcherMixin fires with BlockEntity）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

import net.minecraft.world.level.block.entity.BlockEntity;

public class BlockEntityRenderEvent extends mx.addon.event.Event {

    private static final BlockEntityRenderEvent i = new BlockEntityRenderEvent();

    public BlockEntity j;

    public static BlockEntityRenderEvent i(BlockEntity blockEntity) {
        i.r(false);
        i.j = blockEntity;
        return i;
    }
}
