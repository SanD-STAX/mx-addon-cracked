/*
 * [去混淆] 原类: a.a.a.b.a.a.g.G
 * [去混淆] 新类: mx.addon.module.PacketFlyPosition
 * [去混淆] 运行语义名: PacketFlyPosition（module；依据: PacketFly Vec3+timestamp position）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketFlyPosition extends Vec3 {

    final long a;

    public PacketFlyPosition(double xIn, double yIn, double zIn, long time) {
        super(xIn, yIn, zIn);
        this.a = time;
    }

    public PacketFlyPosition(Vec3 vec3d) {
        this(vec3d.x, vec3d.y, vec3d.z, System.currentTimeMillis());
    }

    static {
        NativeLoader.___(234, PacketFlyPosition.class);
        NativeRegistration.___234_20(PacketFlyPosition.class);
    }

    public native long a();
}
