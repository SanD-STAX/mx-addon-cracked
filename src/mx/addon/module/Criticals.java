/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ak
 * [去混淆] 新类: mx.addon.module.Criticals
 * [去混淆] 真实模块名: Criticals
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Criticals）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.AABB;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Criticals extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting flight;

    private final mx.addon.setting.BooleanSetting mini;

    private final mx.addon.setting.BooleanSetting crawlingDisable;

    private final mx.addon.setting.BooleanSetting blockCheck;

    public boolean rb;

    public static Criticals Mt;

    boolean Mz;

    private final mx.addon.setting.BooleanSetting setNoGround;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", CriticalsMode.oI));

    private final mx.addon.setting.BooleanSetting autoJump;

    private final mx.addon.setting.BooleanSetting autoDisable;

    public final mx.addon.setting.BooleanSetting bI = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true, () -> !this.j.aq(CriticalsMode.oL)));

    private final mx.addon.setting.DoubleSetting motionY;

    public static boolean $skidonion$2033771066;

    public static native Entity ox(ServerboundInteractPacket packet);

    public native void BX();

    @Override
    public void bt() {
        if (this.j.aq(CriticalsMode.oL) && this.autoDisable.u()) {
            this.bl();
        }
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
            if (this.j.aq(CriticalsMode.oL)) {
                if (this.crawlingDisable.u() && Bh.player.isVisuallyCrawling()) {
                    this.bl();
                } else if (mx.addon.nativebridge.NativeBridge01.V() && this.autoDisable.u()) {
                    this.bl();
                } else if (this.flight.u() && Bh.player.fallDistance > 0.0F) {
                    mx.addon.nativebridge.NativeBridge01.af(0.0);
                    mx.addon.nativebridge.NativeBridge01.ad(0.0);
                    mx.addon.nativebridge.NativeBridge01.ah(0.0);
                    this.Mz = false;
                } else if (this.blockCheck.u() && !mx.addon.world.WorldUtils06.JF(Bh.player, new AABB(mx.addon.nativebridge.NativeBridge02.zs(true).above(2)))) {
                    this.Mz = true;
                } else if (Bh.player.onGround() && this.autoJump.u() && (this.flight.u() || this.Mz)) {
                    this.BX();
                    this.Mz = false;
                }
            }
        }
    }

    static {
        NativeLoader.___(328, Criticals.class);
        NativeRegistration.___328_90(Criticals.class);
    }

    public Criticals() {
        super((String) "Criticals", mx.addon.module.Category.Combat);
        this.setNoGround = this.bA(new mx.addon.setting.BooleanSetting((String) "SetNoGround", false, () -> this.j.aq(CriticalsMode.oL)));
        this.blockCheck = this.bA(new mx.addon.setting.BooleanSetting((String) "BlockCheck", true, () -> this.j.aq(CriticalsMode.oL)));
        this.autoJump = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoJump", true, () -> this.j.aq(CriticalsMode.oL)).B());
        this.mini = this.bA(new mx.addon.setting.BooleanSetting((String) "Mini", true, () -> this.j.aq(CriticalsMode.oL) && this.autoJump.y()));
        this.motionY = this.bz(new mx.addon.setting.DoubleSetting((String) "MotionY", 0.05, 0.0, 1.0, 1.0E-10, () -> this.j.aq(CriticalsMode.oL) && this.autoJump.y()));
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true, () -> this.j.aq(CriticalsMode.oL)));
        this.crawlingDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "CrawlingDisable", true, () -> this.j.aq(CriticalsMode.oL)));
        this.flight = this.bA(new mx.addon.setting.BooleanSetting((String) "Flight", false, () -> this.j.aq(CriticalsMode.oL)));
        this.Mz = false;
        this.rb = false;
        this.aU((String) "刀刀暴击");
        Mt = this;
    }

    public native void BY(Entity entity);

    @EventSubscribe
    public void C(mx.addon.event.PacketSendEvent event) {
        if (!event.q()) {
            if (!this.rb) {
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    if (this.j.aq(CriticalsMode.oL)) {
                        if (!mx.addon.module.BowBomb.HJ) {
                            if (!mx.addon.module.AutoPearl.bP && !mx.addon.module.Phase.Sc.bb()) {
                                if (this.setNoGround.u()) {
                                    if (event.o() instanceof ServerboundMovePlayerPacket) {
                                        ((ServerboundMovePlayerPacketAccessor) event.o()).setOnGround(false);
                                    }
                                }
                            }
                        }
                    } else {
                        Packet var2 = event.o();
                        ServerboundInteractPacket var3;
                        Entity var4;
                        if (var2 instanceof ServerboundInteractPacket && BZ(var3 = (ServerboundInteractPacket) var2) == ActionType.ATTACK && !((var4 = ox(var3)) instanceof EndCrystal) && (!this.bI.u() || Bh.player.onGround() || Bh.player.getAbilities().flying) && !Bh.player.isInLava() && !Bh.player.isInWater() && var4 != null) {
                            this.BY(var4);
                        }
                    }
                }
            }
        }
    }

    @Override
    public String ak() {
        return ((CriticalsMode) this.j.al()).name();
    }

    public static native ActionType BZ(ServerboundInteractPacket packet);

    @Override
    public void v() {
        if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
            this.Mz = true;
            if (this.j.aq(CriticalsMode.oL)) {
                if (bG()) {
                    if (this.autoDisable.u()) {
                        this.bl();
                    }
                } else if (mx.addon.nativebridge.NativeBridge01.V() && this.autoDisable.u()) {
                    this.bl();
                } else if (this.crawlingDisable.u() && Bh.player.isVisuallyCrawling()) {
                    this.bl();
                } else if (Bh.player.onGround() && this.autoJump.u() && (!this.blockCheck.u() || mx.addon.world.WorldUtils06.JF(Bh.player, new AABB(mx.addon.nativebridge.NativeBridge02.zs(true).above(2))))) {
                    this.BX();
                }
            }
        }
    }

    private static native Object Ca(char var0);
}
