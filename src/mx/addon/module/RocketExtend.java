/*
 * [去混淆] 原类: a.a.a.b.a.a.d.n
 * [去混淆] 新类: mx.addon.module.RocketExtend
 * [去混淆] 真实模块名: RocketExtend
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: RocketExtend）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ItemEntityEvent;
import mx.addon.event.PacketSendEvent;
import mx.addon.accessor.FireworkRocketEntityAccessor;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class RocketExtend extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting time;

    private boolean zc;

    private final mx.addon.math.CooldownTimer za;

    final List yZ = new ArrayList();

    private FireworkRocketEntity zd;

    public static boolean $skidonion$1183685709;

    static {
        NativeLoader.___(190, RocketExtend.class);
        NativeRegistration.___190_00(RocketExtend.class);
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (this.zc) {
                if (!Bh.player.isFallFlying() || Bh.player.onGround() || this.za.d(this.time.O())) {
                    this.zc = false;
                    if (this.zd != null) {
                        ((FireworkRocketEntityAccessor) this.zd).hookExplodeAndRemove();
                        this.zd = null;
                    }
                    for (ServerboundPongPacket var3 : (java.lang.Iterable<ServerboundPongPacket>) (this.yZ)) {
                        Bh.getConnection().send(var3);
                    }
                    this.yZ.clear();
                }
            }
        }
    }

    @EventSubscribe
    public void sU(PacketSendEvent event) {
        if (Bh.player != null && Bh.level != null) {
            if (event.o() instanceof ServerboundPongPacket var3 && this.zc && Bh.player.isFallFlying()) {
                event.p();
                this.yZ.add(var3);
            }
        }
    }

    public RocketExtend() {
        super((String) "RocketExtend", mx.addon.module.Category.Exploit);
        this.za = new mx.addon.math.CooldownTimer();
        this.time = this.bz(new mx.addon.setting.DoubleSetting((String) "Time", 10.0, 0.0, 50.0, 0.1));
        this.aU((String) "烟花延长");
    }

    @Override
    public void z() {
        if (this.zd != null) {
            ((FireworkRocketEntityAccessor) this.zd).hookExplodeAndRemove();
        }
        this.zd = null;
        this.zc = false;
        for (ServerboundPongPacket var2 : (java.lang.Iterable<ServerboundPongPacket>) (this.yZ)) {
            Bh.getConnection().send(var2);
        }
        this.yZ.clear();
    }

    @EventSubscribe
    public void sT(ItemEntityEvent event) {
        if (Bh.player != null) {
            if (Bh.player.isFallFlying() && this.zd != event.ac() && ((FireworkRocketEntityAccessor) event.ac()).hookWasShotByEntity() && ((FireworkRocketEntityAccessor) event.ac()).getShooter() == Bh.player) {
                this.zc = true;
                event.p();
                this.zd = event.ac();
                this.za.a();
            }
        }
    }

    @EventSubscribe
    public void sV(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && Bh.player.isFallFlying() && this.zc) {
            if (event.o() instanceof ClientboundRemoveEntitiesPacket var3 && this.zd != null) {
                IntListIterator var4 = var3.getEntityIds().iterator();
                while (var4.hasNext()) {
                    int var5 = (Integer) var4.next();
                    if (var5 == this.zd.getId()) {
                        event.p();
                        return;
                    }
                }
            }
            if (event.o() instanceof ClientboundPlayerPositionPacket) {
                this.zc = false;
                if (this.zd != null) {
                    ((FireworkRocketEntityAccessor) this.zd).hookExplodeAndRemove();
                    this.zd = null;
                }
                for (ServerboundPongPacket var7 : (java.lang.Iterable<ServerboundPongPacket>) (this.yZ)) {
                    Bh.getConnection().send(var7);
                }
                this.yZ.clear();
            }
        }
    }

    private static native Object sW(char var0);
}
