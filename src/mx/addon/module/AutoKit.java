/*
 * [去混淆] 原类: a.a.a.b.a.a.b.i
 * [去混淆] 新类: mx.addon.module.AutoKit
 * [去混淆] 真实模块名: AutoKit
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoKit）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoKit extends mx.addon.module.Module {

    final mx.addon.setting.StringSetting command = this.bx(new mx.addon.setting.StringSetting((String) "Command", (String) "kit 1"));

    public static AutoKit nA;

    final mx.addon.math.CooldownTimer O;

    boolean nC = false;

    public static boolean $skidonion$1030336539;

    @EventSubscribe
    public void mG(mx.addon.event.PlayerDeathEvent event) {
        if (event.b() == Bh.player) {
            this.nC = true;
            this.O.a();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.nC && this.O.d(2.0)) {
            this.nC = false;
            Bh.player.connection.sendUnsignedCommand(this.command.ab());
        }
    }

    @Override
    public void bs() {
        this.nC = true;
        this.O.a();
    }

    public AutoKit() {
        super((String) "AutoKit", mx.addon.module.Category.Misc);
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动配装命令");
        nA = this;
    }

    static {
        NativeLoader.___(111, AutoKit.class);
        NativeRegistration.___111_40(AutoKit.class);
    }

    private static native Object mH(char var0);
}
