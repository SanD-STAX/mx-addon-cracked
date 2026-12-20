/*
 * [去混淆] 原类: a.a.a.b.b.a.l
 * [去混淆] 新类: mx.addon.command.ChatCommand
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.command;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public class ChatCommand extends mx.addon.command.Command {

    private long vy;

    static Object vz;

    @Override
    public String[] K(int count, List seperated) {
        return null;
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent e) {
        Packet var2 = e.o();
        ClientboundSystemChatPacket var3;
        if (var2 instanceof ClientboundSystemChatPacket && ((var3 = (ClientboundSystemChatPacket) var2).content().getString().contains("chat.use") || var3.content().getString().contains("命令") || var3.content().getString().contains("Bad command") || var3.content().getString().contains("No such command") || var3.content().getString().contains("<--[HERE]") || var3.content().getString().contains("Unknown") || var3.content().getString().contains("帮助") || var3.content().getString().contains("执行错误"))) {
            this.EF("ping: " + (System.currentTimeMillis() - this.vy) + "ms");
            MxAddon.e.j(this);
        }
    }

    @Override
    public void J(String[] parameters) {
        this.vy = System.currentTimeMillis();
        Bh.getConnection().sendCommand("chat ");
        MxAddon.e.d(this);
    }

    public ChatCommand() {
        super("ping", "");
    }

    static {
        // [deobfuscated] recovered string pool (11 entries)
      vz = new Object[] { "chat.use", "命令", "Bad command", "No such command", "<--[HERE]", "Unknown", "帮助", "执行错误", "chat ", "ping", "" };

    }

    private static Object a(char var0) {
        return ((Object[]) vz)[var0];
    }
}
