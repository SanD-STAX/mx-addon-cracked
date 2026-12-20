/*
 * [去混淆] 原类: a.a.a.c.a.e
 * [去混淆] 新类: mx.addon.manager.EntityTracker
 * [去混淆] 运行语义名: EntityTracker（manager；依据: tracks EntityAdded/EntityRemove events and computes entity-id prediction sets）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendPostEvent;
import mx.addon.MxAddon;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;

public class EntityTracker extends mx.addon.config.MxPaths {

    private final ArrayDeque i = new ArrayDeque(50);

    private static final double h = 3.0;

    private boolean l;

    private long k;

    private final Set j = new HashSet();

    private int m;

    private int n;

    private static final int g = 3;

    private static final int f = 50;

    @EventSubscribe
    public void z(mx.addon.event.EntityRemoveEvent event) {
        if (event.b() instanceof EndCrystal var3) {
            this.j.remove(var3.getId());
        }
    }

    @EventSubscribe
    public void y(mx.addon.event.EntityAddedEvent event) {
        int var2 = event.b().getId();
        this.n = Math.max(this.n, var2);
        if (event.b() instanceof EndCrystal) {
            this.j.add(var2);
        }
    }

    public long C() {
        return this.k;
    }

    public Set B(int count, int minSpread, int maxOffset, int maxSize) {
        if (this.l && this.m >= 0) {
            int var5 = this.n + maxOffset;
            LinkedHashSet var6 = new LinkedHashSet();
            for (int var7 = 0; var7 < count && var6.size() < maxSize; var7++) {
                long var8 = this.m + this.k * (var7 + 1);
                long var10 = Math.max((long) (this.m + 1), var8 - minSpread);
                long var12 = Math.min(var8 + minSpread, (long) var5);
                for (long var14 = var10; var14 <= var12 && var6.size() < maxSize; var14++) {
                    var6.add((int) var14);
                }
            }
            return var6;
        } else {
            return Collections.emptySet();
        }
    }

    private long A(ArrayDeque deque) {
        long[] var2 = new long[deque.size()];
        int var3 = 0;
        for (Object var5 : deque) {
            var2[var3++] = ((Long) var5).longValue();
        }
        Arrays.sort(var2);
        int var7 = var2.length / 2;
        return var2.length % 2 == 0 ? (var2[var7 - 1] + var2[var7]) / 2L : var2[var7];
    }

    public void D() {
        this.i.clear();
        this.j.clear();
        this.m = -1;
        this.n = -1;
        this.k = 20L;
        this.l = false;
    }

    @EventSubscribe
    public void x(PacketSendPostEvent event) {
        if (event.o() instanceof ServerboundInteractPacket var3) {
            if (var3.action == ServerboundInteractPacket.ATTACK_ACTION) {
                int var6 = var3.entityId;
                if (this.j.remove(var6)) {
                    if (this.m < 0) {
                        this.m = var6;
                    } else {
                        long var4 = var6 - this.m;
                        this.m = var6;
                        if (var4 > 0L) {
                            if (this.l && var4 > this.k * 3.0 && var4 > 100L) {
                                this.i.clear();
                                this.l = false;
                                this.i.addLast(var4);
                            } else {
                                this.i.addLast(var4);
                                if (this.i.size() > 50) {
                                    this.i.removeFirst();
                                }
                                if (this.i.size() >= 3) {
                                    this.k = this.A(this.i);
                                    this.l = true;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public EntityTracker() {
        this.k = 20L;
        this.l = false;
        this.m = -1;
        this.n = -1;
        MxAddon.e.d(this);
    }
}
