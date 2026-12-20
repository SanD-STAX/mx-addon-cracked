/*
 * [去混淆] 原类: a.a.a.a.b.g.c
 * [去混淆] 新类: mx.addon.compat.InteractPacketFilter
 * [去混淆] 运行语义名: InteractPacketFilter（compat；依据: static a(Entity)/b(ServerboundInteractPacket) used by ConnectionMixin to cancel interaction packets）
 * [去混淆] 角色: CompatHelper helper
 */
package mx.addon.compat;

import mx.addon.manager.FriendManager;
import mx.addon.accessor.ServerboundInteractPacketAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.client.Minecraft;

public final class InteractPacketFilter {

    public static boolean a(Entity entity) {
        if (entity instanceof Player var1) {
            String var2 = var1.getGameProfile().getName();
            return var2 != null && !var2.isEmpty() ? FriendManager.am(var2) : false;
        } else {
            return false;
        }
    }

    private InteractPacketFilter() {
    }

    public static boolean b(ServerboundInteractPacket packet) {
        if (packet == null) {
            return false;
        } else {
            Minecraft var1 = Minecraft.getInstance();
            if (var1 != null && var1.level != null) {
                Entity var2 = var1.level.getEntity(((ServerboundInteractPacketAccessor) packet).getEntityId());
                if (!(var2 instanceof Player)) {
                    return false;
                } else {
                    boolean[] var3 = new boolean[] { false };
                    packet.dispatch(new InteractionCallback(var3));
                    return var3[0] && a(var2);
                }
            } else {
                return false;
            }
        }
    }
}
