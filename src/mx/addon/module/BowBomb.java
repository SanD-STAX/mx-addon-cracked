/*
 * [去混淆] 原类: a.a.a.b.a.a.d.s
 * [去混淆] 新类: mx.addon.module.BowBomb
 * [去混淆] 真实模块名: BowBomb
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: BowBomb）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.event.RotationApplyEvent;
import java.util.Random;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BowBomb extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting minimize;

    private final Random lp;

    public static boolean HJ;

    private final mx.addon.setting.DoubleSetting predictTicks;

    boolean HS;

    private final mx.addon.setting.BooleanSetting aimbot;

    private final mx.addon.setting.DoubleSetting activeTime;

    private final mx.addon.setting.BooleanSetting message;

    private final mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.BooleanSetting rotation;

    private final mx.addon.setting.EnumSetting exploit = this.bB(new mx.addon.setting.EnumSetting((String) "Exploit", BowBombExploit.hm));

    private final mx.addon.setting.DoubleSetting spoofs;

    private final mx.addon.math.CooldownTimer HR;

    public static boolean $skidonion$81017913;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (mx.addon.nativebridge.NativeBridge02.bH() && Bh.player.getUseItem().getItem() == Items.BOW) {
            this.HS = true;
        } else {
            this.HR.a();
            this.HS = false;
        }
    }

    private native Player wa();

    private native void yJ(double x, double y, double z, boolean ground);

    @EventSubscribe
    protected void C(PacketSendEvent event) {
        if (!bG() && this.bO.h((long) (this.delay.O() * 1000.0)) && this.HR.h((long) (this.activeTime.O() * 1000.0)) && this.HS) {
            Packet var2 = event.o();
            if (var2 instanceof ServerboundPlayerActionPacket && ((ServerboundPlayerActionPacket) var2).getAction() == net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM) {
                HJ = true;
                if (this.message.u()) {
                    this.bm((String) "§eBowBomb trigger.");
                }
                Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_SPRINTING));
                if (this.exploit.al() == BowBombExploit.hn) {
                    for (int var3 = 0; var3 < this.yK(); var3++) {
                        this.yJ(Bh.player.getX(), this.minimize.u() ? Bh.player.getY() : Bh.player.getY() - 1.0E-10, Bh.player.getZ(), true);
                        this.yJ(Bh.player.getX(), Bh.player.getY() + 1.0E-10, Bh.player.getZ(), false);
                    }
                }
                if (this.exploit.al() == BowBombExploit.hm) {
                    for (int var5 = 0; var5 < this.yK(); var5++) {
                        this.yJ(Bh.player.getX(), Bh.player.getY() + 1.0E-10, Bh.player.getZ(), false);
                        this.yJ(Bh.player.getX(), this.minimize.u() ? Bh.player.getY() : Bh.player.getY() - 1.0E-10, Bh.player.getZ(), true);
                    }
                }
                if (this.exploit.al() == BowBombExploit.hp) {
                    for (int var6 = 0; var6 < this.yK(); var6++) {
                        this.yJ(Bh.player.getX(), Bh.player.getY() + 1.3E-13, Bh.player.getZ(), true);
                        this.yJ(Bh.player.getX(), Bh.player.getY() + 2.7E-13, Bh.player.getZ(), false);
                    }
                }
                if (this.exploit.al() == BowBombExploit.ho) {
                    double[] var7 = new double[] { 100.0 * -Math.sin(Math.toRadians(Bh.player.getYRot())), 100.0 * Math.cos(Math.toRadians(Bh.player.getYRot())) };
                    for (int var4 = 0; var4 < this.yK(); var4++) {
                        if (this.lp.nextBoolean()) {
                            this.yJ(Bh.player.getX() - var7[0], Bh.player.getY(), Bh.player.getZ() - var7[1], false);
                        } else {
                            this.yJ(Bh.player.getX() + var7[0], Bh.player.getY(), Bh.player.getZ() + var7[1], true);
                        }
                    }
                }
                HJ = false;
                this.bO.a();
            }
        }
    }

    @Override
    public void z() {
        HJ = false;
    }

    private native int yK();

    static {
        NativeLoader.___(281, BowBomb.class);
        NativeRegistration.___281_60(BowBomb.class);
    }

    @EventSubscribe
    public void yI(RotationApplyEvent event) {
        if (mx.addon.nativebridge.NativeBridge02.bH() && Bh.player.getUseItem().getItem() == Items.BOW && this.aimbot.u()) {
            Player var2 = this.wa();
            if (var2 != null) {
                Vec3 var3 = mx.addon.math.MovementPredictor.lm(var2, this.predictTicks.Q()).add(0.0, var2.getEyeHeight(var2.getPose()), 0.0);
                float[] var4 = mx.addon.manager.RotationMathManager.CF(var3);
                event.g(var4[0], var4[1]);
            }
        }
    }

    public BowBomb() {
        super((String) "BowBomb", (String) "exploit", mx.addon.module.Category.Exploit);
        this.lp = new Random();
        this.bO = new mx.addon.math.CooldownTimer();
        this.aimbot = this.bA(new mx.addon.setting.BooleanSetting((String) "Aimbot", true));
        this.predictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 3.0, 0.0, 10.0, 0.1));
        this.rotation = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotation", false));
        this.spoofs = this.bz(new mx.addon.setting.DoubleSetting((String) "Spoofs", 50.0, 0.0, 200.0, 1.0));
        this.minimize = this.bA(new mx.addon.setting.BooleanSetting((String) "Minimize", false));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 5.0, 0.0, 10.0).X((String) "s"));
        this.activeTime = this.bz(new mx.addon.setting.DoubleSetting((String) "ActiveTime", 0.4F, 0.0, 3.0, 0.01).X((String) "s"));
        this.message = this.bA(new mx.addon.setting.BooleanSetting((String) "Message", true));
        this.HR = new mx.addon.math.CooldownTimer();
        this.HS = false;
        this.aU((String) "弓漏洞");
    }

    private static native Object yL(char var0);
}
