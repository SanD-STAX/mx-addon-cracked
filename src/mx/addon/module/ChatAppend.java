/*
 * [去混淆] 原类: a.a.a.b.a.a.b.F
 * [去混淆] 新类: mx.addon.module.ChatAppend
 * [去混淆] 真实模块名: ChatAppend
 * [去混淆] 角色: Misc 分类模块类（真实模块名: ChatAppend）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ChatReceiveEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ChatAppend extends mx.addon.module.Module {

    public static ChatAppend Pi;

    private final mx.addon.setting.StringSetting text = this.bx(new mx.addon.setting.StringSetting((String) "Text", (String) "MX"));

    public static boolean $skidonion$181443948;

    @EventSubscribe
    public void BL(ChatReceiveEvent event) {
        if (!bG() && !event.q() && !AutoReconnect.Vm) {
            String var2 = event.w;
            if (!var2.startsWith((String) "/") && !var2.startsWith((String) "!") && !var2.startsWith((String) "$") && !var2.startsWith((String) "#") && !var2.startsWith((String) ">") && !var2.startsWith((String) "^") && !var2.startsWith((String) "*") && !var2.endsWith(this.text.ab())) {
                String var3 = this.text.ab();
                event.w = var2 + " " + var3;
            }
        }
    }

    static {
        NativeLoader.___(366, ChatAppend.class);
        NativeRegistration.___366_10(ChatAppend.class);
    }

    public ChatAppend() {
        super((String) "ChatAppend", mx.addon.module.Category.Misc);
        this.aU((String) "消息后缀");
        Pi = this;
    }

    private static native Object a(char var0);
}
