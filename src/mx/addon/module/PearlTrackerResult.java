/*
 * [去混淆] 原类: a.a.a.b.a.a.g.i
 * [去混淆] 新类: mx.addon.module.PearlTrackerResult
 * [去混淆] 运行语义名: PearlTrackerResult（module；依据: Vec3 landing + boolean blocked result returned by PearlTracker）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class PearlTrackerResult {

    final Vec3 a;

    final boolean b;

    PearlTrackerResult(Vec3 landing, boolean blocked) {
        this.a = landing;
        this.b = blocked;
    }

    static {
        NativeLoader.___(70, PearlTrackerResult.class);
        NativeRegistration.___70_10(PearlTrackerResult.class);
    }
}
