/*
 * [去混淆] 原类: a.a.a.b.a.a.g.U
 * [去混淆] 新类: mx.addon.module.PacketFlyTypeUp
 * [去混淆] 运行语义名: PacketFlyTypeUp（module；依据: PacketFlyType enum constant subclass Up）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PacketFlyTypeUp {

    public native Vec3 g(Vec3 vec3d, int invalid);

    static {
        NativeLoader.___(308, PacketFlyTypeUp.class);
        NativeRegistration.___308_10(PacketFlyTypeUp.class);
    }
}
