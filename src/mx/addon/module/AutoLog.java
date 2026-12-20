/*
 * [去混淆] 原类: a.a.a.b.a.a.b.o
 * [去混淆] 新类: mx.addon.module.AutoLog
 * [去混淆] 真实模块名: AutoLog
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoLog）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoLog extends mx.addon.module.Module {

    private final mx.addon.setting.StringSetting botName;

    private final mx.addon.setting.DoubleSetting totems;

    private final mx.addon.setting.BooleanSetting showReason;

    private final mx.addon.setting.BooleanSetting lowArmor;

    private final mx.addon.math.CooldownTimer oj;

    public static boolean rN;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.setting.BooleanSetting onPop;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AutoLogMode.gh)).ap((String) "模式");

    private final mx.addon.setting.BooleanSetting totemLess;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.BooleanSetting logOnEnable = this.bA(new mx.addon.setting.BooleanSetting((String) "LogOnEnable", false));

    private final mx.addon.setting.DoubleSetting minHealth;

    public static boolean $skidonion$1030335405;

    @EventSubscribe
    public void oL(mx.addon.event.PlayerKillEvent event) {
        if (this.onPop.u() && event.b() == Bh.player) {
            this.oM((String) "You poped 1 totem!");
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        int var2;
        if (this.totemLess.u() && (var2 = mx.addon.nativebridge.NativeBridge03.yV(Items.TOTEM_OF_UNDYING)) <= this.totems.O() && mx.addon.nativebridge.NativeBridge02.zq(Bh.player) < this.minHealth.O()) {
            this.oM("You have too few totems (" + var2 + ").");
        } else {
            if (this.lowArmor.u()) {
                for (ItemStack var4 : Bh.player.getInventory().armor) {
                    if (!var4.isEmpty() && mx.addon.nativebridge.NativeBridge02.zo(var4) < 5) {
                        this.oM((String) "Your armor has keyCodec durability of less than 5%.");
                        return;
                    }
                }
            }
        }
    }

    private native void oM(String reason);

    @Override
    public void bt() {
        if (this.autoDisable.u()) {
            this.bl();
        }
    }

    static {
        NativeLoader.___(150, AutoLog.class);
        NativeRegistration.___150_60(AutoLog.class);
    }

    @Override
    public void v() {
        if (this.logOnEnable.u()) {
            this.oM((String) "Enabled");
        }
    }

    public AutoLog() {
        super((String) "AutoLog", mx.addon.module.Category.Misc);
        this.onPop = this.bA(new mx.addon.setting.BooleanSetting((String) "OnPop", true));
        this.lowArmor = this.bA(new mx.addon.setting.BooleanSetting((String) "LowArmor", true));
        this.totemLess = this.bA(new mx.addon.setting.BooleanSetting((String) "TotemLess", true).B());
        this.totems = this.bz(new mx.addon.setting.DoubleSetting((String) "Totems", 2.0, 0.0, 20.0, 1.0, this.totemLess::y));
        this.minHealth = this.bz(new mx.addon.setting.DoubleSetting((String) "MinHealth", 36, 0, 36)).Z((String) "最低血量");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true));
        this.showReason = this.bA(new mx.addon.setting.BooleanSetting((String) "ShowReason", false));
        this.botName = this.bx(new mx.addon.setting.StringSetting((String) "BotName", (String) "PearlBot", () -> this.mode.aq(AutoLogMode.gi)).ah((String) "机器人名称"));
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 1000.0, 100.0, 5000.0, 1.0, () -> this.mode.aq(AutoLogMode.gh)).Z((String) "冷却时间"));
        this.oj = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动下线");
    }

    private static native Object oN(char var0);
}
