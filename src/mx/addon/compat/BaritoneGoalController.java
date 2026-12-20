/*
 * [去混淆] 原类: a.a.a.a.b.h.c
 * [去混淆] 新类: mx.addon.compat.BaritoneGoalController
 * [去混淆] 运行语义名: BaritoneGoalController（compat；依据: static goal/path setters sg/sb/sc/sd/sf/se with Vec3 and PathVec3 types）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;

public class BaritoneGoalController implements mx.addon.render.MinecraftHolder {

    public static void sg(Vec3 newPos) {
        Bh.player.connection.send(new Pos(newPos.x, newPos.y, newPos.z, false));
        Bh.player.setPos(newPos.x(), newPos.y(), newPos.z());
    }

    public static void sb(Vec3 newPos, BaritonePathType type, Runnable runnable) {
        switch(type) {
            case et:
                sc(newPos, runnable);
                break;
            case es:
                sd(newPos, runnable);
        }
    }

    public static void sc(Vec3 newPos, Runnable runnable) {
        ArrayList var2 = BaritonePathfinder.mL(newPos);
        var2.removeFirst();
        var2.forEach(vec3 -> { mx.addon.compat.PathVec3 v = (mx.addon.compat.PathVec3) vec3; Bh.player.connection.send(new Pos(v.z(), v.A(), v.B(), false)); });
        runnable.run();
        List var3 = Lists.reverse(var2);
        var3.removeFirst();
        var3.forEach(vec3 -> { mx.addon.compat.PathVec3 v = (mx.addon.compat.PathVec3) vec3; Bh.player.connection.send(new Pos(v.z(), v.A(), v.B(), false)); });
        Bh.player.connection.send(new Pos(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), false));
    }

    public static void sd(Vec3 newPos, Runnable runnable) {
        int var2 = (int) Math.ceil(Bh.player.position().distanceTo(newPos) / 10.0) - 1;
        for (int var3 = 0; var3 < var2; var3++) {
            Bh.player.connection.send(new StatusOnly(true));
        }
        Bh.player.connection.send(new Pos(newPos.x, newPos.y, newPos.z, true));
        runnable.run();
        for (int var4 = 0; var4 < var2; var4++) {
            Bh.player.connection.send(new StatusOnly(true));
        }
        Bh.player.connection.send(new Pos(Bh.player.getX(), Bh.player.getY(), Bh.player.getZ(), false));
    }

    public static void sf() {
        int var0 = mx.addon.nativebridge.NativeBridge03.xO(Items.ELYTRA);
        if (var0 != -1 || Bh.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
            if (var0 != -1) {
                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var0, 0, ClickType.PICKUP, Bh.player);
                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 6, 0, ClickType.PICKUP, Bh.player);
                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var0, 0, ClickType.PICKUP, Bh.player);
            }
            Bh.getConnection().send(new StatusOnly(true));
            Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY() + 0.5, Bh.player.getZ(), false));
            Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, Action.START_FALL_FLYING));
            Bh.player.startFallFlying();
        }
    }

    public static void se(Vec3 newPos) {
        int var1 = Math.min((int) Math.ceil(Bh.player.position().distanceTo(newPos) / 10.0) - 1, 20);
        for (int var2 = 0; var2 < var1; var2++) {
            Bh.player.connection.send(new StatusOnly(true));
        }
        Bh.player.connection.send(new Pos(newPos.x, newPos.y, newPos.z, true));
    }
}
