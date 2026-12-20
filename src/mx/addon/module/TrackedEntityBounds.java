/*
 * [去混淆] 原类: a.a.a.b.a.a.h.B
 * [去混淆] 新类: mx.addon.module.TrackedEntityBounds
 * [去混淆] 运行语义名: TrackedEntityBounds（module；依据: UUID + AABB + timestamp tracked entity record）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.UUID;
import net.minecraft.world.phys.AABB;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TrackedEntityBounds {

    private final AABB j;

    private final long k;

    private final UUID s;

    static {
        NativeLoader.___(168, TrackedEntityBounds.class);
        NativeRegistration.___168_00(TrackedEntityBounds.class);
    }

    @Override
    public final native boolean equals(Object o);

    public native UUID t();

    public native long l();

    private TrackedEntityBounds(UUID uuid, AABB box, long capturedAt) {
        this.s = uuid;
        this.j = box;
        this.k = capturedAt;
    }

    @Override
    public final native String toString();

    @Override
    public final native int hashCode();

    public native AABB k();
}
