/*
 * [去混淆] 原类: a.a.a.b.a.a.c.v
 * [去混淆] 新类: mx.addon.module.Replenish
 * [去混淆] 真实模块名: Replenish
 * [去混淆] 角色: Player 分类模块类（真实模块名: Replenish）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Replenish extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.DoubleSetting min;

    private final mx.addon.setting.DoubleSetting forceDelay;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.DoubleSetting forceMin;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", ReplenishMode.d));

    public static boolean $skidonion$2054229593;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        for (int var2 = 0; var2 < 9; var2++) {
            if (this.Hi(var2)) {
                this.O.a();
                return;
            }
        }
    }

    public Replenish() {
        super((String) "Replenish", mx.addon.module.Category.Player);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 2.0, 0.0, 5.0, 0.01).X((String) "s"));
        this.min = this.bz(new mx.addon.setting.DoubleSetting((String) "Min", 50, 1, 100)).X((String) "%");
        this.forceDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "ForceDelay", 0.2, 0.0, 4.0, 0.01).X((String) "s"));
        this.forceMin = this.bz(new mx.addon.setting.DoubleSetting((String) "ForceMin", 16, 1, 100)).X((String) "%");
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "物品栏补充");
    }

    static {
        NativeLoader.___(404, Replenish.class);
        NativeRegistration.___404_20(Replenish.class);
    }

    private native boolean Hi(int slot);

    private static native Object Hj(char var0);
}
