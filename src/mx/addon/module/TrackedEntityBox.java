/*
 * [去混淆] 原类: a.a.a.b.a.a.h.o
 * [去混淆] 新类: mx.addon.module.TrackedEntityBox
 * [去混淆] 运行语义名: TrackedEntityBox（module；依据: entityId + AABB + timestamp tracked entity record）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.AABB;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class TrackedEntityBox {

    public final AABB j;

    public final long k;

    public final int i;

    static {
        NativeLoader.___(78, TrackedEntityBox.class);
        NativeRegistration.___78_00(TrackedEntityBox.class);
    }

    @Override
    public final native boolean equals(Object o);

    public native int j();

    public native long l();

    public TrackedEntityBox(int entityId, AABB box, long capturedAt) {
        this.i = entityId;
        this.j = box;
        this.k = capturedAt;
    }

    @Override
    public final native String toString();

    @Override
    public final native int hashCode();

    public native AABB k();
}
