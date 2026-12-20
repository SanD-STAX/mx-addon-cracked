/*
 * [去混淆] 原类: a.a.a.b.a.a.c.u
 * [去混淆] 新类: mx.addon.module.AutoPearl
 * [去混淆] 真实模块名: AutoPearl
 * [去混淆] 角色: Player 分类模块类（真实模块名: AutoPearl）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.RotationRequestEvent;
import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoPearl extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.BooleanSetting sync;

    private boolean Pq;

    public final mx.addon.setting.EnumSetting Pn;

    private final mx.addon.setting.BooleanSetting holdMode;

    private final mx.addon.setting.BooleanSetting rotation;

    private final mx.addon.setting.BooleanSetting yawStep;

    public static AutoPearl Pm;

    private final mx.addon.setting.DoubleSetting fov;

    public static boolean bP;

    private final mx.addon.setting.KeybindSetting holdKey;

    private final mx.addon.setting.EnumSetting timing;

    public final mx.addon.setting.BooleanSetting bK = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));

    private final mx.addon.setting.BooleanSetting fallFlying;

    public static boolean $skidonion$142356214;

    @EventSubscribe
    public void kN(mx.addon.event.PlayerTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    if (this.holdMode.u()) {
                        if (this.holdKey.p()) {
                            this.Pq = true;
                        } else {
                            if (this.Pq) {
                                this.Pq = false;
                                if (this.EG()) {
                                    this.nv(Bh.player.getYRot(), Bh.player.getXRot());
                                }
                            }
                        }
                    } else {
                        if (!this.fK()) {
                            this.nv(Bh.player.getYRot(), Bh.player.getXRot());
                            this.bl();
                        } else if (MxAddon.m.Cr(Bh.player.getYRot(), Bh.player.getXRot(), this.fov.P())) {
                            if (this.sync.u()) {
                                this.nv(Bh.player.getYRot(), Bh.player.getXRot());
                            } else {
                                bP = true;
                                if (Bh.player.getMainHandItem().getItem() == Items.ENDER_PEARL) {
                                    bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                    mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.Pn.al());
                                } else {
                                    int var2;
                                    if (this.bK.u() && (var2 = mx.addon.nativebridge.NativeBridge03.An(Items.ENDER_PEARL)) != -1) {
                                        mx.addon.nativebridge.NativeBridge03.zS(var2, Bh.player.getInventory().selected);
                                        bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                        mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.Pn.al());
                                        mx.addon.nativebridge.NativeBridge03.zS(var2, Bh.player.getInventory().selected);
                                        mx.addon.nativebridge.NativeBridge02.zw();
                                    } else {
                                        var2 = mx.addon.nativebridge.NativeBridge03.pv(Items.ENDER_PEARL);
                                        if (var2 != -1) {
                                            int var3 = Bh.player.getInventory().selected;
                                            mx.addon.nativebridge.NativeBridge03.zU(var2);
                                            bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                            mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) this.Pn.al());
                                            mx.addon.nativebridge.NativeBridge03.zU(var3);
                                        }
                                    }
                                }
                                bP = false;
                            }
                            this.bl();
                        }
                    }
                }
            }
        }
    }

    private native boolean EG();

    @Override
    public void v() {
        if (this.holdMode.u()) {
            this.Pq = false;
        } else if (bG()) {
            this.bl();
        } else {
            if (Pm.bK.u()) {
                if (mx.addon.nativebridge.NativeBridge03.An(Items.ENDER_PEARL) == -1) {
                    this.bl();
                    return;
                }
            } else if (mx.addon.nativebridge.NativeBridge03.pv(Items.ENDER_PEARL) == -1) {
                this.bl();
                return;
            }
            if (!this.fK()) {
                if (!this.bK.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                    if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                        this.nv(Bh.player.getYRot(), Bh.player.getXRot());
                        this.bl();
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(370, AutoPearl.class);
        NativeRegistration.___370_40(AutoPearl.class);
    }

    public AutoPearl() {
        super((String) "AutoPearl", mx.addon.module.Category.Player);
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od));
        this.Pn = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", mx.addon.module.enums.EventSide.ax));
        this.rotation = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotation", true));
        this.holdMode = this.bA(new mx.addon.setting.BooleanSetting((String) "HoldMode", false).D((String) "长按模式"));
        this.holdKey = this.bC(new mx.addon.setting.KeybindSetting((String) "HoldKey", -1, this.holdMode::u)).o((String) "长按按键");
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, this.yawStep::y));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, this.yawStep::y));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, this.yawStep::y));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 100, 0, 100, this.yawStep::y));
        this.sync = this.bA(new mx.addon.setting.BooleanSetting((String) "Sync", true, this.yawStep::y));
        this.Pq = false;
        this.aU((String) "扔珍珠");
        Pm = this;
    }

    public native boolean EH();

    public native void nv(float yaw, float pitch);

    @EventSubscribe
    public void al(RotationRequestEvent event) {
        if (this.fK()) {
            event.h(Bh.player.getYRot(), Bh.player.getXRot(), this.steps.P(), this.priority.P());
        }
    }

    @Override
    public void z() {
        this.Pq = false;
    }

    private native boolean fK();

    private static native Object EJ(char var0);
}
