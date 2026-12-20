/*
 * [去混淆] 原类: a.a.a.b.a.a.g.y
 * [去混淆] 新类: mx.addon.module.AntiSlowFalling
 * [去混淆] 真实模块名: AntiSlowFalling
 * [去混淆] 角色: Movement 分类模块类（真实模块名: AntiSlowFalling）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.Items;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiSlowFalling extends mx.addon.module.Module {

    private int ye;

    private final mx.addon.setting.DoubleSetting jumpPackets;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AntiSlowFallingMode.lh)).ap((String) "模式");

    private final mx.addon.setting.DoubleSetting upY = this.bz(new mx.addon.setting.DoubleSetting((String) "UpY", 0.01, 0.01, 0.1, -1.0, () -> this.mode.aq(AntiSlowFallingMode.lh))).Z((String) "上因子");

    private final mx.addon.setting.DoubleSetting jumpDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "JumpDelay", 5, 0, 20, () -> this.mode.aq(AntiSlowFallingMode.lh))).Z((String) "跳跃延迟");

    private int yd;

    public static boolean $skidonion$539263237;

    static {
        NativeLoader.___(181, AntiSlowFalling.class);
        NativeRegistration.___181_10(AntiSlowFalling.class);
    }

    public AntiSlowFalling() {
        super((String) "AntiSlowFalling", mx.addon.module.Category.Movement);
        this.jumpPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "JumpPackets", 3, 1, 20, () -> this.mode.aq(AntiSlowFallingMode.lh))).Z((String) "跳跃数据包数量");
        this.O = new mx.addon.math.CooldownTimer();
        this.yd = -1;
        this.aU((String) "反缓降");
    }

    @Override
    public void v() {
        this.yd = -1;
        this.ye = 0;
    }

    @Override
    public void am() {
        if (this.mode.aq(AntiSlowFallingMode.lg)) {
            if (this.rS() && !mx.addon.nativebridge.NativeBridge02.zn() && !ElytraFly.wq()) {
                MxAddon.m.Cm(Bh.player.blockPosition().below(10), Direction.UP);
                if (this.yd == -1) {
                    this.yd = mx.addon.nativebridge.NativeBridge03.xO(Items.ELYTRA);
                    if (this.yd == -1) {
                        return;
                    }
                    this.rT(6);
                    this.rT(this.yd);
                    this.rT(6);
                }
                if (Bh.player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof ElytraItem) {
                    Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
                    Bh.player.startFallFlying();
                }
            } else if (this.yd != -1) {
                this.rT(6);
                this.rT(this.yd);
                this.rT(6);
                this.yd = -1;
            }
        }
    }

    @EventSubscribe(c = 200)
    private void bX(mx.addon.event.PlayerMoveEvent event) {
        if (this.rS() && mx.addon.nativebridge.NativeBridge02.zn() && !Bh.options.keyJump.isDown()) {
            if (this.O.f(this.jumpDelay.Q()) && this.ye < this.jumpPackets.Q()) {
                event.O(this.upY.O());
                this.ye++;
            } else {
                this.ye = 0;
                this.O.a();
            }
        }
    }

    private native void rT(int slotId);

    private native boolean rS();

    private static native Object rU(char var0);
}
