/*
 * [去混淆] 原类: a.a.a.b.a.a.b.n
 * [去混淆] 新类: mx.addon.module.FakePlayer
 * [去混淆] 真实模块名: FakePlayer
 * [去混淆] 角色: Misc 分类模块类（真实模块名: FakePlayer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.module.CriticalsMode;
import mx.addon.module.Criticals;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FakePlayer extends mx.addon.module.Module {

    int rk;

    boolean rl;

    final List rj;

    public static FakePlayer rc;

    public final mx.addon.setting.BooleanSetting ri;

    public static FakePlayerEntity rd;

    final mx.addon.setting.StringSetting name = this.bx(new mx.addon.setting.StringSetting((String) "Name", (String) "bot"));

    private final mx.addon.setting.BooleanSetting damage = this.bA(new mx.addon.setting.BooleanSetting((String) "Damage", true));

    public final mx.addon.setting.BooleanSetting rh;

    private final mx.addon.setting.BooleanSetting autoTotem = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoTotem", true));

    public static boolean $skidonion$757809000;

    static {
        NativeLoader.___(145, FakePlayer.class);
        NativeRegistration.___145_00(FakePlayer.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (rd != null && rd.clientLevel == Bh.level) {
            if (this.autoTotem.u()) {
                if (rd.getOffhandItem().getItem() != Items.TOTEM_OF_UNDYING) {
                    rd.setItemInHand(InteractionHand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
                }
                if (rd.getMainHandItem().getItem() != Items.TOTEM_OF_UNDYING) {
                    rd.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
                }
            }
            if (this.rh.u() != this.rl && this.rh.u()) {
                this.rj.clear();
            }
            this.rl = this.rh.u();
            if (this.rh.u()) {
                this.rj.add(new FakePlayerPose(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), Bh.player.getYRot(), Bh.player.getXRot()));
            }
            if (this.ri.u() && !this.rj.isEmpty()) {
                this.rk++;
                if (this.rk >= this.rj.size()) {
                    this.rk = 0;
                }
                FakePlayerPose var2 = (FakePlayerPose) this.rj.get(this.rk);
                rd.setYRot(var2.x);
                rd.setXRot(var2.y);
                rd.setYHeadRot(var2.x);
                rd.syncPacketPositionCodec(var2.t, var2.u, var2.v);
                rd.lerpTo(var2.t, var2.u, var2.v, var2.x, var2.y, 3);
            }
        } else {
            this.bl();
        }
    }

    @Override
    public void z() {
        if (rd != null) {
            if (mx.addon.module.IRC.Rv.bb()) {
                mx.addon.module.IRC.Rv.FV(rd.getName().getString());
            }
            rd.kill();
            rd.setRemoved(RemovalReason.KILLED);
            rd.onClientRemoval();
            rd = null;
        }
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        Packet var2;
        if (this.damage.u() && rd != null && rd.hurtTime <= 0 && (var2 = event.o()) instanceof ClientboundExplodePacket) {
            ClientboundExplodePacket var3 = (ClientboundExplodePacket) var2;
            if (var3.getExplosionSound() == SoundEvents.WIND_CHARGE_BURST) {
                return;
            }
            Vec3 var4 = new Vec3(var3.getX(), var3.getY(), var3.getZ());
            if (Math.sqrt(var4.distanceToSqr(rd.position())) > 10.0) {
                return;
            }
            float var5 = mx.addon.world.WorldUtils06.py(new mx.addon.world.WorldUtils02(var3.getX(), var3.getY(), var3.getZ())) == Blocks.RESPAWN_ANCHOR ? (float) mx.addon.module.AutoAnchor.Bj.uC(new mx.addon.world.WorldUtils02(var3.getX(), var3.getY(), var3.getZ()), rd, rd) : mx.addon.module.AutoCrystal.wb.qS(new Vec3(var3.getX(), var3.getY(), var3.getZ()), rd, rd);
            rd.handleDamageEvent(Bh.level.damageSources().generic());
            if (rd.getAbsorptionAmount() >= var5) {
                rd.setAbsorptionAmount(rd.getAbsorptionAmount() - var5);
            } else {
                float var6 = var5 - rd.getAbsorptionAmount();
                rd.setAbsorptionAmount(0.0F);
                rd.setHealth(rd.getHealth() - var6);
            }
            if (rd.isDeadOrDying()) {
                MxAddon.o.pg(rd);
                if (rd.checkTotemDeathProtection(Bh.level.damageSources().generic())) {
                    rd.setHealth(10.0F);
                    new ClientboundEntityEventPacket(rd, (byte) 35).handle(Bh.getConnection());
                }
            }
        }
    }

    public FakePlayer() {
        super((String) "FakePlayer", mx.addon.module.Category.Misc);
        this.rh = this.bA(new mx.addon.setting.BooleanSetting((String) "Record", false));
        this.ri = this.bA(new mx.addon.setting.BooleanSetting((String) "Play", false));
        this.rj = new ArrayList();
        this.rl = false;
        this.aU((String) "假人");
        rc = this;
    }

    @Override
    public String ak() {
        return this.name.ab();
    }

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            rd = new FakePlayerEntity(Bh.player, this.name.ab());
            Bh.level.addEntity(rd);
        }
    }

    @EventSubscribe
    public void oH(mx.addon.event.PacketSendEvent event) {
        Packet var2 = event.o();
        ServerboundInteractPacket var3;
        if (var2 instanceof ServerboundInteractPacket && Criticals.BZ(var3 = (ServerboundInteractPacket) var2) == ActionType.ATTACK && Criticals.ox(var3) == rd) {
            Bh.level.playSound(Bh.player, rd.getX(), rd.getY(), rd.getZ(), SoundEvents.PLAYER_HURT, SoundSource.PLAYERS, 1.0F, 1.0F);
            float var4 = mx.addon.math.NativeMathUtils.i(Bh.player, rd);
            if ((Bh.player.fallDistance > 0.0F || Criticals.Mt.bb() && !Criticals.Mt.j.aq(CriticalsMode.oL) && (Bh.player.onGround() || !Criticals.Mt.bI.u())) && (!Bh.player.onGround() || Criticals.Mt.bb() && !Criticals.Mt.j.aq(CriticalsMode.oL)) && !Bh.player.onClimbable() && !Bh.player.isInWater() && !Bh.player.hasEffect(MobEffects.BLINDNESS) && !Bh.player.isPassenger()) {
                Bh.level.playSound(Bh.player, rd.getX(), rd.getY(), rd.getZ(), SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.PLAYERS, 1.0F, 1.0F);
                Bh.player.crit(rd);
            }
            if (rd.hurtTime <= 0) {
                rd.handleDamageEvent(Bh.level.damageSources().generic());
                if (rd.getAbsorptionAmount() >= var4) {
                    rd.setAbsorptionAmount(rd.getAbsorptionAmount() - var4);
                } else {
                    float var5 = var4 - rd.getAbsorptionAmount();
                    rd.setAbsorptionAmount(0.0F);
                    rd.setHealth(rd.getHealth() - var5);
                }
                if (rd.isDeadOrDying()) {
                    MxAddon.o.pg(rd);
                    if (rd.checkTotemDeathProtection(Bh.level.damageSources().generic())) {
                        rd.setHealth(10.0F);
                        new ClientboundEntityEventPacket(rd, (byte) 35).handle(Bh.getConnection());
                    }
                }
            }
        }
    }

    private static native Object oI(char var0);
}
