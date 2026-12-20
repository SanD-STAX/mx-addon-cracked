/*
 * [去混淆] 原类: a.a.a.b.a.a.g.c
 * [去混淆] 新类: mx.addon.module.PacketFlyTypeX
 * [去混淆] 运行语义名: PacketFlyTypeX（module；依据: PacketFlyType enum constant subclass X）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PacketFlyTypeX {

    public native Vec3 g(Vec3 vec3d, int invalid);

    static {
        NativeLoader.___(20, PacketFlyTypeX.class);
        NativeRegistration.___20_10(PacketFlyTypeX.class);
    }
}
