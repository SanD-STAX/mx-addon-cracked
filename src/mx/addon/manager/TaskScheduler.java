/*
 * [去混淆] 原类: a.a.a.c.a.r
 * [去混淆] 新类: mx.addon.manager.TaskScheduler
 * [去混淆] 角色: TaskScheduler - Runnable 前后置任务调度
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.module.PlaceRender;
import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class TaskScheduler implements mx.addon.render.MinecraftHolder {

    private final Hashtable zM;

    public static final ExecutorService zJ = Executors.newCachedThreadPool();

    public volatile List zK = new ArrayList();

    public static final ExecutorService zI = Executors.newWorkStealingPool();

    public volatile List zL = Collections.emptyList();

    public static final ScheduledExecutorService zH = Executors.newScheduledThreadPool(4);

    @EventSubscribe(c = 10200)
    public void to(mx.addon.event.MinecraftTickEvent event) {
        MxAddon.o.am();
        MxAddon.w.am();
        MxAddon.A.am();
        if (Bh.level != null) {
            ArrayList var2 = new ArrayList();
            Bh.level.entitiesForRendering().forEach(var2::add);
            this.zK = List.copyOf(var2);
            this.zL = List.copyOf(Bh.level.players());
        }
        if (event.t()) {
            mx.addon.support.CombatTargetUtils.DR();
            mx.addon.render.TargetRingRenderer.oo();
            mx.addon.world.WorldUtils06.VY.forEach(pos -> PlaceRender.Xa.Ks((net.minecraft.core.BlockPos) pos));
            mx.addon.world.WorldUtils06.VY.clear();
            if (mx.addon.module.Module.bG()) {
                return;
            }
            MxAddon.g.am();
            MxAddon.e.b(ClientUpdateEvent.a);
            for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (MxAddon.j.AT())) {
                if (var3.bb()) {
                    try {
                        try {
                            var3.am();
                        } catch (Exception var5) {
                            var5.printStackTrace();
                            var3.bl();
                            if (ClientSetting.Xp.debugException.u()) {
                                CommandManager.bm("§4An error has occurred [Update] Message: [" + var5.getMessage() + "]");
                            }
                        }
                    } catch (Exception var6) {
                        var6.printStackTrace();
                        if (ClientSetting.Xp.debugException.u()) {
                            CommandManager.bm("§4An error has occurred [Update] Message: [" + var6.getMessage() + "]");
                        }
                    }
                }
            }
        }
    }

    public void ti(Object object, Runnable runnable, Runnable onException) {
        this.tj(object);
        ScheduledFuture var4 = zH.scheduleWithFixedDelay(() -> this.tk(runnable, onException), 0L, 1L, TimeUnit.MILLISECONDS);
        this.zM.put(object, var4);
    }

    public TaskScheduler() {
        this.zM = new Hashtable();
        MxAddon.e.d(this);
    }

    public List tl() {
        return this.zK;
    }

    private void tk(Runnable runnable, Runnable onException) {
        try {
            runnable.run();
        } catch (Exception var6) {
            var6.printStackTrace();
            try {
                onException.run();
            } catch (Exception var5) {
                var5.printStackTrace();
            }
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred [Thread] Message: [" + var6.getMessage() + "]");
            }
        }
    }

    public void tj(Object object) {
        Future var2 = (Future) this.zM.remove(object);
        if (var2 != null) {
            var2.cancel(false);
        }
    }

    @EventSubscribe(c = -10200)
    public void tp(mx.addon.event.MinecraftTickEvent event) {
        if (event.s()) {
            mx.addon.support.CombatTargetUtils.DR();
        }
    }

    public List tm() {
        return this.zL;
    }

    public void th(Object object, Runnable runnable) {
        this.ti(object, runnable, () -> {
        });
    }

    public void tn(Runnable runnable) {
        zI.execute(runnable);
    }
}
