/*
 * [去混淆] 原类: a.a.a.c.a.i
 * [去混淆] 新类: mx.addon.manager.BlockPlacementManager
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.module.BreakESP;
import mx.addon.module.AntiCheat;
import mx.addon.MxAddon;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.util.Mth;

public class BlockPlacementManager implements mx.addon.render.MinecraftHolder {

    public final ConcurrentHashMap kj = new ConcurrentHashMap();

    public final ConcurrentHashMap kk = new ConcurrentHashMap();

    @EventSubscribe
    public void kV(mx.addon.event.PacketReceiveEvent event) {
        if (!mx.addon.module.Module.bG()) {
            if (event.o() instanceof ClientboundBlockDestructionPacket var3) {
                if (var3.getPos() == null) {
                    return;
                }
                BlockBreakEntry var4 = new BlockBreakEntry(var3.getPos(), var3.getId(), false);
                if (var4.a() == null) {
                    return;
                }
                if (Mth.sqrt((float) var4.a().getEyePosition().distanceToSqr(var3.getPos().getCenter())) > 8.0F) {
                    return;
                }
                if (AntiCheat.Vv.detectDouble.u() && var3.getProgress() != 255) {
                    if (var3.getProgress() != 0) {
                        BlockBreakEntry var7 = (BlockBreakEntry) this.kk.get(var3.getId());
                        if (var7 != null) {
                            var7.a = var3.getPos();
                            var7.d.a();
                        } else if (!mx.addon.module.PacketMine.xD(var3.getPos())) {
                            this.kk.put(var3.getId(), new BlockBreakEntry(var3.getPos(), var3.getId(), true));
                        }
                        return;
                    }
                    BlockBreakEntry var5 = (BlockBreakEntry) this.kk.get(var3.getId());
                    if (var5 != null && var5.a.equals(var3.getPos()) && !var5.d.d(150.0)) {
                        return;
                    }
                }
                BlockBreakEntry var6;
                if ((var6 = (BlockBreakEntry) this.kj.get(var3.getId())) != null && !var6.f && var6.a.equals(var3.getPos())) {
                    return;
                }
                this.kj.put(var3.getId(), var4);
                MxAddon.e.b(mx.addon.event.BlockBreakProgressEvent.a(var3.getPos(), var3.getId(), var3.getProgress()));
                if (AntiCheat.Vv.detectDouble.u() && !this.kk.containsKey(var3.getId()) && !mx.addon.module.PacketMine.xD(var3.getPos())) {
                    this.kk.put(var3.getId(), new BlockBreakEntry(var3.getPos(), var3.getId(), true));
                }
            }
        }
    }

    public boolean kW(BlockPos pos) {
        return this.kX(pos, true);
    }

    public BlockPlacementManager() {
        MxAddon.e.d(this);
    }

    @EventSubscribe
    public void kU(mx.addon.event.ServerConnectEvent event) {
        this.kj.clear();
        this.kk.clear();
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!mx.addon.module.Module.bG()) {
            if (AntiCheat.Vv.detectDouble.u()) {
                for (Object var3 : MxAddon.n.kk.keySet()) {
                    int var4 = (Integer) var3;
                    BlockBreakEntry var5 = (BlockBreakEntry) MxAddon.n.kk.get(var4);
                    if (var5 == null || var5.a() == null || Bh.level.isEmptyBlock(var5.a) || var5.d.e(Math.max(AntiCheat.Vv.minTimeout.O() * 1000.0, var5.e * AntiCheat.Vv.doubleTimeout.O()))) {
                        MxAddon.n.kk.remove(var4);
                    }
                }
            }
            for (BlockBreakEntry var7 : (java.lang.Iterable<BlockBreakEntry>) (this.kj.values())) {
                var7.e = Math.max(BreakESP.HH(var7.a, false), 50.0);
                if (mx.addon.module.PacketMine.xD(var7.a)) {
                    var7.c.d(0L);
                    var7.g = false;
                    var7.f = true;
                } else if (Bh.level.isEmptyBlock(var7.a)) {
                    var7.c.d(0L);
                    var7.g = true;
                    var7.f = false;
                } else if (!var7.g && var7.d.e(var7.e * AntiCheat.Vv.breakFailed.O())) {
                    var7.c.d(0L);
                    var7.f = true;
                } else {
                    var7.c.d((long) var7.e);
                }
            }
        }
    }

    public boolean kX(BlockPos pos, boolean self) {
        if (self && mx.addon.module.PacketMine.xg() != null && mx.addon.module.PacketMine.xg().equals(pos)) {
            return true;
        } else {
            for (BlockBreakEntry var4 : (java.lang.Iterable<BlockBreakEntry>) (this.kj.values())) {
                if (var4.a() != null && !(var4.a().getEyePosition().distanceTo(pos.getCenter()) > 7.0) && !var4.f && var4.a.equals(pos)) {
                    return true;
                }
            }
            return false;
        }
    }
}
