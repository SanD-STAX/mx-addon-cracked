/*
 * [去混淆] 原类: a.a.a.b.a.a.g.af
 * [去混淆] 新类: mx.addon.module.PacketFlyTypeSwitch
 * [去混淆] 运行语义名: PacketFlyTypeSwitch（module；依据: PacketFlyType enum constant subclass Switch）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.Random;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PacketFlyTypeSwitch {

    final Random bb = new Random();

    public native Vec3 g(Vec3 vec3d, int invalid);

    static {
        NativeLoader.___(447, PacketFlyTypeSwitch.class);
        NativeRegistration.___447_10(PacketFlyTypeSwitch.class);
    }
}
