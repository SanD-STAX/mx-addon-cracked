/*
 * [去混淆] 原类: a.a.a.a.a.a.u
 * [去混淆] 新类: mx.addon.event.BlockDestroyEvent
 * [去混淆] 运行语义名: BlockDestroyEvent（event；依据: MultiPlayerGameModeMixin fires with pos/direction; PacketMine handles）
 * [去混淆] 角色: 事件对象（BlockEvent）
 */
package mx.addon.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class BlockDestroyEvent extends mx.addon.event.Event {

    private Direction A;

    private static final BlockDestroyEvent B = new BlockDestroyEvent();

    private BlockPos z;

    public BlockPos E() {
        return this.z;
    }

    public static BlockDestroyEvent F(BlockPos pos, Direction direction) {
        B.z = pos;
        B.A = direction;
        B.r(false);
        return B;
    }

    public Direction D() {
        return this.A;
    }

    private BlockDestroyEvent() {
    }
}
