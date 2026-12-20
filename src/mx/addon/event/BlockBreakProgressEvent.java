/*
 * [去混淆] 原类: a.a.a.a.a.a.H
 * [去混淆] 新类: mx.addon.event.BlockBreakProgressEvent
 * [去混淆] 运行语义名: BlockBreakProgressEvent（event；依据: BlockPlacementManager fires with pos, block id and destroy progress）
 * [去混淆] 角色: 事件对象（BlockEvent）
 */
package mx.addon.event;

import net.minecraft.core.BlockPos;

public class BlockBreakProgressEvent {

    private BlockPos b;

    private static final BlockBreakProgressEvent a = new BlockBreakProgressEvent();

    private int d;

    private int c;

    public BlockPos b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public static BlockBreakProgressEvent a(BlockPos pos, int breakerId, int progress) {
        a.b = pos;
        a.c = breakerId;
        a.d = progress;
        return a;
    }

    public int d() {
        return this.d;
    }

    private BlockBreakProgressEvent() {
    }
}
