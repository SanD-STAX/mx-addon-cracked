/*
 * [去混淆] 原类: a.a.a.a.b.d.b
 * [去混淆] 新类: mx.addon.nativebridge.NativeBridge02
 * [去混淆] 角色: NativeBridge helper
 */
package mx.addon.nativebridge;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeBridge02 implements mx.addon.render.MinecraftHolder {

    static {
        NativeLoader.___(298, NativeBridge02.class);
        NativeRegistration.___298_00(NativeBridge02.class);
    }

    public static native void zv(InteractionHand hand, mx.addon.module.enums.EventSide side);

    public static native boolean zj();

    public static native BlockPos zt(Entity entity, boolean fix);

    public static native BlockPos zs(boolean fix);

    public static native int zo(ItemStack stack);

    public static native boolean zm(Player player);

    public static native boolean zk();

    public static native float zq(Entity entity);

    public static native boolean qz(Vec3 from, Vec3 to);

    public static native boolean zu(BlockPos pos, Direction side);

    public static native void zw();

    public static native boolean bH();

    public static native boolean zl(Player player);

    public static native BlockPos zr(Entity entity);

    public static native boolean zn();

    public static native boolean zp(Player player, int durability);
}
