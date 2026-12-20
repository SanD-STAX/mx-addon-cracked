/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aC
 * [去混淆] 新类: mx.addon.module.AntiWeak
 * [去混淆] 真实模块名: AntiWeak
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AntiWeak）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiWeak extends mx.addon.module.Module {

    private ServerboundInteractPacket ra;

    private final mx.addon.setting.BooleanSetting onlyCrystal;

    private final mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting delay;

    boolean eb;

    private final mx.addon.setting.EnumSetting swapMode = this.bB(new mx.addon.setting.EnumSetting((String) "SwapMode", SwapMode.oQ));

    public static boolean $skidonion$261564340;

    static {
        NativeLoader.___(401, AntiWeak.class);
        NativeRegistration.___401_00(AntiWeak.class);
    }

    private native void He(double minDamage);

    public native boolean Hf(ItemStack stack, double minDamage);

    public AntiWeak() {
        super((String) "AntiWeak", mx.addon.module.Category.Combat);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100, 0, 500).X((String) "ms"));
        this.onlyCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyCrystal", true));
        this.bO = new mx.addon.math.CooldownTimer();
        this.eb = false;
        this.ra = null;
        this.aU((String) "反虚弱");
    }

    @Override
    public String ak() {
        return ((SwapMode) this.swapMode.al()).name();
    }

    @EventSubscribe(c = 200)
    public void C(mx.addon.event.PacketSendEvent event) {
        if (!bG()) {
            if (!event.q()) {
                if (!this.eb) {
                    MobEffectInstance var2 = Bh.player.getEffect(MobEffects.WEAKNESS);
                    if (var2 != null) {
                        double var3 = (var2.getAmplifier() + 1) * 4.0;
                        if (!this.Hf(Bh.player.getMainHandItem(), var3)) {
                            if (this.bO.e(this.delay.O())) {
                                Packet var5 = event.o();
                                ServerboundInteractPacket var6;
                                if (var5 instanceof ServerboundInteractPacket && Criticals.BZ(var6 = (ServerboundInteractPacket) var5) == ActionType.ATTACK) {
                                    if (this.onlyCrystal.u() && !(Criticals.ox(var6) instanceof EndCrystal)) {
                                        return;
                                    }
                                    this.ra = var6;
                                    this.bO.a();
                                    this.eb = true;
                                    this.He(var3);
                                    this.eb = false;
                                    event.p();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static native Object Hi(char var0);
}
