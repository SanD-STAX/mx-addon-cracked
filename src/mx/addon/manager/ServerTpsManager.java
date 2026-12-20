/*
 * [去混淆] 原类: a.a.a.c.a.H
 * [去混淆] 新类: mx.addon.manager.ServerTpsManager
 * [去混淆] 运行语义名: ServerTpsManager（helper；依据: measures ClientboundSetTimePacket intervals and exposes TPS (MxAddon.w.IC()/ID())）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.WorldChangeEvent;
import mx.addon.module.Criticals;
import mx.addon.module.Fonts;
import mx.addon.MxAddon;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;

public class ServerTpsManager implements mx.addon.render.MinecraftHolder {

    int kN;

    boolean UP;

    private long UQ;

    private float US;

    public final mx.addon.math.CooldownTimer UM = new mx.addon.math.CooldownTimer();

    public int UN = -1;

    private final ArrayDeque UO = new ArrayDeque(20);

    private long UR;

    @EventSubscribe
    public void IB(WorldChangeEvent event) {
        this.UN = -1;
    }

    @EventSubscribe(c = 999)
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundSetTimePacket) {
            if (this.UQ != 0L) {
                this.UR = System.currentTimeMillis() - this.UQ;
                if (this.UO.size() > 20) {
                    this.UO.poll();
                }
                this.UO.add(20.0F * (1000.0F / (float) this.UR));
                float var2 = 0.0F;
                for (Float var4 : (java.lang.Iterable<Float>) (this.UO)) {
                    var2 += mx.addon.math.GeometryUtils.a(var4, 0.0F, 20.0F);
                }
                this.US = var2 / this.UO.size();
            }
            this.UQ = System.currentTimeMillis();
        }
    }

    public void am() {
        if (Bh.player == null) {
            this.UM.a();
        }
        if (this.UP && Bh.level != null) {
            Fonts.RN.GC();
            mx.addon.module.AutoLog.rN = false;
            MxAddon.j.bs();
            this.UP = false;
        } else if (!this.UP && Bh.level == null) {
            MxAddon.b();
            MxAddon.j.bt();
            this.UP = true;
        }
    }

    @EventSubscribe
    public void C(PacketSendEvent event) {
        if (event.o() instanceof ServerboundSetCarriedItemPacket var3) {
            int var4 = var3.getSlot();
            if (mx.addon.module.AntiCheat.Vv.VE.u() && var4 == this.UN) {
                event.p();
                return;
            }
            this.UN = var4;
        }
    }

    public float ID() {
        return Hx(20.0F * ((float) this.UR / 1000.0F));
    }

    @EventSubscribe
    private void GE(mx.addon.event.PacketReceiveEvent event) {
        if (Bh.player != null && Bh.level != null) {
            Object var2 = null;
            if (event.o() instanceof ClientboundSystemChatPacket var4) {
                if (var4.content() != null) {
                    var4.content().getString();
                }
            } else if (event.o() instanceof ClientboundPlayerChatPacket var5 && var5.unsignedContent() != null) {
                var5.unsignedContent().getString();
            }
        }
    }

    public float IC() {
        return Hx(this.US);
    }

    public float IE() {
        return this.IC() / 20.0F;
    }

    public static float Hx(double value) {
        BigDecimal var2 = new BigDecimal(value);
        var2 = var2.setScale(2, RoundingMode.HALF_UP);
        return var2.floatValue();
    }

    @EventSubscribe(c = -200)
    public void la(PacketSendEvent event) {
        if (mx.addon.module.AntiCheat.Vv.Vw.u()) {
            if (event.q()) {
                return;
            }
            Packet var2 = event.o();
            if (!(var2 instanceof ServerboundSwingPacket) && (!(var2 instanceof ServerboundInteractPacket) || Criticals.BZ((ServerboundInteractPacket) var2) != ActionType.ATTACK)) {
                ServerboundSetCarriedItemPacket var3;
                if (var2 instanceof ServerboundSetCarriedItemPacket && this.kN != (var3 = (ServerboundSetCarriedItemPacket) var2).getSlot()) {
                    this.kN = var3.getSlot();
                    Bh.player.resetAttackStrengthTicker();
                }
            } else {
                Bh.player.resetAttackStrengthTicker();
            }
        }
    }

    public ServerTpsManager() {
        this.UP = true;
        MxAddon.e.d(this);
    }
}
