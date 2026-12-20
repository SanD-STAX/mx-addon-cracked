/*
 * [去混淆] 原类: a.a.a.b.a.a.g.e
 * [去混淆] 新类: mx.addon.module.VClip
 * [去混淆] 真实模块名: VClip
 * [去混淆] 角色: Movement 分类模块类（真实模块名: VClip）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class VClip extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer bo;

    private final mx.addon.setting.BooleanSetting twoBlock;

    private final mx.addon.setting.BooleanSetting auto;

    private final mx.addon.setting.BooleanSetting cev;

    private final mx.addon.setting.DoubleSetting vlDelay;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", VClipMode.dN));

    public static boolean $skidonion$231125671;

    static {
        NativeLoader.___(34, VClip.class);
        NativeRegistration.___34_10(VClip.class);
    }

    public VClip() {
        super((String) "VClip", mx.addon.module.Category.Movement);
        this.cev = this.bA(new mx.addon.setting.BooleanSetting((String) "Cev", false, () -> this.mode.aq(VClipMode.dM))).D((String) "斜角");
        this.twoBlock = this.bA(new mx.addon.setting.BooleanSetting((String) "TwoBlock", false, () -> this.mode.aq(VClipMode.dM))).D((String) "两步");
        this.auto = this.bA(new mx.addon.setting.BooleanSetting((String) "Auto", false, () -> this.mode.aq(VClipMode.dM))).D((String) "自动");
        this.vlDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "VLDelay", 0.0, 100.0, 5000.0, 1.0, () -> this.mode.aq(VClipMode.dM) && this.auto.u())).Z((String) "VL延迟");
        this.bo = new mx.addon.math.CooldownTimer();
        this.aU((String) "纵向穿墙");
    }

    @Override
    public void v() {
        this.bo.a();
    }

    @Override
    public void am() {
        switch((VClipMode) this.mode.al()) {
            case dM:
            case dN:
                this.bl();
                this.aM();
                break;
            case dL:
                if (!this.auto.u()) {
                    this.bl();
                    this.aM();
                    return;
                }
                if (!this.bo.e(this.vlDelay.O())) {
                    return;
                }
                BlockPos var1 = mx.addon.nativebridge.NativeBridge02.zt(Bh.player, true).above();
                if (mx.addon.world.WorldUtils06.py(var1.above()) == Blocks.AIR) {
                    return;
                }
                int var2 = 0;
                for (Direction var6 : Direction.BY_2D_DATA) {
                    if (mx.addon.world.WorldUtils06.py(var1.relative(var6)) != Blocks.AIR) {
                        var2++;
                    }
                    if (mx.addon.world.WorldUtils06.py(var1.relative(var6).above()) != Blocks.AIR) {
                        var2++;
                    }
                }
                if (var2 >= 5) {
                    this.aM();
                }
        }
    }

    @EventSubscribe
    private void t(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.bo.a();
        }
    }

    public native void aM();

    private static native Object aR(char var0);
}
