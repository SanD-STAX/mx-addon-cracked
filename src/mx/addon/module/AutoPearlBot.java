/*
 * [去混淆] 原类: a.a.a.b.a.a.b.K
 * [去混淆] 新类: mx.addon.module.AutoPearlBot
 * [去混淆] 真实模块名: AutoPearlBot
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoPearlBot）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoPearlBot extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.DoubleSetting cooldown;

    private final mx.addon.setting.StringSetting message;

    private final mx.addon.setting.StringSetting botId = this.bx(new mx.addon.setting.StringSetting((String) "BotID", (String) "bot")).ah((String) "Bot ID");

    private final mx.addon.math.CooldownTimer oj;

    public static boolean $skidonion$626897934;

    @Override
    public void v() {
        if (Bh.player != null && Bh.getConnection() != null) {
            if (this.oj.e(this.cooldown.Q())) {
                this.oj.a();
                Bh.getConnection().sendCommand("s " + this.botId.ab() + " " + this.message.ab());
            }
            if (this.autoDisable.u()) {
                this.bl();
            }
        } else {
            this.bl();
        }
    }

    static {
        NativeLoader.___(403, AutoPearlBot.class);
        NativeRegistration.___403_10(AutoPearlBot.class);
    }

    public AutoPearlBot() {
        super((String) "AutoPearlBot", mx.addon.module.Category.Misc);
        this.message = this.bx(new mx.addon.setting.StringSetting((String) "Message", (String) "back")).ah((String) "私聊内容");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true)).D((String) "自动关闭");
        this.cooldown = this.bz(new mx.addon.setting.DoubleSetting((String) "Cooldown", 1000.0, 0.0, 5000.0, 50.0).X((String) "ms")).Z((String) "冷却");
        this.oj = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动拉珍珠");
    }

    private static native Object a(char var0);
}
