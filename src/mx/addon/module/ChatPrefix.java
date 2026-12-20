/*
 * [去混淆] 原类: a.a.a.b.a.a.b.A
 * [去混淆] 新类: mx.addon.module.ChatPrefix
 * [去混淆] 真实模块名: ChatPrefix
 * [去混淆] 角色: Misc 分类模块类（真实模块名: ChatPrefix）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ChatReceiveEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ChatPrefix extends mx.addon.module.Module {

    public static ChatPrefix Mg;

    private final mx.addon.setting.StringSetting text = this.bx(new mx.addon.setting.StringSetting((String) "Text", (String) "MX"));

    public static boolean $skidonion$249513484;

    @EventSubscribe
    public void BL(ChatReceiveEvent event) {
        if (!bG() && !event.q() && !AutoReconnect.Vm) {
            String var2 = event.w;
            if (!var2.startsWith((String) "/") && !var2.startsWith((String) "!") && !var2.startsWith((String) "$") && !var2.startsWith((String) "#") && !var2.startsWith((String) ">") && !var2.startsWith((String) "^") && !var2.startsWith((String) "*") && !var2.startsWith(this.text.ab())) {
                String var3 = this.text.ab();
                event.w = var3 + " " + var2;
            }
        }
    }

    static {
        NativeLoader.___(325, ChatPrefix.class);
        NativeRegistration.___325_10(ChatPrefix.class);
    }

    public ChatPrefix() {
        super((String) "ChatPrefix", mx.addon.module.Category.Misc);
        this.aU((String) "消息前缀");
        Mg = this;
    }

    private static native Object BM(char var0);
}
