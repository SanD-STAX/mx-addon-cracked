/*
 * [去混淆] 原类: a.a.a.a.b.i.e
 * [去混淆] 新类: mx.addon.world.WorldUtils05
 * [去混淆] 角色: WorldUtils helper
 */
package mx.addon.world;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WorldUtils05 implements mx.addon.render.MinecraftHolder {

    static {
        NativeLoader.___(267, WorldUtils05.class);
        NativeRegistration.___267_00(WorldUtils05.class);
    }

    public static native HitResult yB(double dst, float yaw, float pitch, double x, double y, double z);

    private static native Vec3 wH(float yaw, float pitch);

    public static native HitResult yA(float yaw, float pitch, double x, double y, double z);
}
