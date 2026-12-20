/*
 * [去混淆] 原类: a.a.a.c.a.E
 * [去混淆] 新类: mx.addon.manager.BlockBreakEntry
 * [去混淆] 运行语义名: BlockBreakEntry（helper；依据: BlockPlacementManager entry: BlockPos, entityId, extraBreak, progress timers）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;

import mx.addon.module.BreakESP;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;

public class BlockBreakEntry {

    public boolean g;

    public final mx.addon.math.CooldownTimer d;

    public double e;

    public BlockPos a;

    private final int b;

    public final mx.addon.math.AnimationTimer c;

    public boolean f = false;

    public Entity a() {
        if (mx.addon.render.MinecraftHolder.Bh.level == null) {
            return null;
        } else {
            Entity var1 = mx.addon.render.MinecraftHolder.Bh.level.getEntity(this.b);
            return var1 instanceof Player ? var1 : null;
        }
    }

    public BlockBreakEntry(BlockPos pos, int entityId, boolean extraBreak) {
        this.g = false;
        this.a = pos;
        this.b = entityId;
        this.e = Math.max(BreakESP.HH(pos, extraBreak), 50.0);
        this.c = new mx.addon.math.AnimationTimer((long) this.e);
        this.d = new mx.addon.math.CooldownTimer();
    }
}
