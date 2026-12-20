/*
 * [去混淆] 原类: a.a.a.b.b.a.g
 * [去混淆] 新类: mx.addon.command.SelfKickCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;

public class SelfKickCommand extends mx.addon.command.Command {

    static Object a;

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    @Override
    public void J(String[] parameters) {
        Bh.doRunTask(() -> {
            if (Bh.level != null && Bh.getCurrentServer() != null) {
                ServerData var0 = Bh.getCurrentServer();
                new ClientboundDisconnectPacket(Component.nullToEmpty("Self kick")).handle(Bh.getConnection());
                ConnectScreen.startConnecting(new TitleScreen(), Bh, ServerAddress.parseString(var0.ip), var0, false, null);
            }
        });
    }

    public SelfKickCommand() {
        super("rejoin", "");
    }

    static {
        // [deobfuscated] recovered string pool (3 entries)
      a = new Object[] { "Self kick", "rejoin", "" };

    }

    private static Object lq(char var0) {
        return ((Object[]) a)[var0];
    }
}
