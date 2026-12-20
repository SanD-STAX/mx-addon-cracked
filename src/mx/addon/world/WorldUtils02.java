/*
 * [去混淆] 原类: a.a.a.a.b.i.b
 * [去混淆] 新类: mx.addon.world.WorldUtils02
 * [去混淆] 角色: WorldUtils helper
 */
package mx.addon.world;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WorldUtils02 extends BlockPos {

    public WorldUtils02(double x, double y, double z) {
        super(Mth.floor(x), Mth.floor(y), Mth.floor(z));
    }

    static {
        NativeLoader.___(237, WorldUtils02.class);
        NativeRegistration.___237_110(WorldUtils02.class);
    }

    public WorldUtils02(Vec3 vec3d, boolean fix) {
        this(vec3d.x, vec3d.y, vec3d.z, fix);
    }

    public WorldUtils02(Vec3 vec3d) {
        this(vec3d.x, vec3d.y, vec3d.z);
    }

    public WorldUtils02(double x, double y, double z, boolean fix) {
        this(x, y + (fix ? 0.3 : 0.0), z);
    }
}
