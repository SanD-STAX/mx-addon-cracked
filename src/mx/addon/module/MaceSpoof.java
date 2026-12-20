/*
 * [去混淆] 原类: a.a.a.b.a.a.a.g
 * [去混淆] 新类: mx.addon.module.MaceSpoof
 * [去混淆] 真实模块名: MaceSpoof
 * [去混淆] 角色: Mace 分类模块类（真实模块名: MaceSpoof）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PlayerTickMovementEvent;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.PacketSendPostEvent;
import mx.addon.module.Criticals;
import mx.addon.accessor.ServerboundMovePlayerPacketAccessor;
import mx.addon.accessor.ClientboundSetEntityMotionPacketAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MaceSpoof extends mx.addon.module.Module {

    public boolean rb;

    private final mx.addon.setting.BooleanSetting noVelocityUpdate;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", MaceSpoofMode.al));

    private final mx.addon.setting.DoubleSetting height;

    private final mx.addon.setting.EnumSetting timing;

    private final mx.addon.setting.DoubleSetting base;

    private final mx.addon.setting.BooleanSetting noCrystal;

    public final mx.addon.setting.BooleanSetting qT = this.bA(new mx.addon.setting.BooleanSetting((String) "Swap", false)).D((String) "交换").B();

    private final mx.addon.setting.BooleanSetting smart;

    private ServerboundInteractPacket ra;

    public final mx.addon.setting.DoubleSetting auraDelay;

    boolean eb;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting breachSwap = this.bA(new mx.addon.setting.BooleanSetting((String) "BreachSwap", false, this.qT::y)).D((String) "破甲交换");

    private final mx.addon.setting.BooleanSetting moveSync;

    private final mx.addon.setting.BooleanSetting onlyGround;

    private final mx.addon.setting.DoubleSetting steps;

    public static MaceSpoof qS;

    public static boolean $skidonion$225445637;

    private native boolean oB(mx.addon.event.PacketEvent event);

    @EventSubscribe(c = 200)
    public void C(PacketSendEvent event) {
        if (Bh.player != null && Bh.level != null) {
            if (!this.rb) {
                if ((this.mode.aq(MaceSpoofMode.al) || this.mode.aq(MaceSpoofMode.am)) && (this.timing.aq(mx.addon.module.enums.EventTiming.oe) || this.timing.aq(mx.addon.module.enums.EventTiming.od)) && this.oB(event) && event.o() instanceof ServerboundInteractPacket var3) {
                    if (!this.moveSync.u()) {
                        this.oC();
                    } else if (var3 != this.ra) {
                        this.ra = var3;
                        event.p();
                    }
                }
                if (this.mode.aq(MaceSpoofMode.an) && event.o() instanceof ServerboundMovePlayerPacket) {
                    ((ServerboundMovePlayerPacketAccessor) event.o()).setOnGround(false);
                }
                if (this.qT.u()) {
                    if (event.q()) {
                        return;
                    }
                    int var6 = this.oE();
                    if (var6 == -1) {
                        return;
                    }
                    if (this.eb) {
                        return;
                    }
                    Packet var4 = event.o();
                    ServerboundInteractPacket var7;
                    if (var4 instanceof ServerboundInteractPacket && Criticals.BZ(var7 = (ServerboundInteractPacket) var4) == ActionType.ATTACK) {
                        if (this.noCrystal.u() && Criticals.ox(var7) instanceof EndCrystal) {
                            return;
                        }
                        if (this.breachSwap.u()) {
                            Entity var5 = Bh.level.getEntity(var7.entityId);
                            if (var5 == null) {
                                return;
                            }
                            var7 = ServerboundInteractPacket.createAttackPacket(var5, Bh.player.isShiftKeyDown());
                        }
                        this.ra = var7;
                        this.eb = true;
                        this.oD();
                        this.eb = false;
                        event.p();
                    }
                }
            }
        }
    }

    @EventSubscribe(c = -100)
    private void oz(PlayerTickMovementEvent event) {
        if (this.ra != null && this.moveSync.u()) {
            switch(EventTimingSwitchMap.a[((mx.addon.module.enums.EventTiming) this.timing.al()).ordinal()]) {
                case 1:
                    this.oC();
                    Bh.getConnection().send(this.ra);
                    break;
                case 2:
                    Bh.getConnection().send(this.ra);
                    this.oC();
                    break;
                case 3:
                    this.oC();
                    Bh.getConnection().send(this.ra);
                    this.oC();
            }
            this.ra = null;
        }
    }

    private native int oE();

    @EventSubscribe(c = 200)
    public void oA(PacketSendPostEvent event) {
        if (Bh.player != null && Bh.level != null) {
            if (!this.rb) {
                if ((this.mode.aq(MaceSpoofMode.al) || this.mode.aq(MaceSpoofMode.am)) && (this.timing.aq(mx.addon.module.enums.EventTiming.of) || this.timing.aq(mx.addon.module.enums.EventTiming.od)) && this.oB(event) && event.o() instanceof ServerboundInteractPacket var3) {
                    if (!this.moveSync.u()) {
                        this.oC();
                    } else if (var3 != this.ra) {
                        this.ra = var3;
                        event.p();
                    }
                }
            }
        }
    }

    private native void ci(int slot);

    public MaceSpoof() {
        super((String) "MaceSpoof", mx.addon.module.Category.Mace);
        this.noCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "NoCrystal", true, this.qT::y));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", false, this.qT::y));
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true, () -> this.mode.aq(MaceSpoofMode.al) || this.mode.aq(MaceSpoofMode.am)));
        this.base = this.bz(new mx.addon.setting.DoubleSetting((String) "Base", 2.36, 1.0, 2.0, -1.0, () -> this.mode.aq(MaceSpoofMode.am))).Z((String) "底数");
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.5, 0.1, 1.0, -1.0, () -> this.mode.aq(MaceSpoofMode.am))).Z((String) "步数");
        this.smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", false, () -> this.mode.aq(MaceSpoofMode.am))).D((String) "智能");
        this.moveSync = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveSync", false, () -> this.mode.aq(MaceSpoofMode.am) || this.mode.aq(MaceSpoofMode.al))).D((String) "移动同步");
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.oe, () -> this.mode.aq(MaceSpoofMode.am) || this.mode.aq(MaceSpoofMode.al))).ap((String) "时机");
        this.height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 25.0, 0.0, 2000.0, 0.1, () -> this.mode.aq(MaceSpoofMode.al) || this.mode.aq(MaceSpoofMode.am)));
        this.auraDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "AuraDelay", 0.0, 0.0, 2.0, 0.01)).Z((String) "杀戮延迟").X((String) "s");
        this.noVelocityUpdate = this.bA(new mx.addon.setting.BooleanSetting((String) "NoVelocityUpdate", true)).D((String) "无缓冲");
        this.eb = false;
        this.ra = null;
        this.rb = false;
        this.aU((String) "风锤加伤");
        qS = this;
    }

    private native void oC();

    private native void oF(double offset);

    @EventSubscribe
    private void t(mx.addon.event.PacketReceiveEvent event) {
        if (this.noVelocityUpdate.u() && !bG() && event.o() instanceof ClientboundSetEntityMotionPacket var3 && var3.getId() == Bh.player.getId()) {
            ((ClientboundSetEntityMotionPacketAccessor) var3).setY((int) (Bh.player.getDeltaMovement().y() / 8000.0));
        }
    }

    private native void oD();

    public static native Entity ox(ServerboundInteractPacket packet);

    static {
        NativeLoader.___(143, MaceSpoof.class);
        NativeRegistration.___143_200(MaceSpoof.class);
    }

    public static native MaceSpoofAction oy(ServerboundInteractPacket packet);

    private static native Object oH(char var0);
}
