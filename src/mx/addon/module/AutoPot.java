/*
 * [去混淆] 原类: a.a.a.b.a.a.c.e
 * [去混淆] 新类: mx.addon.module.AutoPot
 * [去混淆] 真实模块名: AutoPot
 * [去混淆] 角色: Player 分类模块类（真实模块名: AutoPot）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoPot extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting predictTicks;

    public final mx.addon.setting.BooleanSetting usingPause;

    public final mx.addon.setting.BooleanSetting strength;

    public boolean bQ;

    public final mx.addon.setting.DoubleSetting saveDuration;

    public final mx.addon.setting.BooleanSetting smart;

    public boolean bP;

    public final mx.addon.setting.BooleanSetting onlyGround;

    public final mx.addon.setting.BooleanSetting inventorySwap;

    public final mx.addon.setting.KeybindSetting strengthKey;

    public final mx.addon.setting.DoubleSetting maxDistance;

    public static AutoPot bz;

    public final mx.addon.setting.KeybindSetting speedKey;

    public final mx.addon.math.CooldownTimer bO;

    public final mx.addon.setting.BooleanSetting resistance;

    public final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 5.0, 0.0, 10.0, 0.1).X((String) "s"));

    public Direction bR;

    public final mx.addon.setting.KeybindSetting resistanceKey;

    public final mx.addon.setting.BooleanSetting speed;

    public static boolean $skidonion$741750809;

    @Override
    public String ak() {
        return String.valueOf(mx.addon.nativebridge.NativeBridge03.yV(Items.SPLASH_POTION));
    }

    public native boolean bP(Holder targetEffect);

    public native boolean bL(Holder targetEffect);

    @Override
    public void z() {
        this.bP = false;
    }

    static {
        NativeLoader.___(37, AutoPot.class);
        NativeRegistration.___37_40(AutoPot.class);
    }

    public AutoPot() {
        super((String) "AutoPot", mx.addon.module.Category.Player);
        this.maxDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxDistance", 8.0, 1.0, 100.0, 0.1).X((String) "m").Z((String) "最远距离"));
        this.speed = this.bA(new mx.addon.setting.BooleanSetting((String) "Speed", true));
        this.resistance = this.bA(new mx.addon.setting.BooleanSetting((String) "Resistance", true));
        this.strength = this.bA(new mx.addon.setting.BooleanSetting((String) "Strength", false)).D((String) "力量");
        this.saveDuration = this.bz(new mx.addon.setting.DoubleSetting((String) "SaveDuration", 2.0, 0.0, 60.0, 0.1).X((String) "s").Z((String) "保存时间"));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));
        this.smart = this.bA(new mx.addon.setting.BooleanSetting((String) "Smart", false)).D((String) "智能");
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true, () -> !this.smart.u()));
        this.predictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 1.0, 0.0, 10.0, 1.0).X((String) "tick").Z((String) "预测时间"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.speedKey = this.bC(new mx.addon.setting.KeybindSetting((String) "SpeedKey", -1));
        this.strengthKey = this.bC(new mx.addon.setting.KeybindSetting((String) "StrengthKey", -1));
        this.resistanceKey = this.bC(new mx.addon.setting.KeybindSetting((String) "ResistanceKey", -1));
        this.bO = new mx.addon.math.CooldownTimer();
        this.bP = false;
        this.bQ = false;
        this.bR = Direction.DOWN;
        this.aU((String) "自动药水");
        bz = this;
        MxAddon.e.d(new AutoPotTickHandler(this));
    }

    public native void bM(Holder targetEffect);

    public native boolean bO();

    public static native int bQ(Holder targetEffect);

    public native boolean bK();

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (!bG()) {
            if (mx.addon.support.CombatTargetUtils.Ec(this.maxDistance.O()) != null) {
                boolean var2 = false;
                if (this.bK()) {
                    if (this.speed.u() && this.bL(MobEffects.MOVEMENT_SPEED)) {
                        this.bP = this.bP(MobEffects.MOVEMENT_SPEED);
                        if (this.bN()) {
                            var2 = true;
                        }
                        if (this.bN() && this.bO.e(this.delay.O() * 1000.0)) {
                            this.bM(MobEffects.MOVEMENT_SPEED);
                            return;
                        }
                    }
                    if (this.strength.u() && this.bL(MobEffects.MOVEMENT_SPEED)) {
                        this.bP = this.bP(MobEffects.DAMAGE_BOOST);
                        if (this.bN()) {
                            var2 = true;
                        }
                        if (this.bN() && this.bO.e(this.delay.O() * 1000.0)) {
                            this.bM(MobEffects.DAMAGE_BOOST);
                            return;
                        }
                    }
                    if (this.resistance.u() && (this.bL(MobEffects.DAMAGE_RESISTANCE) || Bh.player.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier() < 2)) {
                        this.bP = this.bP(MobEffects.DAMAGE_RESISTANCE);
                        if (this.bN()) {
                            var2 = true;
                        }
                        if (this.bN() && this.bO.e(this.delay.O() * 1000.0)) {
                            this.bM(MobEffects.DAMAGE_RESISTANCE);
                            return;
                        }
                    }
                }
                this.bQ = var2;
            }
        }
    }

    public native boolean bN();

    public static native int bR(Holder targetEffect);

    public static native Object bU(char var0);
}
