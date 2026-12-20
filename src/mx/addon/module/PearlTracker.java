/*
 * [去混淆] 原类: a.a.a.b.a.a.g.t
 * [去混淆] 新类: mx.addon.module.PearlTracker
 * [去混淆] 真实模块名: PearlTracker
 * [去混淆] 角色: Movement 分类模块类（真实模块名: PearlTracker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.sounds.SoundEvents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PearlTracker extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting ph;

    private boolean pl;

    private Vec3 pj;

    private final mx.addon.math.CooldownTimer pi;

    private final Set pk;

    private final mx.addon.setting.DoubleSetting tpDistance;

    private final mx.addon.setting.DoubleSetting ew;

    public static PearlTracker pf;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", PearlTrackerMode.fx)).ap((String) "模式");

    private final mx.addon.setting.DoubleSetting bA;

    private final mx.addon.setting.DoubleSetting pg = this.bz(new mx.addon.setting.DoubleSetting((String) "最低血量", 10.0, 0.0, 36.0, 0.5).X((String) "hp"));

    public static boolean $skidonion$807139121;

    private native float[] nt(Vec3 eye, float baseYaw, Vec3 landing);

    private native void nv(float yaw, float pitch);

    private native Vec3 nq(ThrownEnderpearl pearl);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            if (!(Bh.player.getHealth() <= this.pg.P())) {
                if (this.pi.h(this.bA.Q())) {
                    Vec3 var2 = Bh.player.position();
                    double var3 = this.ew.O();
                    List var5 = Bh.level.getEntitiesOfClass(ThrownEnderpearl.class, new AABB(var2.x - var3, var2.y - var3, var2.z - var3, var2.x + var3, var2.y + var3, var2.z + var3), e -> e != null && e.isAlive() && !e.getDeltaMovement().equals(Vec3.ZERO));
                    if (!var5.isEmpty()) {
                        for (ThrownEnderpearl var7 : (java.lang.Iterable<ThrownEnderpearl>) (var5)) {
                            if (!this.pk.contains(var7.getId()) && var7.getOwner() instanceof Player var9 && var9 != Bh.player && !MxAddon.p.au(var9)) {
                                Vec3 var10 = this.nq(var7);
                                if (var10 != null) {
                                    double var11 = Bh.player.distanceToSqr(var10);
                                    if (!(var11 < 1.0)) {
                                        this.pj = var10;
                                        this.pi.a();
                                        this.pk.add(var7.getId());
                                        break;
                                    }
                                }
                            }
                        }
                        if (this.mode.al() == PearlTrackerMode.fx) {
                            this.nm();
                        } else {
                            this.nn();
                        }
                        this.pk.removeIf(id -> {
                            Entity var1 = Bh.level.getEntity((Integer) id);
                            return var1 == null || !var1.isAlive();
                        });
                    }
                }
            }
        }
    }

    private native void nm();

    private native void no(Vec3 target);

    @Override
    public void v() {
        this.pj = null;
        this.pk.clear();
        this.pl = false;
    }

    private native PearlTrackerResult nu(Vec3 start, float yaw, float pitch);

    private native Vec3 np();

    @Override
    public void z() {
        this.pj = null;
        this.pk.clear();
        this.pl = false;
    }

    private native float[] ns(Vec3 eye, float yaw, Vec3 landing);

    @EventSubscribe
    public void kD(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.pl) {
            if (this.mode.al() == PearlTrackerMode.fy) {
                if (event.o() instanceof ClientboundExplodePacket var3) {
                    if (var3.getExplosionSound() == SoundEvents.WIND_CHARGE_BURST) {
                        if (!(Bh.player.distanceToSqr(var3.getX(), var3.getY(), var3.getZ()) > 5.0)) {
                            this.pl = false;
                            if (this.pj != null) {
                                Vec3 var4 = this.pj;
                                this.pj = null;
                                this.pi.a();
                                this.no(var4);
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(131, PearlTracker.class);
        NativeRegistration.___131_170(PearlTracker.class);
    }

    private native void nr(Vec3 landing);

    private native void nn();

    public PearlTracker() {
        super((String) "PearlTracker", (String) "珍珠追踪", mx.addon.module.Category.Movement);
        this.ew = this.bz(new mx.addon.setting.DoubleSetting((String) "追踪距离", 30.0, 0.0, 64.0, 0.5).X((String) "m"));
        this.bA = this.bz(new mx.addon.setting.DoubleSetting((String) "间隔", 150, 0, 1000).X((String) "ms"));
        this.ph = this.bz(new mx.addon.setting.DoubleSetting((String) "落点误差", 4.0, 1.0, 32.0, 0.5).X((String) "m"));
        this.tpDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "TPDistance", 15.0, 0.0, 100.0, 0.5, () -> this.mode.al() == PearlTrackerMode.fy).X((String) "m")).Z((String) "TP距离");
        this.pi = new mx.addon.math.CooldownTimer();
        this.pj = null;
        this.pk = new HashSet();
        this.pl = false;
        this.aU((String) "珍珠追踪");
        pf = this;
    }

    private static native Object nD(char var0);
}
