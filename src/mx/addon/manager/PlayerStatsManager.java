/*
 * [去混淆] 原类: a.a.a.c.a.n
 * [去混淆] 新类: mx.addon.manager.PlayerStatsManager
 * [去混淆] 角色: PlayerStatsManager - 玩家 ping/计数/信息处理
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PlayerDeathEvent;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.client.player.AbstractClientPlayer;

public class PlayerStatsManager implements mx.addon.render.MinecraftHolder {

    public final HashMap sG = new HashMap();

    private final List sH = new ArrayList();

    public int pe(Player player) {
        return this.pd(player.getName().getString());
    }

    public int pd(String s) {
        return (Integer) this.sG.getOrDefault(s, 0);
    }

    public void pf(Player player) {
        this.sG.remove(player.getName().getString());
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (!mx.addon.module.Module.bG()) {
            Packet var2 = event.o();
            ClientboundEntityEventPacket var3;
            Entity var4;
            if (var2 instanceof ClientboundEntityEventPacket && (var3 = (ClientboundEntityEventPacket) var2).getEventId() == 35 && (var4 = var3.getEntity(Bh.level)) instanceof Player) {
                Player var5 = (Player) var4;
                this.pg(var5);
            }
        }
    }

    public void am() {
        if (!mx.addon.module.Module.bG()) {
            for (AbstractClientPlayer var2 : (java.lang.Iterable<AbstractClientPlayer>) (MxAddon.x.tm())) {
                if (var2 == null || !var2.isDeadOrDying()) {
                    this.sH.remove(var2);
                } else if (!this.sH.contains(var2)) {
                    MxAddon.e.b(PlayerDeathEvent.a(var2));
                    this.pf(var2);
                    this.sH.add(var2);
                }
            }
        }
    }

    public void pg(Player player) {
        int var2 = 1;
        if (this.sG.containsKey(player.getName().getString())) {
            var2 = (Integer) this.sG.get(player.getName().getString());
            this.sG.put(player.getName().getString(), ++var2);
        } else {
            this.sG.put(player.getName().getString(), var2);
        }
        MxAddon.e.b(mx.addon.event.PlayerKillEvent.a(player));
    }

    public void pc() {
        MxAddon.e.d(this);
    }

    public PlayerStatsManager() {
        this.pc();
    }
}
