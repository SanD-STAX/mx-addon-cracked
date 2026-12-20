/*
 * [去混淆] 原类: a.a.a.b.a.a.g.aj
 * [去混淆] 新类: mx.addon.module.Sprint
 * [去混淆] 真实模块名: Sprint
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Sprint）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Sprint extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting inWebPause;

    public final mx.addon.setting.BooleanSetting inWaterPause;

    public final mx.addon.setting.BooleanSetting bG;

    public final mx.addon.setting.BooleanSetting blindnessPause;

    public final mx.addon.setting.BooleanSetting sneakingPause;

    public final mx.addon.setting.BooleanSetting lagPause;

    boolean Xj;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", SprintMode.ah));

    public static Sprint Xf;

    public static boolean $skidonion$1469188999;

    @EventSubscribe
    public void Kw(mx.addon.event.PlayerTickMovementEvent event) {
        if (!mx.addon.compat.BaritoneBridge.mB()) {
            if (!this.Kv()) {
                if (this.j.al() == SprintMode.ag) {
                    Bh.options.keySprint.setDown(true);
                } else {
                    Bh.player.setSprinting(this.Kz());
                }
            }
        }
    }

    static {
        NativeLoader.___(474, Sprint.class);
        NativeRegistration.___474_10(Sprint.class);
    }

    private native boolean Kz();

    @EventSubscribe
    public native void Ky(mx.addon.event.PlayerSprintEvent event);

    @EventSubscribe(c = -100)
    public native void KA(mx.addon.event.RotationApplyEvent event);

    @EventSubscribe
    public native void Kx(mx.addon.event.PlayerTickEvent event);

    @EventSubscribe
    public void kV(mx.addon.event.PacketReceiveEvent event) {
        if (this.lagPause.u() && event.o() instanceof ClientboundPlayerPositionPacket) {
            this.Xj = true;
        }
    }

    public Sprint() {
        super((String) "Sprint", (String) "Permanently keeps player in sprinting mode.", mx.addon.module.Category.Movement);
        this.inWaterPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InWaterPause", true));
        this.inWebPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InWebPause", true));
        this.sneakingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "SneakingPause", false));
        this.blindnessPause = this.bA(new mx.addon.setting.BooleanSetting((String) "BlindnessPause", false));
        this.bG = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", false));
        this.lagPause = this.bA(new mx.addon.setting.BooleanSetting((String) "LagPause", true));
        this.Xj = false;
        this.aU((String) "强制疾跑");
        Xf = this;
    }

    public static native float Ku(float yaw);

    public native boolean Kv();

    @Override
    public String ak() {
        return ((SprintMode) this.j.al()).name();
    }

    private static native Object KB(char var0);
}
