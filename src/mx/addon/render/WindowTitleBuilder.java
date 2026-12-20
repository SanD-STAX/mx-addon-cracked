/*
 * [去混淆] 原类: a.a.a.a.b.b.f
 * [去混淆] 新类: mx.addon.render.WindowTitleBuilder
 * [去混淆] 运行语义名: WindowTitleBuilder（render；依据: builds MXTOP window title from version/server info）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import mx.addon.module.ClientSetting;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class WindowTitleBuilder {

    public static boolean $skidonion$1088158237;

    public static String a(Minecraft mc) {
        if (ClientSetting.Xp == null) {
            return (String) "MXTOP: Loading..";
        } else if (ClientSetting.Xp.titleOverride.u()) {
            return ClientSetting.Xp.windowTitle.ab();
        } else {
            StringBuilder var1 = new StringBuilder((String) "MXTOP");
            var1.append(' ').append(SharedConstants.getCurrentVersion().getName());
            ClientPacketListener var2 = mc.getConnection();
            if (var2 != null && var2.getConnection().isConnected()) {
                var1.append((String) " - ");
                ServerData var3 = mc.getCurrentServer();
                if (mc.hasSingleplayerServer()) {
                    var1.append(I18n.get((String) "title.singleplayer", new Object[0]));
                } else if (var3 != null && var3.isRealm()) {
                    var1.append(I18n.get((String) "title.multiplayer.realms", new Object[0]));
                } else if (var3 != null && var3.isLan()) {
                    var1.append(I18n.get((String) "title.multiplayer.lan", new Object[0]));
                } else {
                    var1.append(I18n.get((String) "title.multiplayer.other", new Object[0]));
                }
            }
            return var1.toString();
        }
    }

    static {
        NativeLoader.___(127, WindowTitleBuilder.class);
        NativeRegistration.___127_10(WindowTitleBuilder.class);
    }

    private WindowTitleBuilder() {
    }

    private static native Object b(char var0);
}
