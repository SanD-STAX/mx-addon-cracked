/*
 * [去混淆] 原类: a.a.a.b.a.a.b.s
 * [去混淆] 新类: mx.addon.module.Spammer
 * [去混淆] 真实模块名: Spammer
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Spammer）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.multiplayer.PlayerInfo;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Spammer extends mx.addon.module.Module {

    private final Random lp;

    final mx.addon.setting.StringSetting AD;

    private final mx.addon.setting.BooleanSetting randomWhisper;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.DoubleSetting random;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.math.CooldownTimer O;

    public final mx.addon.setting.BooleanSetting checkSelf = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckSelf", false));

    private static String AB;

    public static boolean $skidonion$1899108143;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.O.d(this.delay.O())) {
            this.O.a();
            String var2 = this.ud(this.random.Q());
            if (!var2.isEmpty()) {
                var2 = " " + var2;
            }
            if (this.randomWhisper.u()) {
                Collection var3 = Bh.getConnection().getOnlinePlayers();
                ArrayList var4 = new ArrayList(var3);
                int var5 = var4.size();
                if (var5 == 0) {
                    return;
                }
                PlayerInfo var6 = (PlayerInfo) var4.get(this.lp.nextInt(var5));
                for (int var7 = 0; this.checkSelf.u() && Objects.equals(var6.getProfile().getName(), Bh.player.getGameProfile().getName()); var6 = (PlayerInfo) var4.get(this.lp.nextInt(var5))) {
                    if (var7 > 50) {
                        return;
                    }
                    var7++;
                }
                Bh.getConnection().sendCommand("tell " + var6.getProfile().getName() + " " + this.AD.ab() + var2);
            } else if (this.AD.ab().startsWith((String) "/")) {
                Bh.getConnection().sendUnsignedCommand(this.AD.ab().replaceFirst((String) "/", (String) "") + var2);
            } else {
                Bh.getConnection().sendChat(this.AD.ab() + var2);
            }
        }
    }

    private native String ud(int LENGTH);

    @Override
    public void bt() {
        if (this.autoDisable.u()) {
            this.bl();
        }
    }

    public Spammer() {
        super((String) "Spammer", mx.addon.module.Category.Misc);
        this.AD = this.bx(new mx.addon.setting.StringSetting((String) "Message", (String) ""));
        this.lp = new Random();
        this.random = this.bz(new mx.addon.setting.DoubleSetting((String) "Random", 3.0, 0.0, 20.0, 1.0));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 5.0, 0.0, 60.0, 0.1).X((String) "s"));
        this.randomWhisper = this.bA(new mx.addon.setting.BooleanSetting((String) "RandomWhisper", false));
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true));
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动刷屏");
    }

    static {
        NativeLoader.___(213, Spammer.class);
        NativeRegistration.___213_40(Spammer.class);
    }

    private static native Object ue(char var0);
}
